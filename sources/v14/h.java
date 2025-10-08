package v14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.CategoryTipView;
import com.tencent.mm.ui.contact.n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public static final h f377852d = new h();

    @Override // java.lang.Runnable
    public final void run() {
        if (i.f377856c) {
            return;
        }
        i.f377856c = true;
        if (i.f377855b != 0) {
            i.f377855b = 0;
        }
        ArrayList arrayList = new ArrayList();
        List<WeakReference> list = i.f377854a;
        kotlin.jvm.internal.o.f(list, "access$getMListeners$p(...)");
        synchronized (list) {
            for (WeakReference weakReference : list) {
                if (((q14.e) weakReference.get()) == null) {
                    arrayList.add(weakReference);
                } else {
                    q14.e eVar = (q14.e) weakReference.get();
                    if (eVar != null) {
                        int i16 = i.f377855b;
                        CategoryTipView categoryTipView = (CategoryTipView) eVar;
                        if (categoryTipView.getVisibility() == 0 && categoryTipView.c() && categoryTipView.f193405e != i16) {
                            categoryTipView.post(new n0(categoryTipView, i16));
                        }
                    }
                }
            }
        }
        i.f377854a.removeAll(arrayList);
        i.f377856c = false;
        m2.j("MicroMsg.FavourUserChecker", "checkStoryStatus:%s nowState:%s", Integer.valueOf(i.f377855b), 0);
    }
}
