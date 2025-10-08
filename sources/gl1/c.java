package gl1;

import bv4.n0;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.plugin.webview.core.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import hl1.d;
import hl1.h;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import oy1.e;

/* loaded from: classes6.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f254261a;

    /* renamed from: b, reason: collision with root package name */
    public static final List f254262b;

    static {
        ArrayList arrayList = new ArrayList();
        f254262b = arrayList;
        if (a()) {
            arrayList.add(h.f263156a);
        }
        arrayList.add(d.f263151a);
    }

    public static final boolean a() {
        int i16;
        boolean z16;
        Boolean boolValueOf = null;
        if (f254261a == null) {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_webview_prefetcher_enable_fetch_content_by_web_transfer, 1);
            if (iSa != 1) {
                String str = z.f182616a;
                z16 = false;
            } else {
                z16 = true;
            }
            f254261a = Boolean.valueOf(z16);
            m2.j("MicroMsg.WebPrefetcherContentManager", "initConfig enableFetchContentByWebTransfer config: " + iSa + ", enable: " + f254261a, null);
        }
        if (r1.f171936a.a() && (i16 = s1.a().getInt("debugTransfer", -1)) != -1) {
            boolValueOf = Boolean.valueOf(i16 == 1);
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        Boolean bool = f254261a;
        o.d(bool);
        return bool.booleanValue();
    }
}
