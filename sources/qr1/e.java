package qr1;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import androidx.viewpager.widget.ViewPager;
import bv4.w;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import lq1.y;
import lq1.z;

@cv4.b
/* loaded from: classes14.dex */
public class e extends w implements z {
    public static final Map C;
    public static final Map D;
    public static volatile e E;
    public final ie0.b A;
    public final ie0.d B;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f339255m;

    /* renamed from: w, reason: collision with root package name */
    public int f339265w;

    /* renamed from: x, reason: collision with root package name */
    public int f339266x;

    /* renamed from: y, reason: collision with root package name */
    public long f339267y;

    /* renamed from: z, reason: collision with root package name */
    public final String[] f339268z;

    /* renamed from: d, reason: collision with root package name */
    public final m f339249d = new m(this);

    /* renamed from: e, reason: collision with root package name */
    public final bs1.a f339250e = new bs1.a();

    /* renamed from: f, reason: collision with root package name */
    public final bs1.a f339251f = new bs1.a();

    /* renamed from: g, reason: collision with root package name */
    public final bs1.b f339252g = new bs1.b(R.id.pha);

    /* renamed from: h, reason: collision with root package name */
    public final bs1.b f339253h = new bs1.b(R.id.ph9);

    /* renamed from: i, reason: collision with root package name */
    public final Map f339254i = new WeakHashMap();

    /* renamed from: n, reason: collision with root package name */
    public final bs1.a f339256n = new bs1.a();

    /* renamed from: o, reason: collision with root package name */
    public final Map f339257o = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public final bs1.a f339258p = new bs1.a();

    /* renamed from: q, reason: collision with root package name */
    public final Map f339259q = new WeakHashMap();

    /* renamed from: r, reason: collision with root package name */
    public boolean f339260r = true;

    /* renamed from: s, reason: collision with root package name */
    public final List f339261s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final List f339262t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public float f339263u = 0.0f;

    /* renamed from: v, reason: collision with root package name */
    public int f339264v = 0;

    static {
        HashMap map = new HashMap();
        C = map;
        HashMap map2 = new HashMap();
        D = map2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("setAlpha", "(F)V"));
        arrayList.add(Pair.create("setVisibility", "(I)V"));
        map.put("android/view/View", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Pair.create("onScroll", "(Landroid/widget/AbsListView;III)V"));
        arrayList2.add(Pair.create("onScrollStateChanged", "(Landroid/widget/AbsListView;I)V"));
        map2.put("android/widget/AbsListView$OnScrollListener", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Pair.create("onScrollChange", "(Landroid/view/View;IIII)V"));
        map2.put("android/view/View$OnScrollChangeListener", arrayList3);
    }

    private e() {
        new ArrayList();
        this.f339268z = new String[]{"live_room_card", "live_gift_thing", "transpose_video_button", "live_square_room_card", "live_square_room_card_special_column", "profile_feed_card", "profile_feed_like_tabulation"};
        this.A = new f(this);
        this.B = new g(this);
    }

    public static void aa(final e eVar, View view, final int i16, final int i17) {
        eVar.getClass();
        if (view == null) {
            return;
        }
        zr1.i.a(new Runnable() { // from class: qr1.e$$q
            @Override // java.lang.Runnable
            public final void run() {
                this.f339298d.Ka(1, i16, i17);
            }
        });
    }

    public static e fa() {
        if (E == null) {
            synchronized (e.class) {
                if (E == null) {
                    E = new e();
                }
            }
        }
        return E;
    }

    public final void Ba(String str) {
        View view;
        if (ym5.l.e(str)) {
            return;
        }
        bs1.a aVar = this.f339250e;
        aVar.iterator();
        while (true) {
            if (!aVar.hasNext()) {
                view = null;
                break;
            } else {
                view = (View) aVar.next();
                if (ym5.l.c(br1.a.m(view), str)) {
                    break;
                }
            }
        }
        if (view != null) {
            kq1.a.ya().Wc(view);
        }
    }

    public void Ca(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        zr1.i.d(new Runnable() { // from class: qr1.e$$c
            @Override // java.lang.Runnable
            public final void run() {
                View view2;
                e eVar = this.f339271d;
                eVar.getClass();
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (view2 = (View) weakReference2.get()) == null) {
                    return;
                }
                eVar.f339250e.e(view2);
                eVar.ya(1, 0L);
            }
        }, 251L);
    }

    public final List Fa(View view, View view2, int i16) {
        List listFa;
        if (view != null && view2 != null) {
            boolean z16 = true;
            int i17 = i16 + 1;
            if (i17 <= 99 && view != view2) {
                ArrayList arrayList = new ArrayList();
                if (!(view instanceof ScrollView) && !(view instanceof ListView) && !(view instanceof RecyclerView) && !(view instanceof ViewPager) && !(view instanceof AppBarLayout)) {
                    z16 = false;
                }
                if (z16) {
                    arrayList.add(view);
                }
                Object parent = view.getParent();
                if (parent != null && (parent instanceof View) && (listFa = Fa((View) parent, view2, i17)) != null && listFa.size() > 0) {
                    arrayList.addAll(listFa);
                }
                return arrayList;
            }
            m2.j("Amoeba.ViewExposeMonitor", "[searchScrollableViews] deep : " + i17, null);
        }
        return null;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014e A[EDGE_INSN: B:311:0x014e->B:97:0x014e BREAK  A[LOOP:19: B:72:0x010c->B:315:?], EDGE_INSN: B:312:0x014e->B:97:0x014e BREAK  A[LOOP:19: B:72:0x010c->B:315:?], EDGE_INSN: B:313:0x014e->B:97:0x014e BREAK  A[LOOP:19: B:72:0x010c->B:315:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ia(final int r19) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qr1.e.Ia(int):void");
    }

    public void Ka(final int i16, int i17, int i18) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i17 == -1 || Math.abs(i17 - this.f339265w) > 300) {
            if ((i18 == -1 || Math.abs(i18 - this.f339266x) > 300) && jCurrentTimeMillis - this.f339267y > 300) {
                if (i17 != -1) {
                    this.f339265w = i17;
                }
                if (i18 != -1) {
                    this.f339266x = i18;
                }
                this.f339267y = jCurrentTimeMillis;
                zr1.i.a(new Runnable() { // from class: qr1.e$$f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f339277d.Ia(i16);
                    }
                });
            }
        }
    }

    public final void Ma(View view, int i16) {
        if (view != null || this.f339260r) {
            Object[] objArr = new Object[4];
            objArr[0] = br1.a.o(view) ? br1.a.m(view) : "";
            objArr[1] = Integer.valueOf(view.hashCode());
            objArr[2] = Integer.valueOf(view.getId());
            objArr[3] = view instanceof TextView ? ((TextView) view).getText() : "";
            m2.j("Amoeba.ViewExposeMonitor", "[viewExpose] viewId : %s, hash : %d, resId : %d, text : %s", objArr);
            Iterator it = ((ArrayList) this.f339262t).iterator();
            while (it.hasNext()) {
                ((y) it.next()).e(view, i16);
            }
            if (((WeakHashMap) this.f339254i).get(view) != null) {
                Iterator it5 = ((ArrayList) this.f339261s).iterator();
                if (it5.hasNext()) {
                    s.e.a(it5.next());
                    throw null;
                }
            }
            y yVar = (y) this.f339252g.c(view);
            if (yVar != null) {
                yVar.e(view, i16);
            }
            s.e.a(this.f339253h.c(view));
        }
    }

    public final void Na(View view, int i16) {
        if (view != null || this.f339260r) {
            Object[] objArr = new Object[4];
            objArr[0] = br1.a.o(view) ? br1.a.m(view) : "";
            objArr[1] = Integer.valueOf(view.hashCode());
            objArr[2] = Integer.valueOf(view.getId());
            objArr[3] = view instanceof TextView ? ((TextView) view).getText() : "";
            m2.j("Amoeba.ViewExposeMonitor", "[viewUnExpose] viewId : %s, hash : %d, resId : %d, text : %s", objArr);
            Iterator it = ((ArrayList) this.f339262t).iterator();
            while (it.hasNext()) {
                ((y) it.next()).f(view, i16);
            }
            if (((WeakHashMap) this.f339254i).get(view) != null) {
                Iterator it5 = ((ArrayList) this.f339261s).iterator();
                if (it5.hasNext()) {
                    s.e.a(it5.next());
                    throw null;
                }
            }
            y yVar = (y) this.f339252g.c(view);
            if (yVar != null) {
                yVar.f(view, i16);
            }
            s.e.a(this.f339253h.c(view));
        }
    }

    public Object da() {
        WeakReference weakReference;
        bs1.a aVar = this.f339256n;
        aVar.d();
        try {
            weakReference = (WeakReference) ((ArrayList) aVar.f17719d).get(((ArrayList) r0).size() - 1);
        } catch (IndexOutOfBoundsException unused) {
        }
        Object obj = weakReference != null ? weakReference.get() : null;
        if (obj != null) {
            return obj;
        }
        WeakReference weakReference2 = this.f339255m;
        if (weakReference2 != null) {
            return weakReference2.get();
        }
        return null;
    }

    public final long ga(View view) {
        if (view == null) {
            return 0L;
        }
        long jG = br1.a.g(view, "view_exp_min_time", 0L);
        if (jG > 0 || kq1.a.ya().f293563f == null) {
            return jG;
        }
        return 0L;
    }

    public final void ma(View view) {
        View viewH;
        AppBarLayout appBarLayout;
        if (view == null || (viewH = zr1.a.h(view)) == null) {
            return;
        }
        if (viewH.getClass().getSimpleName().equals("DecorView") && (viewH instanceof FrameLayout) && (viewH instanceof ViewGroup) && !(viewH instanceof RecyclerView) && viewH.getTag(R.id.jqa) == null) {
            try {
                l lVar = new l(this, viewH.getContext());
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(2.0E-9f));
                Collections.reverse(arrayList);
                ie0.a.d(lVar, arrayList.toArray(), "com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor", "addAssistMonitorView", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                lVar.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(lVar, "com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor", "addAssistMonitorView", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(lVar, arrayList2.toArray(), "com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor", "addAssistMonitorView", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                lVar.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(lVar, "com/tencent/mm/plugin/datareport/monitor/adapter/view/expose/ViewExposeMonitor", "addAssistMonitorView", "(Landroid/view/View;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((ViewGroup) viewH).addView(lVar, new ViewGroup.LayoutParams(0, 0));
                viewH.setTag(R.id.jqa, Boolean.TRUE);
            } catch (Error e16) {
                m2.e("Amoeba.ViewExposeMonitor", "[addAssistantView] fail, view : " + viewH + ", Error : " + e16.getMessage(), null);
            } catch (Exception e17) {
                m2.e("Amoeba.ViewExposeMonitor", "[addAssistantView] fail, view : " + viewH + ", Exception : " + e17.getMessage(), null);
            }
        }
        Object tag = view.getTag(R.id.p17);
        if (tag != null && (tag instanceof View.OnAttachStateChangeListener)) {
            view.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) tag);
        }
        h hVar = new h(this);
        view.addOnAttachStateChangeListener(hVar);
        view.setTag(R.id.p17, hVar);
        List listFa = Fa(view, viewH, 0);
        if (listFa != null) {
            ArrayList arrayList3 = (ArrayList) listFa;
            if (arrayList3.size() > 0) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    View view2 = (View) it.next();
                    if (!(view2 instanceof ScrollView) && !(view2 instanceof ListView)) {
                        if (view2 instanceof ViewPager) {
                            ViewPager viewPager = (ViewPager) view2;
                            if (viewPager != null) {
                                Object tag2 = viewPager.getTag(R.id.p1u);
                                if (tag2 != null && (tag2 instanceof ViewPager.OnPageChangeListener)) {
                                    viewPager.removeOnPageChangeListener((ViewPager.OnPageChangeListener) tag2);
                                }
                                j jVar = new j(this);
                                viewPager.addOnPageChangeListener(jVar);
                                viewPager.setTag(R.id.p1u, jVar);
                            }
                        } else if (view2 instanceof RecyclerView) {
                            RecyclerView recyclerView = (RecyclerView) view2;
                            if (recyclerView != null) {
                                Object tag3 = recyclerView.getTag(R.id.lqd);
                                if (tag3 != null && (tag3 instanceof t2)) {
                                    recyclerView.U0((t2) tag3);
                                }
                                i iVar = new i(this);
                                recyclerView.f(iVar);
                                recyclerView.setTag(R.id.lqd, iVar);
                            }
                        } else if ((view2 instanceof AppBarLayout) && (appBarLayout = (AppBarLayout) view2) != null) {
                            Object tag4 = appBarLayout.getTag(R.id.f39822w7);
                            if (tag4 != null && (tag4 instanceof com.google.android.material.appbar.e)) {
                                com.google.android.material.appbar.e eVar = (com.google.android.material.appbar.e) tag4;
                                List list = appBarLayout.f25913m;
                                if (list != null) {
                                    ((ArrayList) list).remove(eVar);
                                }
                            }
                            k kVar = new k(this, appBarLayout);
                            appBarLayout.a(kVar);
                            appBarLayout.setTag(R.id.f39822w7, kVar);
                        }
                    }
                }
            }
        }
    }

    public void sa(Object obj) {
        if (obj == null) {
            return;
        }
        if (!ar1.a.a().c(new or1.a(obj))) {
            this.f339255m = new WeakReference(obj);
            m2.j("Amoeba.ViewExposeMonitor", "[pageChange] page : " + obj, null);
        }
        zr1.i.a(new Runnable() { // from class: qr1.e$$i
            @Override // java.lang.Runnable
            public final void run() {
                this.f339281d.Ia(2);
            }
        });
    }

    public void ya(int i16, long j16) {
        m mVar = this.f339249d;
        mVar.f339314d = i16;
        zr1.i.f447206a.removeCallbacks(mVar);
        zr1.i.d(mVar, j16);
    }
}
