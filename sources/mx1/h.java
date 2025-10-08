package mx1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final fx1.d f307483a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f307484b;

    /* renamed from: c, reason: collision with root package name */
    public final d f307485c;

    /* renamed from: d, reason: collision with root package name */
    public int f307486d;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f307488f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f307490h;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f307489g = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ie0.d f307487e = new g(this);

    public h(fx1.d dVar) throws ClassNotFoundException {
        Class<?> cls;
        this.f307483a = dVar;
        try {
            try {
                cls = Class.forName("com.tencent.mm.ui.LauncherUI");
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
            this.f307484b = cls;
            this.f307485c = new d(dVar);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FragmentLauncherUIMonitor", e16, "FragmentLauncherUIMonitor", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onPageSelected", "(I)V"));
        arrayList.add(Pair.create("onPageScrollStateChanged", "(I)V"));
        HashMap map = new HashMap();
        map.put("androidx/viewpager/widget/ViewPager$OnPageChangeListener", arrayList);
        this.f307489g.put("com/tencent/mm/ui/MainTabUI$TabsAdapter", map);
    }
}
