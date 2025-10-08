package ku1;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.e2;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.mogic.WxViewPager;

/* loaded from: classes9.dex */
public final class u extends e2 {

    /* renamed from: d */
    public final boolean f294131d;

    /* renamed from: e */
    public final di5.l f294132e;

    /* renamed from: f */
    public final int f294133f;

    /* renamed from: g */
    public final int f294134g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(FragmentActivity activity, int i16, ViewPager.OnPageChangeListener pageChangedListener, WxViewPager pager, boolean z16, di5.l fragmentRequest) throws Resources.NotFoundException {
        super(activity.getSupportFragmentManager(), 0);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(pageChangedListener, "pageChangedListener");
        kotlin.jvm.internal.o.g(pager, "pager");
        kotlin.jvm.internal.o.g(fragmentRequest, "fragmentRequest");
        this.f294131d = z16;
        this.f294132e = fragmentRequest;
        this.f294133f = 2;
        this.f294134g = 1;
        pager.setAdapter(this);
        pager.setOnPageChangeListener(pageChangedListener);
        pager.setCurrentItem(i16);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f294131d ? this.f294133f : this.f294134g;
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        return (MMFragment) this.f294132e.invoke(Integer.valueOf(i16));
    }
}
