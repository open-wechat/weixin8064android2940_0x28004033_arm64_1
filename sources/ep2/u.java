package ep2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.g1;

/* loaded from: classes6.dex */
public final class u implements g1 {

    /* renamed from: a */
    public final /* synthetic */ a0 f223004a;

    public u(a0 a0Var) {
        this.f223004a = a0Var;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        m2.j("Finder.DialogScrollViewHelper", "onScrollChanged l:" + i16 + ", t:" + i17 + "  oldl:" + i18 + " oldt:" + i19, null);
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        m2.j("Finder.DialogScrollViewHelper", "onOverScrolled: scrollX:" + i16 + " scrollY:" + i17 + " clampedX:" + z16 + " clampedY:" + z17, null);
        a0 a0Var = this.f223004a;
        if (z17 && i17 < 200) {
            a0Var.f222948l.setAllowVerticalIntercept(true);
        } else {
            if (!z16 || i16 >= 100) {
                return;
            }
            a0Var.f222948l.setAllowHorizontalIntercept(true);
        }
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        m2.j("Finder.DialogScrollViewHelper", "overScrollBy: deltaX\uff1a" + i16 + " deltaY\uff1a" + i17 + " scrollX\uff1a" + i18 + " scrollY:" + i19 + "  scrollRangeX:" + i26 + " scrollRangeY:" + i27 + " maxOverScrollX:" + i28 + " maxOverScrollY:" + i29 + " isTouchEvent:" + z16, null);
        return false;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
    }
}
