package f74;

import android.content.Context;
import android.view.OrientationEventListener;

/* loaded from: classes9.dex */
public final class e2 extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f226662a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(v2 v2Var, Context context) {
        super(context, 3);
        this.f226662a = v2Var;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        v2 v2Var = this.f226662a;
        if (v2Var.f227058q) {
            if (v2Var.f227057p) {
                if ((i16 >= 0 && i16 < 31) || Math.abs(360 - i16) <= 30) {
                    v2Var.allowRotate(true);
                    v2Var.f227057p = false;
                    return;
                }
                return;
            }
            if (v2Var.f227056o) {
                if (!(75 <= i16 && i16 < 106)) {
                    int iAbs = Math.abs(360 - i16);
                    if (!(75 <= iAbs && iAbs < 106)) {
                        return;
                    }
                }
                v2Var.allowRotate(true);
                v2Var.f227056o = false;
            }
        }
    }
}
