package wk2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f393085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u5 f393086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(Bitmap bitmap, u5 u5Var) {
        super(0);
        this.f393085d = bitmap;
        this.f393086e = u5Var;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        u5 u5Var = this.f393086e;
        Bitmap bitmap = this.f393085d;
        if (bitmap != null) {
            u5Var.x().setImageBitmap(bitmap);
            h12.f.f257991a.j(u5Var.x(), (bitmap.getWidth() * 16.0f) / bitmap.getHeight(), 16.0f);
            u5Var.x().setVisibility(0);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            u5Var.x().setVisibility(8);
        }
        return f0Var2;
    }
}
