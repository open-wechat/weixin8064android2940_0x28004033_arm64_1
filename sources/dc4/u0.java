package dc4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f210092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(a1 a1Var) {
        super(1);
        this.f210092d = a1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Bundle bundle = new Bundle();
            a1 a1Var = this.f210092d;
            bundle.putLong("EDIT_VLOG_TRACK_CROP_START", a1Var.f209982s);
            bundle.putLong("EDIT_VLOG_TRAKC_CROP_END", a1Var.f209983t);
            bundle.putBoolean("EDIT_VLOG_TRACK_CROP_CHANGE", true);
            a1Var.f289929d.l(ui3.y.V1, bundle);
        }
        return oh5.f0.f319900a;
    }
}
