package mx1;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class g implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ h f307482a;

    public g(h hVar) {
        this.f307482a = hVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        MMFragmentActivity mMFragmentActivity;
        if (objArr != null) {
            if (!(objArr.length == 0)) {
                boolean zB = o.b(str2, "onPageSelected");
                h hVar = this.f307482a;
                if (!zB) {
                    if (o.b(str2, "onPageScrollStateChanged")) {
                        Object obj2 = objArr[0];
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                        if (((Integer) obj2).intValue() == 1) {
                            hVar.f307490h = true;
                            return;
                        } else {
                            hVar.getClass();
                            return;
                        }
                    }
                    return;
                }
                Object obj3 = objArr[0];
                o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj3).intValue();
                WeakReference weakReference = hVar.f307488f;
                if (weakReference == null || (mMFragmentActivity = (MMFragmentActivity) weakReference.get()) == null) {
                    return;
                }
                int i16 = hVar.f307486d;
                FragmentManager supportFragmentManager = mMFragmentActivity.getSupportFragmentManager();
                List<Fragment> fragments = supportFragmentManager == null ? null : supportFragmentManager.getFragments();
                Fragment fragmentA = (fragments == null || fragments.isEmpty() || i16 < 0 || i16 >= fragments.size()) ? null : l.a(i16, fragments, mMFragmentActivity);
                FragmentManager supportFragmentManager2 = mMFragmentActivity.getSupportFragmentManager();
                List<Fragment> fragments2 = supportFragmentManager2 == null ? null : supportFragmentManager2.getFragments();
                Fragment fragmentA2 = (fragments2 == null || fragments2.isEmpty() || iIntValue < 0 || iIntValue >= fragments2.size()) ? null : l.a(iIntValue, fragments2, mMFragmentActivity);
                StringBuilder sb6 = new StringBuilder("fragment, onPageSelected: runOnEnter: lastPos=");
                sb6.append(hVar.f307486d);
                sb6.append(", curPos=");
                sb6.append(iIntValue);
                sb6.append(", activity=");
                sb6.append(mMFragmentActivity.getClass().getCanonicalName());
                sb6.append(", lastFrag=");
                sb6.append(fragmentA != null ? fragmentA.getClass().getCanonicalName() : null);
                sb6.append(", curFrag=");
                sb6.append(fragmentA2 != null ? fragmentA2.getClass().getCanonicalName() : null);
                m2.j("HABBYGE-MALI.FragmentLauncherUIMonitor", sb6.toString(), null);
                if (hVar.f307490h) {
                    int i17 = hVar.f307486d;
                    String str4 = i17 != 0 ? i17 != 1 ? i17 != 2 ? i17 != 3 ? "-1" : "ff000004" : "ff000003" : "ff000002" : "ff000001";
                    pm6 pm6Var = new pm6();
                    pm6Var.f407502d = str4;
                    pm6Var.f407510o = System.currentTimeMillis();
                    pm6Var.f407503e = str4;
                    pm6Var.f407505g = fragmentA == null ? "null" : fx1.b.h(fragmentA.getClass().getName());
                    pm6Var.f407509n = fragmentA != null ? fragmentA.hashCode() : -1;
                    String str5 = pm6Var.f407505g;
                    pm6Var.f407504f = str5;
                    pm6Var.f407506h = str5;
                    ox1.g gVar = ox1.g.f323025r;
                    pm6Var.f407507i = 10;
                    pm6Var.f407516u = 0;
                    m2.j("HABBYGE-MALI.FragmentLauncherUIMonitor", "FragmentMonitor, onSwipEvent: pos=" + hVar.f307486d + "\n, page.name=" + pm6Var.f407505g + "\n, page.hashCode=" + pm6Var.f407509n + "\n, EventId=" + gVar + "\n, resId=" + str4, null);
                    Map map = ox1.l.f323031a;
                    ox1.l.f323035e.a(null, pm6Var);
                    hVar.f307490h = false;
                }
                hVar.f307486d = iIntValue;
                long jCurrentTimeMillis = System.currentTimeMillis();
                fx1.d dVar = hVar.f307483a;
                if (fragmentA != null && dVar != null) {
                    ((k) dVar).e(mMFragmentActivity, fragmentA.getClass().getCanonicalName(), fragmentA.hashCode(), jCurrentTimeMillis, true);
                }
                if (fragmentA2 == null || dVar == null) {
                    return;
                }
                ((k) dVar).f(mMFragmentActivity, fragmentA2, fragmentA2.getClass().getCanonicalName(), fragmentA2.hashCode(), jCurrentTimeMillis, true);
            }
        }
    }
}
