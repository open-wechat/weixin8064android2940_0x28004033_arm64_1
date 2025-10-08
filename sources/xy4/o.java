package xy4;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.y1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o extends y1 {

    /* renamed from: i */
    public final ArrayList f428439i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FragmentManager fm6, ArrayList fragmentList) {
        super(fm6, 0);
        kotlin.jvm.internal.o.g(fm6, "fm");
        kotlin.jvm.internal.o.g(fragmentList, "fragmentList");
        this.f428439i = fragmentList;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f428439i.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        Object obj = this.f428439i.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (Fragment) obj;
    }
}
