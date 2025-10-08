package fg2;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes9.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f229103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var) {
        super(0);
        this.f229103d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        n0 n0Var = this.f229103d;
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ((oh5.n) n0Var.f229136q).getValue();
        staggeredGridLayoutManager.u(iArr);
        staggeredGridLayoutManager.v(iArr2);
        if (!n0Var.f229127e || n0Var.f229135p == null || (i16 = iArr[0]) > (i17 = iArr2[1])) {
            i16 = -1;
        } else {
            while (true) {
                View viewFindViewByPosition = ((StaggeredGridLayoutManager) ((oh5.n) n0Var.f229136q).getValue()).findViewByPosition(i16);
                if (viewFindViewByPosition != null) {
                    Rect rect = new Rect();
                    viewFindViewByPosition.getGlobalVisibleRect(rect);
                    MotionEvent motionEvent = n0Var.f229135p;
                    kotlin.jvm.internal.o.d(motionEvent);
                    int rawX = (int) motionEvent.getRawX();
                    MotionEvent motionEvent2 = n0Var.f229135p;
                    kotlin.jvm.internal.o.d(motionEvent2);
                    if (rect.contains(rawX, (int) motionEvent2.getRawY())) {
                        break;
                    }
                }
                if (i16 == i17) {
                    break;
                }
                i16++;
            }
            i16 = -1;
        }
        return Integer.valueOf(i16);
    }
}
