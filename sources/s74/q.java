package s74;

import android.graphics.Bitmap;
import b94.f5;
import f74.q3;
import f74.r3;
import gf5.oc0;
import urgen.ur_0025.UR_87ED;

/* loaded from: classes9.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f353648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f353649e;

    public q(Bitmap bitmap, di5.l lVar) {
        this.f353648d = bitmap;
        this.f353649e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = r3.f226935a;
        p pVar = new p(this.f353649e);
        Bitmap bitmap = this.f353648d;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        oh5.l lVarC = r3Var.c(bitmap);
        if (lVarC == null) {
            pVar.invoke(null);
            return;
        }
        byte[] imageData = (byte[]) lVarC.f319907d;
        oc0 imageInfo = (oc0) lVarC.f319908e;
        q3 q3Var = new q3(pVar);
        f5 f5Var = (f5) r3.f226936b;
        f5Var.getClass();
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(imageInfo, "imageInfo");
        byte[] byteArray = imageInfo.toByteArray();
        b94.v0 v0Var = new b94.v0();
        v0Var.f13527q = q3Var;
        long cppPointer = f5Var.getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_87ED.UR_DB53(cppPointer, imageData, byteArray, true, v0Var);
    }
}
