package qt2;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class v4 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f340067a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f340068b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x4 f340069c;

    public v4(x4 x4Var, int i16, androidx.recyclerview.widget.h3 h3Var) {
        this.f340069c = x4Var;
        this.f340067a = i16;
        this.f340068b = h3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (this.f340067a == 2) {
            x4 x4Var = this.f340069c;
            b5 b5Var = x4Var.f340087d;
            int adapterPosition = this.f340068b.getAdapterPosition();
            b5Var.f339750q = adapterPosition;
            b5Var.f339749p = adapterPosition;
            int i16 = x4Var.f340087d.f339752s;
            x4Var.f340086c = i16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewSelectedImageAdapter", "lastVisiblePos:%s", Integer.valueOf(i16));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
