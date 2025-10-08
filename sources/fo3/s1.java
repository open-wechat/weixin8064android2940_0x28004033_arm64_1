package fo3;

import android.content.Context;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.widget.ScanScrollTabView;
import com.tencent.mm.plugin.scanner.ui.widget.ScrollTab;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import go3.m3;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f232469a;

    /* renamed from: b, reason: collision with root package name */
    public ScanScrollTabView f232470b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f232471c;

    /* renamed from: d, reason: collision with root package name */
    public int f232472d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f232473e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f232474f;

    public s1(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f232469a = context;
        this.f232471c = new ArrayList();
        this.f232472d = -1;
        p1[] p1VarArr = new p1[3];
        String string = context.getString(z16 ? R.string.i99 : R.string.i9f);
        kotlin.jvm.internal.o.d(string);
        p1VarArr[0] = new p1(1, string);
        String string2 = context.getString(R.string.i9a);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        p1VarArr[1] = new p1(12, string2);
        String string3 = context.getString(R.string.i9e);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        p1VarArr[2] = new p1(3, string3);
        this.f232473e = ph5.c0.d(p1VarArr);
        this.f232474f = new HashMap();
    }

    public final boolean a(int i16, p1 p1Var) {
        int i17 = p1Var.f232455a;
        boolean z16 = (i17 != 3 || m3.b()) && i17 != 12;
        int i18 = p1Var.f232455a;
        if (!z16) {
            m2.s("MicroMsg.ScanScrollTabController", "initTabs tabId: %d not show", Integer.valueOf(i18));
            return false;
        }
        if (i18 == 12 && i9.DiscoveryScanRecognize.n()) {
            return false;
        }
        if (i18 == 3 && i9.DiscoveryScanTranslate.n()) {
            return false;
        }
        Context context = this.f232469a;
        kotlin.jvm.internal.o.g(context, "context");
        ScrollTab scrollTab = new ScrollTab(context, null);
        scrollTab.setTabId(i18);
        scrollTab.setTabTitle(p1Var.f232456b);
        this.f232474f.put(Integer.valueOf(i18), Integer.valueOf(i16));
        this.f232471c.add(scrollTab);
        ScanScrollTabView scanScrollTabView = this.f232470b;
        if (scanScrollTabView != null) {
            ArrayList arrayList = scanScrollTabView.f150330g;
            if (arrayList.contains(scrollTab)) {
                m2.s("MicroMsg.BaseScrollTabView", "addTab tab has been added and ignore, hashCode: %d", Integer.valueOf(scrollTab.hashCode()));
            } else {
                arrayList.size();
                scrollTab.setOnClickListener(new f(scanScrollTabView, arrayList.size(), scrollTab));
                arrayList.add(scrollTab);
                LinearLayout linearLayout = scanScrollTabView.f150327d;
                if (linearLayout == null) {
                    kotlin.jvm.internal.o.o("container");
                    throw null;
                }
                linearLayout.addView(scrollTab, new LinearLayout.LayoutParams(-2, -2));
                scanScrollTabView.k(scrollTab);
            }
        }
        m2.j("MicroMsg.ScanScrollTabController", "addTab index: %d, tabId: %d", Integer.valueOf(i16), Integer.valueOf(i18));
        return true;
    }

    public final void b(boolean z16) {
        m2.j("MicroMsg.ScanScrollTabController", "setAccessibilityAvailable :" + z16, null);
        ScanScrollTabView scanScrollTabView = this.f232470b;
        if (scanScrollTabView != null) {
            scanScrollTabView.setTabViewImportantForAccessibility(z16 ? 0 : 4);
        }
    }

    public final void c(boolean z16) {
        m2.j("MicroMsg.ScanScrollTabController", "setEnableSwitchTab enable: %b", Boolean.valueOf(z16));
        ScanScrollTabView scanScrollTabView = this.f232470b;
        if (scanScrollTabView != null) {
            scanScrollTabView.setEnableSwitchTab(z16);
        }
    }

    public final void d(int i16, int i17) {
        Integer num = (Integer) this.f232474f.get(Integer.valueOf(i16));
        m2.j("MicroMsg.ScanScrollTabController", "setSelectedTab tabId: %d, index: %s, tabSelectedAction: %d", Integer.valueOf(i16), num, Integer.valueOf(i17));
        if (num != null) {
            this.f232472d = num.intValue();
            ScanScrollTabView scanScrollTabView = this.f232470b;
            if (scanScrollTabView != null) {
                scanScrollTabView.j(num.intValue(), i17);
            }
        }
    }
}
