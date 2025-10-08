package s74;

import android.graphics.Bitmap;
import android.view.View;
import b94.f5;
import com.tencent.mm.sdk.platformtools.w1;
import f74.p3;
import f74.r3;
import gf5.oc0;
import urgen.ur_0025.UR_87ED;

/* loaded from: classes9.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f353564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353565e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w1 f353566f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f353567g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m0 f353568h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qa0.r f353569i;

    public c0(Bitmap bitmap, String str, w1 w1Var, View view, m0 m0Var, qa0.r rVar) {
        this.f353564d = bitmap;
        this.f353565e = str;
        this.f353566f = w1Var;
        this.f353567g = view;
        this.f353568h = m0Var;
        this.f353569i = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = r3.f226935a;
        b0 b0Var = new b0(this.f353565e, this.f353566f, this.f353567g, this.f353568h, this.f353569i);
        Bitmap bitmap = this.f353564d;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        oh5.l lVarC = r3Var.c(bitmap);
        if (lVarC == null) {
            b0Var.invoke(null);
            return;
        }
        byte[] imageData = (byte[]) lVarC.f319907d;
        oc0 imageInfo = (oc0) lVarC.f319908e;
        p3 p3Var = new p3(b0Var);
        f5 f5Var = (f5) r3.f226936b;
        f5Var.getClass();
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(imageInfo, "imageInfo");
        byte[] byteArray = imageInfo.toByteArray();
        b94.v0 v0Var = new b94.v0();
        v0Var.f13527q = p3Var;
        long cppPointer = f5Var.getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_87ED.UR_0BDC(cppPointer, imageData, byteArray, v0Var);
    }
}
