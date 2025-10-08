package d64;

import ah0.v;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import e64.f2;
import e64.g2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: a */
    public static final j f208434a = new j();

    /* renamed from: b */
    public static final q3 f208435b = new h(Looper.getMainLooper());

    public final String a(g2 g2Var) {
        o.g(g2Var, "<this>");
        return "[" + g2Var.hashCode() + "], rowId:" + g2Var.f219112n + " cdnSuccess:" + g2Var.f219113o + " cdnRetryNum:" + g2Var.f219110i + " cgiRetryNum:" + g2Var.f219111m + " id:" + g2Var.f219116r + " createTime:" + g2Var.f219105d.f219025q;
    }

    public final g2 b(int i16) {
        byte[] bArrJ;
        f2 f2Var = new f2();
        r4 r4VarC = c();
        Object obj = null;
        if (r4VarC == null || (bArrJ = r4VarC.j("upload_cache_array")) == null) {
            return null;
        }
        f2Var.parseFrom(bArrJ);
        LinkedList infoArray = f2Var.f219087d;
        o.f(infoArray, "infoArray");
        Iterator it = infoArray.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((g2) next).f219105d.f219025q == i16) {
                obj = next;
                break;
            }
        }
        return (g2) obj;
    }

    public final r4 c() {
        return r4.H("text_status_upload" + rg0.m.i());
    }

    public final void d(b64.f fVar) {
        StringBuilder sb6 = new StringBuilder("click to reCommit, ");
        sb6.append(fVar != null ? fVar.field_StatusID : null);
        m2.j("MicroMsg.TextStatus.UploadManager", sb6.toString(), null);
        if (fVar == null) {
            return;
        }
        ((t0) t0.f344539d).g(new f(fVar));
    }

    public final void e(int i16) {
        byte[] bArrJ;
        f2 f2Var = new f2();
        r4 r4VarC = c();
        if (r4VarC == null || (bArrJ = r4VarC.j("upload_cache_array")) == null) {
            return;
        }
        f2Var.parseFrom(bArrJ);
        LinkedList infoArray = f2Var.f219087d;
        o.f(infoArray, "infoArray");
        v.c0(infoArray, new g(i16));
        r4 r4VarC2 = c();
        m2.j("MicroMsg.TextStatus.UploadManager", "removeUploadTask result:" + (r4VarC2 != null ? Boolean.valueOf(r4VarC2.D("upload_cache_array", f2Var.toByteArray())) : null) + " createTime:" + i16, null);
    }

    public final void f(g2 g2Var) {
        Message message = new Message();
        message.obj = g2Var;
        f208435b.sendMessage(message);
    }

    public final void g(g2 postInfo) {
        o.g(postInfo, "postInfo");
        f2 f2Var = new f2();
        r4 r4VarC = c();
        byte[] bArrJ = r4VarC != null ? r4VarC.j("upload_cache_array") : null;
        if (bArrJ != null) {
            f2Var.parseFrom(bArrJ);
        }
        LinkedList infoArray = f2Var.f219087d;
        o.f(infoArray, "infoArray");
        v.c0(infoArray, new i(postInfo));
        infoArray.add(postInfo);
        r4 r4VarC2 = c();
        m2.j("MicroMsg.TextStatus.UploadManager", "saveUploadTask size=" + infoArray.size() + ", result:" + (r4VarC2 != null ? Boolean.valueOf(r4VarC2.D("upload_cache_array", f2Var.toByteArray())) : null) + " info:" + a(postInfo), null);
    }
}
