package rv2;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w0 extends androidx.fragment.app.y1 {

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f350002i;

    public w0(FragmentManager fragmentManager, ArrayList arrayList) {
        super(fragmentManager, 0);
        this.f350002i = arrayList;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f350002i.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        ArrayList arrayList = this.f350002i;
        return (Fragment) arrayList.get(i16 % arrayList.size());
    }
}
