package bi2;

import android.view.View;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import bi2.c;
import bi2.x;
import bv4.n0;
import cg2.a;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.ui.special.fragment.LiveThemeFragmentViewCallback$feedUpdateEventListener$1;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dl.ka;
import dz0.w6;
import fg2.i0;
import fi2.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import ph5.j0;
import rg2.y2;
import sf2.f1;
import sf2.j5;
import wq4.al2;
import wq4.ay1;
import wq4.dr2;
import wq4.jp1;
import xb5.d;

/* loaded from: classes9.dex */
public final class x {
    public i0 A;
    public final b B;
    public final LiveThemeFragmentViewCallback$feedUpdateEventListener$1 C;
    public boolean D;

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f16351a;

    /* renamed from: b, reason: collision with root package name */
    public final View f16352b;

    /* renamed from: c, reason: collision with root package name */
    public final MMFinderFragment f16353c;

    /* renamed from: d, reason: collision with root package name */
    public final di2.a f16354d;

    /* renamed from: e, reason: collision with root package name */
    public final String f16355e;

    /* renamed from: f, reason: collision with root package name */
    public final String f16356f;

    /* renamed from: g, reason: collision with root package name */
    public final String f16357g;

    /* renamed from: h, reason: collision with root package name */
    public final int f16358h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16359i;

    /* renamed from: j, reason: collision with root package name */
    public final z f16360j;

    /* renamed from: k, reason: collision with root package name */
    public final x0 f16361k;

    /* renamed from: l, reason: collision with root package name */
    public final x0 f16362l;

    /* renamed from: m, reason: collision with root package name */
    public WxRecyclerView f16363m;

    /* renamed from: n, reason: collision with root package name */
    public WxRefreshLayout f16364n;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView.LayoutManager f16365o;

    /* renamed from: p, reason: collision with root package name */
    public final al2 f16366p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f16367q;

    /* renamed from: r, reason: collision with root package name */
    public a f16368r;

    /* renamed from: s, reason: collision with root package name */
    public ThemeLivingItemConvertFactory f16369s;

    /* renamed from: t, reason: collision with root package name */
    public dr2 f16370t;

    /* renamed from: u, reason: collision with root package name */
    public final yc2.d f16371u;

    /* renamed from: v, reason: collision with root package name */
    public final fi2.o f16372v;

    /* renamed from: w, reason: collision with root package name */
    public final y2 f16373w;

    /* renamed from: x, reason: collision with root package name */
    public tg2.m f16374x;

    /* renamed from: y, reason: collision with root package name */
    public final wh2.b f16375y;

    /* renamed from: z, reason: collision with root package name */
    public yf2.e f16376z;

    /* JADX WARN: Type inference failed for: r0v18, types: [com.tencent.mm.plugin.finder.nearby.ui.special.fragment.LiveThemeFragmentViewCallback$feedUpdateEventListener$1] */
    public x(final MMActivity context, View rootView, MMFinderFragment fragment, di2.a params) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        kotlin.jvm.internal.o.g(params, "params");
        this.f16351a = context;
        this.f16352b = rootView;
        this.f16353c = fragment;
        this.f16354d = params;
        String str = params.f211698b;
        this.f16355e = str;
        String str2 = params.f211699c;
        this.f16356f = str2;
        String str3 = "LiveSpecialFragmentViewCallback_" + str + '_' + str2;
        this.f16357g = str3;
        this.f16358h = params.f211701e;
        this.f16359i = params.f211702f;
        z zVar = params.f211704h;
        this.f16360j = zVar;
        this.f16361k = y0.b();
        this.f16362l = y0.a(p1.f293216c);
        this.f16367q = new ArrayList();
        this.f16371u = new yc2.d();
        this.f16372v = new fi2.o(context, 0, ((p0) zVar).f229565b);
        this.f16373w = new y2();
        d05.u uVar = d05.u.f207372a;
        c1 c1VarA = uVar.e(w6.class).a(wh2.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f16375y = (wh2.b) c1VarA;
        this.B = new b(this);
        this.C = new IListener<FeedUpdateEvent>(context) { // from class: com.tencent.mm.plugin.finder.nearby.ui.special.fragment.LiveThemeFragmentViewCallback$feedUpdateEventListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                ka kaVar = event.f51600g;
                int i16 = kaVar.f213390b;
                x xVar = this.f115176d;
                if (i16 != 8) {
                    if (i16 == 28) {
                        m2.j(xVar.f16357g, "TYPE_CHARGE_LIVE_PAY_SUCCESS charge_live id=" + kaVar.f213389a, null);
                        long j16 = kaVar.f213389a;
                        if (j16 != 0) {
                            try {
                                f1 f1VarD = d(j16);
                                if (f1VarD != null) {
                                    jp1 liveInfo = f1VarD.getFeedObject().getLiveInfo();
                                    ay1 ay1Var = liveInfo != null ? (ay1) liveInfo.getCustom(28) : null;
                                    if (ay1Var != null) {
                                        ay1Var.set(1, Boolean.TRUE);
                                    }
                                }
                            } catch (Exception e16) {
                                m2.e(xVar.f16357g, e16.getMessage(), null);
                            }
                        }
                    }
                } else if (a.f23646b) {
                    long j17 = kaVar.f213389a;
                    if (j17 != 0 && kaVar.f213392d == 1) {
                        try {
                            f1 f1VarD2 = d(j17);
                            if (f1VarD2 != null) {
                                e("\u666e\u901afeed", f1VarD2);
                            }
                        } catch (Exception e17) {
                            m2.e(xVar.f16357g, e17.getMessage(), null);
                        }
                    }
                }
                return true;
            }

            public final f1 d(long j16) {
                Object next;
                Iterator it = j0.G(this.f115176d.f16367q, f1.class).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    jp1 liveInfo = ((f1) next).getFeedObject().getLiveInfo();
                    boolean z16 = false;
                    if (liveInfo != null && liveInfo.getLong(0) == j16) {
                        z16 = true;
                    }
                    if (z16) {
                        break;
                    }
                }
                return (f1) next;
            }

            public final void e(String prefixTag, f1 feed) {
                o.g(prefixTag, "prefixTag");
                o.g(feed, "feed");
                x xVar = this.f115176d;
                String str4 = xVar.f16357g;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(prefixTag);
                sb6.append("-refreshLiveStatus ");
                sb6.append(feed.getFeedObject().getNickName());
                sb6.append('(');
                jp1 liveInfo = feed.getFeedObject().getLiveInfo();
                sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
                sb6.append(')');
                m2.j(str4, sb6.toString(), null);
                s00.x0 x0Var = (s00.x0) n0.c(s00.x0.class);
                jp1 liveInfo2 = feed.getFeedObject().getLiveInfo();
                long j16 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
                MMActivity mMActivity = xVar.f16351a;
                o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                c cVar = new c(feed, xVar);
                d dVar = d.f422270e;
                ((v4) x0Var).Fd(j16, 2, 10000L, mMActivity, cVar, 7);
            }
        };
        m2.j(str3, "#init", null);
        c1 c1VarA2 = uVar.d(fragment).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        jz.X3((jz) c1VarA2, b(), 0, null, 6, null);
        this.f16366p = ((jz) uVar.d(fragment).a(jz.class)).J3();
    }

    public static void d(x xVar, boolean z16, int i16, di5.l lVar, di5.l lVar2, int i17, Object obj) {
        di5.l lVar3 = (i17 & 4) != 0 ? null : lVar;
        di5.l lVar4 = (i17 & 8) != 0 ? null : lVar2;
        xVar.getClass();
        m2.j(xVar.f16357g, "#loadData fromHead=" + z16 + " containerId=" + xVar.f16359i + " pullType:" + i16 + " themeId: " + xVar.f16355e + " themeTag:" + xVar.f16356f, null);
        kotlinx.coroutines.l.d(xVar.f16362l, null, null, new r(xVar, i16, z16, lVar3, lVar4, null), 3, null);
    }

    public final void a(int i16) {
        ThemeLivingItemConvertFactory themeLivingItemConvertFactory;
        m2.j(this.f16357g, "adjustSquareStyle styleInfo: " + i16, null);
        if (i16 != 0) {
            if (i16 == 1 && (themeLivingItemConvertFactory = this.f16369s) != null) {
                themeLivingItemConvertFactory.setAspectRatio(1.3333334f);
                return;
            }
            return;
        }
        ThemeLivingItemConvertFactory themeLivingItemConvertFactory2 = this.f16369s;
        if (themeLivingItemConvertFactory2 == null) {
            return;
        }
        themeLivingItemConvertFactory2.setAspectRatio(1.7777778f);
    }

    public final int b() {
        if (this.f16354d.f211706j == 2) {
            return 329;
        }
        return this.f16358h == 11 ? 261 : 260;
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        for (j5 j5Var : this.f16367q) {
            if ((j5Var instanceof vg2.a) && !(j5Var instanceof ug2.o)) {
                arrayList.addAll(((vg2.a) j5Var).g());
            }
        }
        return arrayList;
    }

    public final void e(boolean z16, String str, boolean z17) {
        String str2 = this.f16357g;
        m2.j(str2, "#onRvRefreshOrLoadMoreCall isRefresh=" + z16 + " source=" + str, null);
        if (this.D) {
            m2.j(str2, "#onRvRefreshOrLoadMoreCall isRefresh=" + z16 + " but is running! Get out.", null);
            return;
        }
        this.D = true;
        if (z17) {
            d(this, true, 1, null, new u(this), 4, null);
        } else if (z16) {
            d(this, true, 1, null, new w(this), 4, null);
        } else {
            d(this, false, 2, null, new v(this), 4, null);
        }
    }
}
