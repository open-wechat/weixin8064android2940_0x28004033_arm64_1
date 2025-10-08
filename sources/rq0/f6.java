package rq0;

import android.view.MotionEvent;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w6 f347925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(w6 w6Var) {
        super(1);
        this.f347925d = w6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        int[] iArr = new int[2];
        w6 w6Var = this.f347925d;
        ViewGroup viewGroup = w6Var.f348453w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        viewGroup.getLocationOnScreen(iArr);
        boolean z16 = false;
        int i16 = iArr[0];
        int i17 = iArr[1];
        if (i16 <= motionEvent.getRawX()) {
            float rawX = motionEvent.getRawX();
            if (w6Var.f348453w == null) {
                kotlin.jvm.internal.o.o("musicTipContainer");
                throw null;
            }
            if (rawX <= i16 + r8.getWidth() && i17 <= motionEvent.getRawY()) {
                float rawY = motionEvent.getRawY();
                if (w6Var.f348453w == null) {
                    kotlin.jvm.internal.o.o("musicTipContainer");
                    throw null;
                }
                if (rawY <= i17 + r1.getHeight()) {
                    z16 = true;
                }
            }
        }
        return Boolean.valueOf(z16);
    }
}
