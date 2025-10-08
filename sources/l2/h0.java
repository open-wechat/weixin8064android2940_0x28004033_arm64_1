package l2;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3.o f295188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k3.o oVar) {
        super(1);
        this.f295188d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zDispatchTouchEvent;
        MotionEvent motionEvent = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        int actionMasked = motionEvent.getActionMasked();
        k3.o oVar = this.f295188d;
        switch (actionMasked) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                zDispatchTouchEvent = oVar.dispatchTouchEvent(motionEvent);
                break;
            default:
                zDispatchTouchEvent = oVar.dispatchGenericMotionEvent(motionEvent);
                break;
        }
        return Boolean.valueOf(zDispatchTouchEvent);
    }
}
