package sk2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.share.FinderShareGuideManageUIC$videoFinishListener$2$1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.f4;
import com.tencent.mm.plugin.finder.viewmodel.component.hh;
import com.tencent.mm.plugin.finder.viewmodel.component.v40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes2.dex */
public final class u extends UIComponent {

    /* renamed from: d */
    public RecyclerView f357002d;

    /* renamed from: e */
    public BaseFeedLoader f357003e;

    /* renamed from: f */
    public long f357004f;

    /* renamed from: g */
    public int f357005g;

    /* renamed from: h */
    public boolean f357006h;

    /* renamed from: i */
    public boolean f357007i;

    /* renamed from: m */
    public final ArrayList f357008m;

    /* renamed from: n */
    public j f357009n;

    /* renamed from: o */
    public final oh5.g f357010o;

    /* renamed from: p */
    public boolean f357011p;

    /* renamed from: q */
    public boolean f357012q;

    /* renamed from: r */
    public de5.c f357013r;

    /* renamed from: s */
    public final oh5.g f357014s;

    /* renamed from: t */
    public boolean f357015t;

    /* renamed from: u */
    public final oh5.g f357016u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f357006h = true;
        this.f357008m = new ArrayList();
        this.f357010o = oh5.h.a(new q(this));
        this.f357014s = oh5.h.a(new t(this));
        this.f357016u = oh5.h.a(new s(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void G3(sk2.u r5, wq4.vk2 r6, java.lang.String r7, long r8, int r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk2.u.G3(sk2.u, wq4.vk2, java.lang.String, long, int, java.lang.Object):void");
    }

    public final s0 B3() {
        if (this.f357002d == null) {
            return null;
        }
        boolean z16 = false;
        if (this.f357004f == 0) {
            h3 h3VarP0 = C3().p0(0, false);
            if (h3VarP0 instanceof s0) {
                return (s0) h3VarP0;
            }
            return null;
        }
        RecyclerView.LayoutManager layoutManager = C3().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            h3 h3VarP02 = C3().p0(iW, false);
            s0 s0Var = h3VarP02 instanceof s0 ? (s0) h3VarP02 : null;
            BaseFinderFeed baseFinderFeed = s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null;
            if (!(baseFinderFeed instanceof BaseFinderFeed)) {
                baseFinderFeed = null;
            }
            if (baseFinderFeed != null && baseFinderFeed.getItemId() == this.f357004f) {
                z16 = true;
            }
            if (z16) {
                this.f357005g = iW;
                return s0Var;
            }
        }
        return null;
    }

    public final RecyclerView C3() {
        RecyclerView recyclerView = this.f357002d;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final d05.b0 D3(Class cls) {
        d05.b0 b0VarE;
        Fragment fragment = getFragment();
        if (fragment != null && (b0VarE = d05.z.f207384a.b(fragment).e(cls)) != null) {
            return b0VarE;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return d05.z.f207384a.a(activity).e(cls);
    }

    public final void E3(String source) {
        boolean z16;
        kotlin.jvm.internal.o.g(source, "source");
        if (this.f357011p) {
            BaseFeedLoader baseFeedLoader = this.f357003e;
            if (baseFeedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            if (baseFeedLoader.getDataListJustForAdapter().size() >= 2 && this.f357006h) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                if (((f4) d05.z.f207384a.a(activity).a(f4.class)).f126304x) {
                    return;
                }
                ArrayList arrayList = this.f357008m;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    j jVar = (j) it.next();
                    BaseFeedLoader baseFeedLoader2 = this.f357003e;
                    if (baseFeedLoader2 == null) {
                        kotlin.jvm.internal.o.o("feedLoader");
                        throw null;
                    }
                    jVar.F3(baseFeedLoader2.getDataListJustForAdapter());
                }
                s0 s0VarB3 = B3();
                if (s0VarB3 != null) {
                    if (arrayList.isEmpty()) {
                        z16 = false;
                    } else {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            if (((j) it5.next()).f356980f) {
                                z16 = true;
                                break;
                            }
                        }
                        z16 = false;
                    }
                    if (z16) {
                        m2.j("FinderShareGuideManageUIC", "handlePopupViews: return for source=" + source + ", uicTag=" + s0VarB3.f20434h, null);
                        return;
                    }
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        j jVar2 = (j) it6.next();
                        if (jVar2.M3() && !((Boolean) ((oh5.n) this.f357010o).getValue()).booleanValue()) {
                            m2.j("FinderShareGuideManageUIC", "handlePopupViews: source=" + source + ", uicTag=" + jVar2.getTag(), null);
                            jVar2.G3(C3());
                            jVar2.N3();
                            this.f357009n = jVar2;
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void F3(RecyclerView recyclerView, BaseFeedLoader feedLoader) {
        h0 h0Var;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f357002d = recyclerView;
        this.f357003e = feedLoader;
        C3().f(new p(this));
        e eVar = (e) D3(e.class);
        ArrayList arrayList = this.f357008m;
        if (eVar != null) {
            arrayList.add(eVar);
        }
        f0 f0Var = (f0) D3(f0.class);
        if (f0Var != null) {
            arrayList.add(f0Var);
        }
        if (!((Boolean) a20.f118939a.p0().p()).booleanValue() || (h0Var = (h0) D3(h0.class)) == null) {
            return;
        }
        arrayList.add(h0Var);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        getIntent().getBooleanExtra("is_from_ad", false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = false;
        if (!((v40) d05.z.f207384a.a(activity).a(v40.class)).C3()) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((hh) d05.z.f207384a.a(activity2).a(hh.class)).getClass();
            if (!((j1.u().d().o(y2.USERINFO_FINDER_FULL_FEED_GUIDE_BOOLEAN, false) ^ true) && j1.u().d().r(y2.USERINFO_FINDER_FULL_FEED_GUIDE_COUNT_INT, 0) < 3)) {
                z16 = true;
            }
        }
        this.f357006h = z16;
        ((FinderShareGuideManageUIC$videoFinishListener$2$1) ((oh5.n) this.f357014s).getValue()).alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        de5.c cVar = this.f357013r;
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f357006h = true;
        this.f357008m = new ArrayList();
        this.f357010o = oh5.h.a(new q(this));
        this.f357014s = oh5.h.a(new t(this));
        this.f357016u = oh5.h.a(new s(this));
    }
}
