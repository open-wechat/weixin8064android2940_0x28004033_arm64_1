package nr1;

import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c implements ie0.d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (obj instanceof Fragment) {
            if (!o.b(str2, d.f313419n)) {
                if (o.b(str2, d.f313420o)) {
                    m2.j("Amoeba.FragmentEventMonitor", "chatting fragment onPause", null);
                    d.f313412d.s((Fragment) obj, false);
                    return;
                }
                return;
            }
            Fragment fragment = (Fragment) obj;
            if (!fragment.isResumed() || fragment.isHidden()) {
                return;
            }
            d dVar = d.f313412d;
            if (d.f313422q == null) {
                d.f313422q = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_data_report_sdk_filter_chatting, false));
                m2.j("Amoeba.FragmentEventMonitor", "isFilterFirstChattingUI : " + d.f313422q, null);
            }
            Boolean bool = d.f313422q;
            if ((bool != null ? bool.booleanValue() : false) && d.f313423r) {
                d.f313423r = false;
                return;
            }
            ConcurrentHashMap concurrentHashMap = d.f313415g;
            if (!concurrentHashMap.containsKey(Integer.valueOf(fragment.hashCode()))) {
                concurrentHashMap.put(Integer.valueOf(fragment.hashCode()), new b(new WeakReference(obj), true));
            }
            m2.j("Amoeba.FragmentEventMonitor", "chatting fragment onResume", null);
            dVar.v(fragment);
        }
    }
}
