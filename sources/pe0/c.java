package pe0;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public class c extends ct4.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @dt4.a
    public ft4.b handleConvertDataToBitmap(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleConvertDataToBitmap");
        Bitmap bitmap = action.f326702c;
        if (bitmap == null) {
            return new ct4.v(null, 1, null);
        }
        vu0.a aVarB = vu0.a.b();
        String str = action.f326701b;
        aVarB.o(str, bitmap);
        ct4.a0 a0Var = new ct4.a0(null, 1, null);
        ct4.z zVar = a0Var.f205948b;
        zVar.l("Common_ImageKey", str);
        zVar.l("Common_Bitmap", bitmap);
        return a0Var;
    }

    @dt4.a
    public ft4.b handleDataFromFile(ct4.z state, q action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleDataFromFile");
        k kVar = (k) state.i("Common_BitmapOptions");
        String str = action.f326729b;
        byte[] bArr = action.f326731d;
        return bArr != null ? new d(str, bArr, kVar) : new iu0.b(str, action.f326730c);
    }

    @dt4.a
    public ft4.b handleDataFromRemote(ct4.z state, iu0.c action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m(state, "handleDataFromRemote");
        k kVar = (k) state.i("Common_BitmapOptions");
        byte[] bArr = action.f272449d;
        return bArr != null ? new d(action.f272447b, bArr, kVar) : new ct4.v(null, 1, null);
    }

    @Override // ct4.f
    public String i() {
        return h().k("Common_ImageKey");
    }

    @Override // ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        r6 r6Var = (r6) h().i("Common_TempFolder");
        String strK = h().k("Common_ImageKey");
        Boolean bool = (Boolean) h().d("Common_ForceRefresh");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String strO = new r6(r6Var, strK).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        if (zBooleanValue) {
            vu0.a.b().p(strK);
        }
        Bitmap bitmapE = vu0.a.b().e(strK);
        if (bitmapE == null) {
            return new p(strK, strO);
        }
        ct4.a0 a0Var = new ct4.a0(null, 1, null);
        ct4.z zVar = a0Var.f205948b;
        zVar.l("Common_ImageKey", strK);
        zVar.l("Common_Bitmap", bitmapE);
        return a0Var;
    }

    public final void m(ct4.z zVar, String str) {
        if (zVar.h("Common_StartTimestamp", 0L) > 0) {
            h().k("Common_ImageKey");
            SystemClock.elapsedRealtime();
        }
    }
}
