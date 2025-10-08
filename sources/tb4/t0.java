package tb4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f363319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(c1 c1Var) {
        super(1);
        this.f363319d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Bundle bundle = new Bundle();
            c1 c1Var = this.f363319d;
            bundle.putInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT", (int) c1Var.f363054q);
            c1Var.f363045e.l(ui3.y.H, bundle);
        }
        return oh5.f0.f319900a;
    }
}
