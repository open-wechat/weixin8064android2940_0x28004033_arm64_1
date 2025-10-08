package nx1;

import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import hx1.e;
import ie0.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mx1.j;
import mx1.k;
import mx1.l;
import ox1.g;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: e */
    public static c f315093e;

    /* renamed from: a */
    public a f315094a;

    /* renamed from: c */
    public final Map f315096c;

    /* renamed from: b */
    public int f315095b = -1;

    /* renamed from: d */
    public final d f315097d = new b(this);

    public c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onPostOpen", "(Z)V"));
        arrayList.add(Pair.create("onPostClose", "()V"));
        HashMap map = new HashMap();
        map.put("com/tencent/mm/ui/widget/listview/PullDownListView$IPullDownCallback", arrayList);
        HashMap map2 = new HashMap();
        this.f315096c = map2;
        map2.put("com/tencent/mm/ui/MoreTabUI$", map);
    }

    public static void a(c cVar, Object obj, boolean z16) {
        cVar.getClass();
        pm6 pm6Var = new pm6();
        pm6Var.f407502d = z16 ? "onStoryOpen" : "onStoryClose";
        pm6Var.f407510o = System.currentTimeMillis();
        pm6Var.f407503e = pm6Var.f407502d;
        Fragment fragmentE = l.e("com.tencent.mm.ui.LauncherUI");
        pm6Var.f407505g = fragmentE == null ? "MoreTabUI" : fragmentE.getClass().getSimpleName();
        pm6Var.f407509n = fragmentE == null ? -1 : fragmentE.hashCode();
        String name = pm6Var.f407505g;
        pm6Var.f407504f = name;
        if (obj != null) {
            name = obj.getClass().getName();
        }
        pm6Var.f407506h = name;
        g gVar = g.f323015e;
        pm6Var.f407507i = 10;
        pm6Var.f407516u = 0;
        Map map = ox1.l.f323031a;
        ox1.l.f323035e.a(null, pm6Var);
    }

    public static c c() {
        if (f315093e == null) {
            synchronized (c.class) {
                if (f315093e == null) {
                    f315093e = new c();
                }
            }
        }
        return f315093e;
    }

    public void b(FragmentActivity fragmentActivity) {
        m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor, endHook", null);
        Fragment fragmentF = l.f(fragmentActivity, "com.tencent.mm.ui.MoreTabUI");
        if (fragmentF == null) {
            m2.e("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor, curFragment == null", null);
            return;
        }
        String canonicalName = fragmentF.getClass().getCanonicalName();
        if (!"com.tencent.mm.ui.MoreTabUI".equals(canonicalName)) {
            m2.e("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor endHook FALSE: %s", canonicalName);
        } else {
            m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor endHook real: %s", canonicalName);
            he0.a.h().r(this.f315096c, this.f315097d);
        }
    }

    public final void d(int i16, long j16) {
        this.f315095b = i16;
        a aVar = this.f315094a;
        if (aVar != null) {
            j jVar = (j) aVar;
            jVar.getClass();
            m2.j("HABBYGE-MALI.FragmentMonitor", "mHijackCallback, event: %d", Integer.valueOf(i16));
            k kVar = jVar.f307492a;
            if (kVar.f307496d) {
                e.a().e(i16 == 0 ? 300 : i16 == 1 ? 301 : -1, Long.valueOf(j16));
            } else {
                kVar.b(i16, j16);
            }
        }
    }

    public void e(FragmentActivity fragmentActivity, a aVar) {
        if (!ex1.a.d()) {
            m2.s("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor, startHook, fetchHellhoundConfig: FALSE", null);
            return;
        }
        m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor startHook", null);
        Fragment fragmentF = l.f(fragmentActivity, "com.tencent.mm.ui.MoreTabUI");
        if (fragmentF == null) {
            m2.e("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor startHook: curFragment == null", null);
            return;
        }
        String canonicalName = fragmentF.getClass().getCanonicalName();
        m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor startHook-2: %s", canonicalName);
        if (!"com.tencent.mm.ui.MoreTabUI".equals(canonicalName)) {
            m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor startHook Fail: %s", canonicalName);
            return;
        }
        this.f315094a = aVar;
        m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor startHook real: %s", canonicalName);
        he0.a.h().n(this.f315096c, this.f315097d);
    }
}
