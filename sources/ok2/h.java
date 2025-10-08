package ok2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.view.HardTouchableLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class h extends FinderTabUIC {
    public boolean A;

    /* renamed from: v, reason: collision with root package name */
    public final int f320343v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f320344w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f320345x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f320346y;

    /* renamed from: z, reason: collision with root package name */
    public FinderMixSearchPresenter f320347z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f320343v = getIntent().getIntExtra("request_type", 0);
        this.f320344w = oh5.h.a(new g(this));
        this.f320345x = oh5.h.a(new f(this));
        this.f320346y = oh5.h.a(new e(this));
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void J3() {
        if (T3().size() <= 1 || this.A) {
            HardTouchableLayout hardTouchableLayoutH = Q3().h();
            if (hardTouchableLayoutH != null) {
                hardTouchableLayoutH.setVisibility(8);
            }
        } else {
            HardTouchableLayout hardTouchableLayoutH2 = Q3().h();
            if (hardTouchableLayoutH2 != null) {
                hardTouchableLayoutH2.setVisibility(0);
            }
        }
        HardTouchableLayout hardTouchableLayoutH3 = Q3().h();
        boolean z16 = hardTouchableLayoutH3 != null && hardTouchableLayoutH3.getVisibility() == 0;
        oh5.g gVar = this.f320346y;
        oh5.g gVar2 = this.f320345x;
        if (z16) {
            ((TextView) ((n) gVar2).getValue()).setVisibility(8);
            View view = (View) ((n) gVar).getValue();
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/component/FinderMixSearchTabUIC", "checkTabLayoutVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/component/FinderMixSearchTabUIC", "checkTabLayoutVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ((TextView) ((n) gVar2).getValue()).setVisibility(0);
        View view2 = (View) ((n) gVar).getValue();
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/component/FinderMixSearchTabUIC", "checkTabLayoutVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/component/FinderMixSearchTabUIC", "checkTabLayoutVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new a(this);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ViewPager viewPager = this.f125650h;
        if (viewPager instanceof FinderViewPager) {
            ((FinderViewPager) viewPager).setEnableViewPagerScroll(true);
        }
        J3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f320343v = getIntent().getIntExtra("request_type", 0);
        this.f320344w = oh5.h.a(new g(this));
        this.f320345x = oh5.h.a(new f(this));
        this.f320346y = oh5.h.a(new e(this));
    }
}
