package k43;

import android.view.ViewTreeObserver;
import com.tencent.mm.xcompat.viewpager2.widget.ViewPager2;

/* loaded from: classes3.dex */
public final class w implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ y f286277d;

    public w(y yVar) {
        this.f286277d = yVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        i iVar;
        ViewTreeObserver viewTreeObserver;
        y yVar = this.f286277d;
        ViewPager2 viewPager2 = yVar.f286279d;
        if (viewPager2 != null && (viewTreeObserver = viewPager2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        ViewPager2 viewPager22 = yVar.f286279d;
        if (viewPager22 == null || (iVar = (i) yVar.J3(i.class)) == null) {
            return true;
        }
        iVar.r3(viewPager22, viewPager22.getWidth(), viewPager22.getHeight());
        return true;
    }
}
