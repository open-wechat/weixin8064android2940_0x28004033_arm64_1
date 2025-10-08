package ff3;

import android.content.ContentValues;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import we3.n;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i8 f228695d;

    public b(i8 i8Var) {
        this.f228695d = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8Var = this.f228695d;
        if (i8Var.L2()) {
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            jf3.b bVar = nVar.A;
            String msgItemId = i8Var.P0() + "_1";
            bVar.getClass();
            o.g(msgItemId, "msgItemId");
            ContentValues contentValues = new ContentValues();
            contentValues.put("MsgItemId", msgItemId);
            jf3.a aVar = (jf3.a) bVar.G3(contentValues, i0.a(jf3.a.class));
            if (aVar != null) {
                aVar.f1(50);
                MvvmStorage.K3(bVar, aVar, false, false, 6, null);
            }
            m2.j("MicroMsg.C2CPreDownloadPLC", "c2c pre download: msg exposure, update priority, msgId:" + i8Var.getMsgId() + ", msgSvrId:" + i8Var.P0(), null);
        }
    }
}
