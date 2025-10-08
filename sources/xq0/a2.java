package xq0;

import android.view.MotionEvent;

/* loaded from: classes6.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f426207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(q2 q2Var) {
        super(1);
        this.f426207d = q2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        int[] iArr = new int[2];
        this.f426207d.d().getLocationOnScreen(iArr);
        boolean z16 = false;
        Integer numValueOf = Integer.valueOf(iArr[0]);
        Integer numValueOf2 = Integer.valueOf(iArr[1]);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        if (iIntValue <= motionEvent.getRawX() && motionEvent.getRawX() <= iIntValue + r0.d().getWidth() && iIntValue2 <= motionEvent.getRawY() && motionEvent.getRawY() <= iIntValue2 + r0.d().getHeight()) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
