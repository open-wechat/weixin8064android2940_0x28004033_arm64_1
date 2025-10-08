package tw4;

import com.tencent.mm.ui.base.MMSlideDelView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class x5 implements c6 {
    @Override // tw4.c6
    public boolean a() {
        return ((HashSet) c6.f367594a).size() > 0;
    }

    @Override // tw4.c6
    public void b() {
        Set set = c6.f367594a;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            MMSlideDelView mMSlideDelView = (MMSlideDelView) it.next();
            if (mMSlideDelView != null) {
                mMSlideDelView.c();
            }
        }
        ((HashSet) set).clear();
    }

    @Override // tw4.c6
    public void c() {
        Set set = c6.f367594a;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            MMSlideDelView mMSlideDelView = (MMSlideDelView) it.next();
            if (mMSlideDelView != null) {
                mMSlideDelView.d();
            }
        }
        ((HashSet) set).clear();
    }

    @Override // tw4.c6
    public void d(MMSlideDelView mMSlideDelView, boolean z16) {
        Set set = c6.f367594a;
        if (z16) {
            ((HashSet) set).add(mMSlideDelView);
        } else {
            ((HashSet) set).remove(mMSlideDelView);
        }
    }
}
