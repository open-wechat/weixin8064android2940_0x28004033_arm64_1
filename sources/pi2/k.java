package pi2;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.y1;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;

/* loaded from: classes10.dex */
public final class k extends y1 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327490i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(FinderLiveOrderUI finderLiveOrderUI, FragmentManager fragmentManager) {
        super(fragmentManager, 0);
        this.f327490i = finderLiveOrderUI;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f327490i.A.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        Object obj = this.f327490i.A.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (Fragment) obj;
    }
}
