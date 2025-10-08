package wf5;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.y1;
import com.tencent.xweb.debug.FragmentCore;
import com.tencent.xweb.debug.FragmentInfo;
import com.tencent.xweb.debug.FragmentLog;
import com.tencent.xweb.debug.FragmentPlugin;

/* loaded from: classes6.dex */
public class d extends y1 {

    /* renamed from: i, reason: collision with root package name */
    public final y f391789i;

    public d(FragmentManager fragmentManager, y yVar) {
        super(fragmentManager, 0);
        this.f391789i = yVar;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return 4;
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        y yVar = this.f391789i;
        if (i16 == 0) {
            return new FragmentCore(yVar);
        }
        if (i16 == 1) {
            return new FragmentPlugin(yVar);
        }
        if (i16 == 2) {
            return new FragmentInfo(yVar);
        }
        if (i16 == 3) {
            return new FragmentLog(yVar);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        if (i16 == 0) {
            return "\u5185\u6838\u8c03\u8bd5";
        }
        if (i16 == 1) {
            return "\u63d2\u4ef6\u8c03\u8bd5";
        }
        if (i16 == 2) {
            return "\u8c03\u8bd5\u4fe1\u606f";
        }
        if (i16 == 3) {
            return "\u521d\u59cb\u65e5\u5fd7";
        }
        return null;
    }
}
