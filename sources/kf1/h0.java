package kf1;

import android.content.Context;
import android.view.OrientationEventListener;

/* loaded from: classes9.dex */
public final class h0 extends OrientationEventListener {

    /* renamed from: a */
    public final /* synthetic */ u0 f289036a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(u0 u0Var, Context context) {
        super(context, 3);
        this.f289036a = u0Var;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        u0 u0Var = this.f289036a;
        if (u0Var.f289090p) {
            if (u0Var.f289089o) {
                if ((i16 >= 0 && i16 < 31) || Math.abs(360 - i16) <= 30) {
                    u0Var.allowRotate(true);
                    u0Var.f289089o = false;
                    return;
                }
                return;
            }
            if (u0Var.f289088n) {
                if (!(75 <= i16 && i16 < 106)) {
                    int iAbs = Math.abs(360 - i16);
                    if (!(75 <= iAbs && iAbs < 106)) {
                        return;
                    }
                }
                u0Var.allowRotate(true);
                u0Var.f289088n = false;
            }
        }
    }
}
