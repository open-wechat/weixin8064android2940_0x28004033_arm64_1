package bl2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i0;
import l90.e$$a;
import nt0.kc;
import pp2.aa;
import vn.w0;

@cv4.b
/* loaded from: classes8.dex */
public final class p extends w implements aa {

    /* renamed from: g, reason: collision with root package name */
    public static final String f16934g = i0.a(p.class).d() + ".finder_shortcut_id";

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f16935d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f16936e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16937f;

    public static oh5.l fa(p pVar, int i16, int i17, Object obj) {
        String strO;
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        pVar.getClass();
        m90.h hVar = (m90.h) n0.c(m90.h.class);
        StringBuilder sb6 = new StringBuilder();
        String str = f16934g;
        sb6.append(str);
        sb6.append(i16);
        String string = sb6.toString();
        String strG = w0.g(true);
        ((l90.e) hVar).getClass();
        String strH = qi1.c.h(string, strG);
        String strO2 = null;
        if (strH != null) {
            m90.h hVar2 = (m90.h) n0.c(m90.h.class);
            byte[] bytes = strH.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            ((l90.e) hVar2).getClass();
            strO = qi1.c.o(bytes);
        } else {
            strO = null;
        }
        m90.h hVar3 = (m90.h) n0.c(m90.h.class);
        String str2 = str + i16;
        String strC = w0.c();
        ((l90.e) hVar3).getClass();
        String strH2 = qi1.c.h(str2, strC);
        if (strH != null) {
            m90.h hVar4 = (m90.h) n0.c(m90.h.class);
            kotlin.jvm.internal.o.d(strH2);
            byte[] bytes2 = strH2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            ((l90.e) hVar4).getClass();
            strO2 = qi1.c.o(bytes2);
        }
        return new oh5.l(strO, strO2);
    }

    public final void aa(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (ma(context)) {
            ga(context);
            return;
        }
        bv4.m mVarC = n0.c(m90.h.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        m90.e eVar = m90.e.FINDER;
        m90.g gVarJ = qi1.d.j(context, null, false, eVar, new e$$a());
        g0 g0Var = gVarJ.f303615c;
        if (g0Var != null) {
            this.f16935d = new WeakReference(g0Var);
        }
        v.J(null, new m(this, context));
        if (Build.VERSION.SDK_INT >= 26) {
            return;
        }
        bv4.m mVarC2 = n0.c(m90.h.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qi1.d.g(context, gVarJ.f303613a, gVarJ.f303614b, false, null, eVar, new n(this, context));
    }

    public void da(Activity activity, boolean z16) {
        g0 g0Var;
        View decorView;
        kotlin.jvm.internal.o.g(activity, "activity");
        bv4.m mVarC = n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.f119252ud).getValue()).p()).booleanValue();
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119267vd).getValue()).p()).booleanValue()) {
            sa(activity, zBooleanValue);
            return;
        }
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119222sd).getValue()).p()).booleanValue()) {
            Window window = activity.getWindow();
            View rootView = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getRootView();
            FinderShortcutsDrawer finderShortcutsDrawer = rootView != null ? (FinderShortcutsDrawer) rootView.findViewById(R.id.svn) : null;
            if (!(finderShortcutsDrawer instanceof FinderShortcutsDrawer)) {
                finderShortcutsDrawer = null;
            }
            boolean z17 = true;
            if (!(finderShortcutsDrawer != null && finderShortcutsDrawer.q())) {
                WeakReference weakReference = this.f16935d;
                if (!((weakReference == null || (g0Var = (g0) weakReference.get()) == null || !g0Var.isShowing()) ? false : true)) {
                    bv4.m mVarC2 = n0.c(l3.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    if (!((l3) mVarC2).ga(activity)) {
                        m2.j("FinderShortcutsService", "currentActivity is not in finder stack!", null);
                        return;
                    }
                    if (ma(activity)) {
                        m2.j("FinderShortcutsService", "shortcut is exist!", null);
                        return;
                    }
                    long jIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119237td).getValue()).p()).intValue();
                    long millis = TimeUnit.DAYS.toMillis(jIntValue);
                    bv4.m mVarC3 = n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    r4 r4Var = ((ap.i) mVarC3).f8372f.f17275a;
                    long jCurrentTimeMillis = (zBooleanValue ? System.currentTimeMillis() : kc.c()) - (r4Var != null ? r4Var.o("kFinderLastAddShortcutsShowTimeKey") : 0L);
                    if (jCurrentTimeMillis < millis) {
                        m2.j("FinderShortcutsService", "dayLimits = " + jIntValue + ", last show date is " + TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis) + " days ago!", null);
                        return;
                    }
                    Intent intent = activity.getIntent();
                    boolean z18 = intent != null && (intent.getFlags() & 1048576) > 0;
                    m2.j("FinderShortcutsService", "isLaunchedFromHistory = " + z18, null);
                    if (!z18) {
                        if (z16) {
                            if (this.f16937f) {
                                this.f16937f = false;
                            } else {
                                Intent intent2 = activity.getIntent();
                                boolean z19 = intent2 != null && intent2.getBooleanExtra("key_enter_from_desktop_shortcuts", false);
                                Intent intent3 = activity.getIntent();
                                if (intent3 != null) {
                                    intent3.putExtra("key_enter_from_desktop_shortcuts", false);
                                }
                                if (z19) {
                                    m2.j("FinderShortcutsService", "enter from shortcut!", null);
                                }
                            }
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                    }
                    if (z17) {
                        sa(activity, zBooleanValue);
                        return;
                    }
                    return;
                }
            }
            m2.j("FinderShortcutsService", "drawer or dialog is showing!", null);
        }
    }

    public final void ga(Context context) {
        FinderShortcutsDrawer finderShortcutsDrawer;
        g0 g0Var;
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = context.getString(R.string.ndp);
        b4Var.b(R.raw.toast_ok);
        b4Var.c();
        WeakReference weakReference = this.f16935d;
        if (weakReference != null && (g0Var = (g0) weakReference.get()) != null) {
            g0Var.dismiss();
        }
        this.f16935d = null;
        WeakReference weakReference2 = this.f16936e;
        if (weakReference2 != null && (finderShortcutsDrawer = (FinderShortcutsDrawer) weakReference2.get()) != null) {
            RecyclerViewDrawer.o(finderShortcutsDrawer, false, 1, null);
        }
        this.f16936e = null;
    }

    public final boolean ma(Context context) {
        List<v3.b> listEmptyList;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 30) {
            listEmptyList = v3.b.a(context, ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getShortcuts(4));
        } else if (i16 >= 25) {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(shortcutManager.getPinnedShortcuts());
            listEmptyList = v3.b.a(context, arrayList);
        } else {
            listEmptyList = Collections.emptyList();
        }
        if (listEmptyList == null || listEmptyList.isEmpty()) {
            return false;
        }
        oh5.l lVarFa = fa(this, 0, 1, null);
        for (v3.b bVar : listEmptyList) {
            String str = bVar != null ? bVar.f377984b : null;
            if (!(str != null && str.equals(lVarFa.f319907d))) {
                if (str != null && str.equals(lVarFa.f319908e)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void sa(android.app.Activity r11, boolean r12) {
        /*
            r10 = this;
            java.lang.Class<ap.i> r0 = ap.i.class
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r1 = "getService(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            ap.i r0 = (ap.i) r0
            kotlin.jvm.internal.h0 r1 = new kotlin.jvm.internal.h0
            r1.<init>()
            android.view.Window r2 = r11.getWindow()
            r3 = 0
            if (r2 == 0) goto L24
            android.view.View r2 = r2.getDecorView()
            if (r2 == 0) goto L24
            android.view.View r2 = r2.getRootView()
            goto L25
        L24:
            r2 = r3
        L25:
            if (r2 == 0) goto L4f
            r4 = 2131304462(0x7f09200e, float:1.8227067E38)
            android.view.View r4 = r2.findViewById(r4)
            boolean r5 = r4 instanceof com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer
            if (r5 == 0) goto L35
            r3 = r4
            com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer r3 = (com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer) r3
        L35:
            r1.f292782d = r3
            if (r3 != 0) goto L4f
            com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer r3 = new com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            r4 = r3
            r5 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r1.f292782d = r3
            android.view.ViewGroup$LayoutParams r11 = new android.view.ViewGroup$LayoutParams
            r4 = -1
            r11.<init>(r4, r4)
            s65.n6.c(r2, r3, r11)
        L4f:
            java.lang.ref.WeakReference r11 = new java.lang.ref.WeakReference
            java.lang.Object r2 = r1.f292782d
            r11.<init>(r2)
            r10.f16936e = r11
            java.lang.Object r11 = r1.f292782d
            com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer r11 = (com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer) r11
            if (r11 == 0) goto L66
            boolean r11 = r11.q()
            r2 = 1
            if (r11 != r2) goto L66
            goto L67
        L66:
            r2 = 0
        L67:
            if (r2 == 0) goto L6a
            return
        L6a:
            bl2.o r11 = new bl2.o
            bp.a r0 = r0.f8372f
            r11.<init>(r1, r12, r0)
            r0 = 1000(0x3e8, double:4.94E-321)
            ah0.v.T(r0, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bl2.p.sa(android.app.Activity, boolean):void");
    }
}
