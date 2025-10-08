package cy4;

import android.view.MotionEvent;

/* loaded from: classes7.dex */
public final /* synthetic */ class p extends kotlin.jvm.internal.m implements di5.l {
    public p(Object obj) {
        super(1, obj, y.class, "isListViewInBouncing", "isListViewInBouncing(Landroid/view/MotionEvent;)Z", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent p06 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        p55.j bounceView = ((y) this.receiver).L3().getBounceView();
        return Boolean.valueOf((bounceView != null ? bounceView.getOffset() : 0) != 0);
    }
}
