package tb4;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p4 f363145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(p4 p4Var) {
        super(1);
        this.f363145d = p4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Bundle bundle = new Bundle();
            p4 p4Var = this.f363145d;
            bundle.putLong("EDIT_VLOG_TRACK_CROP_START", p4Var.f363273u);
            bundle.putLong("EDIT_VLOG_TRAKC_CROP_END", p4Var.f363274v);
            bundle.putBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM", p4Var.f363269q);
            bundle.putBoolean("EDIT_VLOG_TRACK_CROP_CHANGE", false);
            bundle.putInt("EDIT_TRACK_DURATION_CUT_COUNT", p4Var.z().getCutCnt());
            bundle.putInt("EDIT_TRACK_DURATION_SCROLL_COUNT", p4Var.z().getDragCnt());
            p4Var.f289929d.l(ui3.y.V1, bundle);
        }
        return oh5.f0.f319900a;
    }
}
