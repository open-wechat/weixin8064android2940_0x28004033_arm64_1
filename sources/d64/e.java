package d64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import e64.f2;
import e64.g2;
import e64.h2;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import qr.c1;
import so3.r;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final e f208430d = new e();

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList<g2> linkedList;
        f0 f0Var;
        byte[] bArrJ;
        j jVar = j.f208434a;
        f2 f2Var = new f2();
        r4 r4VarC = jVar.c();
        if (r4VarC == null || (bArrJ = r4VarC.j("upload_cache_array")) == null) {
            linkedList = null;
        } else {
            f2Var.parseFrom(bArrJ);
            linkedList = f2Var.f219087d;
        }
        if (linkedList != null) {
            for (g2 g2Var : linkedList) {
                StringBuilder sb6 = new StringBuilder("doCheck: LastUploadTask:");
                j jVar2 = j.f208434a;
                sb6.append(jVar2.a(g2Var));
                m2.j("MicroMsg.TextStatus.UploadManager", sb6.toString(), null);
                j54.a aVarH = r44.f0.f341985a.H();
                String text_status_id = g2Var.f219116r;
                o.f(text_status_id, "text_status_id");
                b64.f fVarR = aVarH.r(text_status_id);
                if (fVarR != null && fVarR.field_CreateTime > g2Var.f219105d.f219025q) {
                    m2.s("MicroMsg.TextStatus.UploadManager", "doCheck, last item is new.(cur:" + fVarR.field_CreateTime + ", new:" + g2Var.f219105d.f219025q + ')', null);
                    String str = g2Var.f219115q;
                    if (str != null) {
                        ((r) ((c1) n0.c(c1.class))).fa(8, "StatusTextPost_".concat(str), h2.class, new f64.l(str, 6L, "", ""));
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        m2.j("MicroMsg.TextStatus.tsReport", "postReport: cliPostID is null", null);
                    }
                    m2.j("MicroMsg.TextStatus.UploadManager", "clearUploadTask: ", null);
                    return;
                }
                m2.j("MicroMsg.TextStatus.UploadManager", "trigger upload last post", null);
                jVar2.f(g2Var);
            }
        }
    }
}
