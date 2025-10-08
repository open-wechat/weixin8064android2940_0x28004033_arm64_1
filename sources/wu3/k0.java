package wu3;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAnimContainer;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class k0 {
    public static final r E = new r(null);
    public final z A;
    public final di5.a B;
    public final di5.a C;
    public final di5.l D;

    /* renamed from: a */
    public final int f417421a;

    /* renamed from: b */
    public OverScrollRecyclerView f417422b;

    /* renamed from: c */
    public Activity f417423c;

    /* renamed from: d */
    public SnsInfo f417424d;

    /* renamed from: e */
    public au3.n f417425e;

    /* renamed from: f */
    public u f417426f;

    /* renamed from: g */
    public final v0 f417427g;

    /* renamed from: h */
    public final z0 f417428h;

    /* renamed from: i */
    public boolean f417429i;

    /* renamed from: j */
    public final Handler f417430j;

    /* renamed from: k */
    public boolean f417431k;

    /* renamed from: l */
    public final boolean f417432l;

    /* renamed from: m */
    public final oh5.g f417433m;

    /* renamed from: n */
    public final oh5.g f417434n;

    /* renamed from: o */
    public s0 f417435o;

    /* renamed from: p */
    public int f417436p;

    /* renamed from: q */
    public int f417437q;

    /* renamed from: r */
    public t f417438r;

    /* renamed from: s */
    public s f417439s;

    /* renamed from: t */
    public h1 f417440t;

    /* renamed from: u */
    public int f417441u;

    /* renamed from: v */
    public final d0 f417442v;

    /* renamed from: w */
    public final Rect f417443w;

    /* renamed from: x */
    public boolean f417444x;

    /* renamed from: y */
    public final b0 f417445y;

    /* renamed from: z */
    public final y f417446z;

    public k0(int i16) {
        this.f417421a = i16;
        v0 v0Var = new v0(i16);
        this.f417427g = v0Var;
        this.f417428h = new z0(v0Var);
        boolean z16 = true;
        this.f417429i = true;
        this.f417430j = new Handler(Looper.getMainLooper());
        SnsMethodCalculate.markStartTimeMs("isSmoothMode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        boolean z17 = false;
        try {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ad_lookbook_smooth_mode, 1) <= 0) {
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("isSmoothMode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            z17 = z16;
        } catch (Throwable th6) {
            m2.e("AdLookbookLogic", "isSmoothMode, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("isSmoothMode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        }
        this.f417432l = z17;
        this.f417433m = oh5.h.a(new x(this));
        this.f417434n = oh5.h.a(new w(this));
        this.f417437q = 3;
        this.f417442v = new d0(this);
        this.f417443w = new Rect();
        this.f417445y = new b0(this);
        this.f417446z = new y(this);
        this.A = new z(this);
        this.B = new e0(this);
        this.C = new g0(this);
        this.D = new h0(this);
    }

    public static final /* synthetic */ v0 a(k0 k0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        v0 v0Var = k0Var.f417427g;
        SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        return v0Var;
    }

    public static final /* synthetic */ boolean b(k0 k0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMIsPausedVideoPlay$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        boolean z16 = k0Var.f417429i;
        SnsMethodCalculate.markEndTimeMs("access$getMIsPausedVideoPlay$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        return z16;
    }

    public static final int c(k0 k0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMMinTriggerDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getMMinTriggerDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        int iIntValue = ((Number) ((oh5.n) k0Var.f417433m).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getMMinTriggerDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMMinTriggerDistance", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        return iIntValue;
    }

    public static final /* synthetic */ OverScrollRecyclerView d(k0 k0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMRecyclerView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        OverScrollRecyclerView overScrollRecyclerView = k0Var.f417422b;
        SnsMethodCalculate.markEndTimeMs("access$getMRecyclerView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        return overScrollRecyclerView;
    }

    public final boolean e() {
        ADXml adXml;
        m mVar;
        SnsMethodCalculate.markStartTimeMs("isShowCharmImage", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsInfo snsInfo = this.f417424d;
        String strB = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (mVar = adXml.adLookbookInfo) == null) ? null : mVar.b();
        boolean z16 = !(strB == null || strB.length() == 0);
        SnsMethodCalculate.markEndTimeMs("isShowCharmImage", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x011f A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:154:0x00a9, B:156:0x00ad, B:158:0x00b3, B:160:0x00b7, B:164:0x00be, B:167:0x00c6, B:169:0x00cc, B:172:0x00e7, B:174:0x00ea, B:176:0x00ee, B:178:0x00f4, B:180:0x00f8, B:183:0x00fe, B:185:0x0104, B:188:0x010f, B:190:0x0115, B:192:0x0119, B:196:0x0126, B:193:0x011f), top: B:255:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.k0.f():void");
    }

    public final void g(t lookbookContext, au3.n nVar, u uVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        kotlin.jvm.internal.o.g(lookbookContext, "lookbookContext");
        if (lookbookContext.b() == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        Activity activity = lookbookContext.f417498a;
        if (activity == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        this.f417438r = lookbookContext;
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        this.f417423c = activity;
        this.f417422b = lookbookContext.b();
        this.f417425e = nVar;
        this.f417426f = uVar;
        SnsMethodCalculate.markStartTimeMs("initPlayNumConfig", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        try {
            Result.Companion companion = Result.INSTANCE;
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ad_lookbook_max_play_video_num, 3);
            this.f417437q = Math.max(iSa, 1);
            m2.j("AdLookbookLogic", "initPlayNumConfig, cfg=" + iSa + ", maxPlayVideoNum=" + this.f417437q, null);
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        SnsMethodCalculate.markEndTimeMs("initPlayNumConfig", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        OverScrollRecyclerView overScrollRecyclerView = this.f417422b;
        if (overScrollRecyclerView != null) {
            overScrollRecyclerView.setOverScrollMode(2);
            overScrollRecyclerView.setLayoutManager(new LinearLayoutManager(this.f417423c, 0, false));
            SnsMethodCalculate.markStartTimeMs("getMItemSpace", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            int iIntValue = ((Number) ((oh5.n) this.f417434n).getValue()).intValue();
            SnsMethodCalculate.markEndTimeMs("getMItemSpace", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            overScrollRecyclerView.N(new a(iIntValue));
            overScrollRecyclerView.f(this.f417442v);
            overScrollRecyclerView.O(this.f417446z);
            overScrollRecyclerView.setHasFixedSize(true);
            overScrollRecyclerView.setMaxOverScrollDistance(is4.a.b(this.f417423c, 64) * 2);
            overScrollRecyclerView.setOnOverScrollActionListener(this.f417445y);
            if (this.f417432l) {
                overScrollRecyclerView.setItemViewCacheSize(7);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
    }

    public final boolean h(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        OverScrollRecyclerView overScrollRecyclerView = this.f417422b;
        c2 adapter = overScrollRecyclerView != null ? overScrollRecyclerView.getAdapter() : null;
        g gVar = adapter instanceof g ? (g) adapter : null;
        int i17 = i16 == -1 ? 0 : i16;
        q qVarV = gVar != null ? gVar.v(i17) : null;
        au3.n nVar = this.f417425e;
        if ((qVarV != null ? qVarV.a() : null) == null || this.f417424d == null || nVar == null) {
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return false;
        }
        m2.j("AdLookbookLogic", "onItemClick, handleClick, pos=" + i16 + ", realPos=" + i17, null);
        f0 f0Var = new f0(this, view);
        SnsMethodCalculate.markStartTimeMs("setCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        nVar.f9344l = f0Var;
        SnsMethodCalculate.markEndTimeMs("setCardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        int i18 = pw3.l0.R(this.f417424d) ? 1 : 2;
        AdClickActionInfo adClickActionInfoA = qVarV.a();
        if (adClickActionInfoA != null) {
            if (i16 == -1) {
                adClickActionInfoA.f152819a = 27;
            } else {
                adClickActionInfoA.f152819a = 19;
            }
        }
        nVar.n(new au3.c(qVarV.a(), this.f417424d, i17, null, false, i18, false, null, 216, null));
        nVar.k(view);
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        return true;
    }

    public final void i(SnsInfo snsInfo, s itemSize, int i16, boolean z16) {
        z0 z0Var;
        v0 v0Var;
        boolean z17;
        ImageView imageViewA;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewStub viewStub;
        l lVar;
        m mVar;
        c2 adapter;
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        kotlin.jvm.internal.o.g(itemSize, "itemSize");
        if (snsInfo == null) {
            m2.e("AdLookbookLogic", "onRefresh, newSnsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        this.f417439s = itemSize;
        SnsInfo snsInfo2 = this.f417424d;
        if (snsInfo2 != null) {
            if (snsInfo2.field_snsId == snsInfo.field_snsId && !z16) {
                m2.j("AdLookbookLogic", "onRefresh, ad no change, needNotify=" + this.f417431k, null);
                if (this.f417431k) {
                    this.f417431k = false;
                    OverScrollRecyclerView overScrollRecyclerView = this.f417422b;
                    if (overScrollRecyclerView != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(overScrollRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic", "onRefresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic$ItemSize;IZ)V", "Undefined", "scrollToPosition", "(I)V");
                        overScrollRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(overScrollRecyclerView, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic", "onRefresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic$ItemSize;IZ)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                    this.f417441u = 0;
                    t tVar = this.f417438r;
                    ImageView imageViewA2 = tVar != null ? tVar.a() : null;
                    if (imageViewA2 != null) {
                        imageViewA2.setTranslationX(0.0f);
                    }
                    OverScrollRecyclerView overScrollRecyclerView2 = this.f417422b;
                    if (overScrollRecyclerView2 != null && (adapter = overScrollRecyclerView2.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
                h1 h1Var = this.f417440t;
                if (h1Var != null) {
                    ADXml adXml = snsInfo.getAdXml();
                    if (adXml == null || (mVar = adXml.adLookbookInfo) == null) {
                        lVar = null;
                    } else {
                        SnsMethodCalculate.markStartTimeMs("getSplashCardInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                        lVar = mVar.f417456f;
                        SnsMethodCalculate.markEndTimeMs("getSplashCardInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
                    }
                    h1Var.d(lVar, this.f417424d, i16, itemSize, false);
                }
                SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
                return;
            }
            m2.s("AdLookbookLogic", "item reuse", null);
        }
        v0 v0Var2 = this.f417427g;
        v0Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("clearAll", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        m2.j("AdLookbookStatistic", "clear", null);
        v0Var2.f417518b = null;
        v0Var2.f417519c = "";
        v0Var2.c();
        SnsMethodCalculate.markEndTimeMs("clearAll", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        z0 z0Var2 = this.f417428h;
        z0Var2.c();
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
        m2.e("AdLookbookVideoManager", "clear", null);
        z0Var2.f417536d.removeCallbacksAndMessages(null);
        z0Var2.f417535c.clear();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
        this.f417436p = 0;
        this.f417441u = 0;
        String strV = pw3.x0.V(snsInfo2);
        String strV2 = pw3.x0.V(snsInfo);
        m2.s("AdLookbookLogic", "ad changed, oldAd=" + strV + ", newAd=" + strV2 + ", isSizeChanged=" + z16 + ", hash=" + hashCode(), null);
        ADXml adXml2 = snsInfo.getAdXml();
        m mVar2 = adXml2 != null ? adXml2.adLookbookInfo : null;
        if (mVar2 == null) {
            m2.e("AdLookbookLogic", "onRefresh, lookbookInfo==null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 25);
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("initSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        v0Var2.f417518b = snsInfo;
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        if (strT0 == null) {
            strT0 = "";
        }
        v0Var2.f417519c = strT0;
        m2.j("AdLookbookStatistic", "initSnsInfo, snsId=" + v0Var2.f417519c, null);
        SnsMethodCalculate.markEndTimeMs("initSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        this.f417424d = snsInfo;
        Activity activity = this.f417423c;
        if (activity != null) {
            m2.j("AdLookbookLogic", "onRefresh, setAdapter, snsId=" + strV2, null);
            this.f417431k = false;
            OverScrollRecyclerView overScrollRecyclerView3 = this.f417422b;
            if (overScrollRecyclerView3 != null) {
                g gVar = new g(activity, snsInfo, itemSize, mVar2, overScrollRecyclerView3);
                SnsMethodCalculate.markStartTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
                gVar.f417381q = this.A;
                SnsMethodCalculate.markEndTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
                gVar.setHasStableIds(true);
                overScrollRecyclerView3.setAdapter(gVar);
            }
        }
        Activity activity2 = this.f417423c;
        if (activity2 == null) {
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        s0 s0Var = this.f417435o;
        l0 l0Var = s0.f417476v;
        if (s0Var == null && l0Var.b(mVar2, true)) {
            this.f417435o = new s0(activity2, this.f417421a);
        }
        s0 s0Var2 = this.f417435o;
        if (s0Var2 == null) {
            z0Var = z0Var2;
            v0Var = v0Var2;
        } else {
            t tVar2 = this.f417438r;
            if (tVar2 != null) {
                SnsMethodCalculate.markStartTimeMs("getRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                SnsMethodCalculate.markEndTimeMs("getRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                viewGroup = tVar2.f417501d;
            } else {
                viewGroup = null;
            }
            t tVar3 = this.f417438r;
            if (tVar3 != null) {
                SnsMethodCalculate.markStartTimeMs("getContentKeeperLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                SnsMethodCalculate.markEndTimeMs("getContentKeeperLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                viewGroup2 = tVar3.f417502e;
            } else {
                viewGroup2 = null;
            }
            t tVar4 = this.f417438r;
            if (tVar4 != null) {
                SnsMethodCalculate.markStartTimeMs("getPagAnimContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                SnsMethodCalculate.markEndTimeMs("getPagAnimContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
                viewStub = tVar4.f417503f;
            } else {
                viewStub = null;
            }
            SnsMethodCalculate.markStartTimeMs("getItemCardHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            SnsMethodCalculate.markEndTimeMs("getItemCardHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            SnsMethodCalculate.markStartTimeMs("initPagAnimContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            if (viewGroup == null) {
                SnsMethodCalculate.markEndTimeMs("initPagAnimContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                z0Var = z0Var2;
                v0Var = v0Var2;
            } else {
                z0Var = z0Var2;
                SnsMethodCalculate.markStartTimeMs("hasPagAnimInfo$default", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
                v0Var = v0Var2;
                boolean zB = l0Var.b(mVar2, false);
                SnsMethodCalculate.markEndTimeMs("hasPagAnimInfo$default", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$Companion");
                if (zB) {
                    StringBuilder sb6 = new StringBuilder("init, hasPagAnimInfo, itemH=");
                    int i17 = itemSize.f417475d;
                    sb6.append(i17);
                    m2.j("AdLookbookPagAnimLogic", sb6.toString(), null);
                    if (viewStub != null && s0Var2.f417481e == null) {
                        View viewInflate = viewStub.inflate();
                        s0Var2.f417481e = viewInflate instanceof AdLookbookAnimContainer ? (AdLookbookAnimContainer) viewInflate : null;
                    }
                    if (i17 < 0) {
                        m2.e("AdLookbookPagAnimLogic", "init, itemCardHeight=0", null);
                        SnsMethodCalculate.markEndTimeMs("initPagAnimContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                    } else {
                        AdLookbookAnimContainer adLookbookAnimContainer = s0Var2.f417481e;
                        if (adLookbookAnimContainer == null) {
                            SnsMethodCalculate.markEndTimeMs("initPagAnimContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                        } else {
                            adLookbookAnimContainer.setVisibility(0);
                            s0Var2.a();
                            SnsMethodCalculate.markStartTimeMs("setBreakFrame", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                            bv3.y0.l(viewGroup2, false);
                            ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                viewTreeObserver.addOnPreDrawListener(new p0(viewGroup, adLookbookAnimContainer, i17));
                            }
                            SnsMethodCalculate.markEndTimeMs("setBreakFrame", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                            boolean z18 = x8.f182599a;
                            if (strV2 == null) {
                                strV2 = "";
                            }
                            s0Var2.f417478b = strV2;
                            s0Var2.f417486j = i17;
                            s0Var2.f417479c = mVar2;
                            s0Var2.f417480d = mVar2.e();
                            SnsMethodCalculate.markEndTimeMs("initPagAnimContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                        }
                    }
                } else {
                    m2.j("AdLookbookPagAnimLogic", "init, noPagAnimInfo", null);
                    s0Var2.a();
                    AdLookbookAnimContainer adLookbookAnimContainer2 = s0Var2.f417481e;
                    if (adLookbookAnimContainer2 != null) {
                        adLookbookAnimContainer2.setVisibility(8);
                    }
                    SnsMethodCalculate.markEndTimeMs("initPagAnimContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
                }
            }
        }
        t tVar5 = this.f417438r;
        if (tVar5 == null || (imageViewA = tVar5.a()) == null) {
            z17 = false;
        } else if (e()) {
            z17 = false;
            imageViewA.setVisibility(0);
            bv3.m.a(mVar2.b(), imageViewA);
        } else {
            z17 = false;
            imageViewA.setVisibility(8);
        }
        t tVar6 = this.f417438r;
        if (tVar6 == null) {
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("hasSplashCardInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        boolean z19 = mVar2.f417456f != null ? true : z17;
        SnsMethodCalculate.markEndTimeMs("hasSplashCardInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        if (z19 && this.f417440t == null) {
            h1 h1Var2 = new h1(tVar6, z0Var, v0Var);
            di5.a cardShowAction = this.B;
            SnsMethodCalculate.markStartTimeMs("setOnCardShowAction", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            kotlin.jvm.internal.o.g(cardShowAction, "cardShowAction");
            h1Var2.f417394h = cardShowAction;
            SnsMethodCalculate.markEndTimeMs("setOnCardShowAction", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            di5.a endAction = this.C;
            SnsMethodCalculate.markStartTimeMs("setOnAnimEndAction", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            kotlin.jvm.internal.o.g(endAction, "endAction");
            h1Var2.f417396j = endAction;
            SnsMethodCalculate.markEndTimeMs("setOnAnimEndAction", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            di5.l cardClickAction = this.D;
            SnsMethodCalculate.markStartTimeMs("setOnCardClickAction", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            kotlin.jvm.internal.o.g(cardClickAction, "cardClickAction");
            h1Var2.f417395i = cardClickAction;
            SnsMethodCalculate.markEndTimeMs("setOnCardClickAction", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            this.f417440t = h1Var2;
        }
        h1 h1Var3 = this.f417440t;
        if (h1Var3 != null) {
            SnsMethodCalculate.markStartTimeMs("getSplashCardInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
            l lVar2 = mVar2.f417456f;
            SnsMethodCalculate.markEndTimeMs("getSplashCardInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
            h1Var3.d(lVar2, this.f417424d, i16, itemSize, true);
        }
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.k0.j():void");
    }

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        m2.j("AdLookbookLogic", "onUIDestroy", null);
        this.f417431k = true;
        this.f417429i = true;
        this.f417430j.removeCallbacksAndMessages(null);
        this.f417428h.c();
        s0 s0Var = this.f417435o;
        if (s0Var != null) {
            SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
            m2.j("AdLookbookPagAnimLogic", "onUIDestroy", null);
            s0Var.f417489m.removeCallbacksAndMessages(null);
            s0Var.b();
            SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(boolean r11) {
        /*
            r10 = this;
            java.lang.String r0 = "pauseAllPlay"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            android.os.Handler r2 = r10.f417430j
            r3 = 0
            r2.removeCallbacksAndMessages(r3)
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r2 = r10.f417422b
            if (r2 == 0) goto L17
            androidx.recyclerview.widget.c2 r2 = r2.getAdapter()
            goto L18
        L17:
            r2 = r3
        L18:
            boolean r4 = r2 instanceof wu3.g
            if (r4 == 0) goto L1f
            wu3.g r2 = (wu3.g) r2
            goto L20
        L1f:
            r2 = r3
        L20:
            if (r2 == 0) goto L7a
            int r4 = r2.getItemCount()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "pauseAllPlay, count="
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = ", showIcon="
            r5.append(r6)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "AdLookbookLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r3)
            r5 = 0
            r6 = r5
        L44:
            if (r6 >= r4) goto L6f
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r7 = r10.f417422b
            if (r7 == 0) goto L4f
            androidx.recyclerview.widget.h3 r7 = r7.o0(r6)
            goto L50
        L4f:
            r7 = r3
        L50:
            boolean r8 = r7 instanceof wu3.b
            if (r8 == 0) goto L57
            wu3.b r7 = (wu3.b) r7
            goto L58
        L57:
            r7 = r3
        L58:
            wu3.q r8 = r2.v(r6)
            if (r8 == 0) goto L66
            boolean r8 = r8.c()
            r9 = 1
            if (r8 != r9) goto L66
            goto L67
        L66:
            r9 = r5
        L67:
            if (r9 == 0) goto L6c
            r10.m(r6, r7, r11)
        L6c:
            int r6 = r6 + 1
            goto L44
        L6f:
            wu3.h1 r11 = r10.f417440t
            if (r11 == 0) goto L76
            r11.c()
        L76:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L7a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.k0.l(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(int r8, wu3.b r9, boolean r10) {
        /*
            r7 = this;
            java.lang.String r0 = "pauseVideo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r9 == 0) goto L10
            android.widget.FrameLayout r3 = r9.h()
            goto L11
        L10:
            r3 = r2
        L11:
            java.lang.String r4 = "getVideoViewInContainer"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            boolean r6 = bv3.y0.e(r3)
            if (r6 == 0) goto L31
            if (r3 == 0) goto L26
            r6 = 0
            android.view.View r3 = r3.getChildAt(r6)
            goto L27
        L26:
            r3 = r2
        L27:
            boolean r6 = r3 instanceof com.tencent.mm.plugin.sns.ui.OnlineVideoView
            if (r6 == 0) goto L31
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r3 = (com.tencent.mm.plugin.sns.ui.OnlineVideoView) r3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            goto L35
        L31:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            r3 = r2
        L35:
            if (r3 == 0) goto L3a
            r3.C()
        L3a:
            if (r9 == 0) goto L41
            android.widget.ImageView r9 = r9.i()
            goto L42
        L41:
            r9 = r2
        L42:
            r7.n(r9, r10)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r4 = "pauseVideo, pos="
            r9.<init>(r4)
            r9.append(r8)
            java.lang.String r8 = ", isPlaying="
            r9.append(r8)
            if (r3 == 0) goto L60
            boolean r8 = r3.t()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L61
        L60:
            r8 = r2
        L61:
            r9.append(r8)
            java.lang.String r8 = ", showPauseIcon="
            r9.append(r8)
            r9.append(r10)
            java.lang.String r8 = r9.toString()
            java.lang.String r9 = "AdLookbookLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r8, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.k0.m(int, wu3.b, boolean):void");
    }

    public final void n(View view, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setVideoStatusIconVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("setVideoStatusIconVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            return;
        }
        if (z16) {
            if (view.getVisibility() != 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic", "setVideoStatusIconVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic", "setVideoStatusIconVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (view.getVisibility() == 0) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic", "setVideoStatusIconVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic", "setVideoStatusIconVisibility", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("setVideoStatusIconVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
    }

    public final void o() {
        SnsInfo snsInfo;
        ViewGroup viewGroup;
        String str;
        SnsMethodCalculate.markStartTimeMs("startPlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        this.f417429i = false;
        h1 h1Var = this.f417440t;
        if (h1Var != null && h1Var.b()) {
            h1 h1Var2 = this.f417440t;
            if (h1Var2 != null) {
                SnsMethodCalculate.markStartTimeMs("startVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                l lVar = h1Var2.f417401o;
                if (lVar == null || (snsInfo = h1Var2.f417400n) == null || (viewGroup = h1Var2.f417391e) == null) {
                    SnsMethodCalculate.markEndTimeMs("startVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                } else {
                    m2.j("SplashCardLogic", "startPlay", null);
                    nr3.e0.b(snsInfo, lVar.a());
                    z0 z0Var = h1Var2.f417388b;
                    if (z0Var != null) {
                        str = "SplashCardLogic";
                        z0Var.a(-1, viewGroup, snsInfo, lVar.a(), true);
                    } else {
                        str = "SplashCardLogic";
                    }
                    SnsMethodCalculate.markStartTimeMs("startVideoUpdateTimer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                    m2.j(str, "startVideoUpdateTimer", null);
                    h1Var2.f417404r.c(200L, 200L);
                    SnsMethodCalculate.markEndTimeMs("startVideoUpdateTimer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                    ImageView imageView = h1Var2.f417393g;
                    if (imageView != null) {
                        imageView.setVisibility(4);
                    }
                    SnsMethodCalculate.markEndTimeMs("startVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
                }
            }
            SnsMethodCalculate.markStartTimeMs("hideVideoStatusIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            try {
                OverScrollRecyclerView overScrollRecyclerView = this.f417422b;
                RecyclerView.LayoutManager layoutManager = overScrollRecyclerView != null ? overScrollRecyclerView.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                int iW = linearLayoutManager != null ? linearLayoutManager.w() : -1;
                int iY = linearLayoutManager != null ? linearLayoutManager.y() : -1;
                m2.j("AdLookbookLogic", "hideVideoStatusIcon, firstPos=" + iW + ", lastPos=" + iY, null);
                if (iW != -1 && iY != -1) {
                    int i16 = iY + 1;
                    while (iW < i16) {
                        OverScrollRecyclerView overScrollRecyclerView2 = this.f417422b;
                        h3 h3VarO0 = overScrollRecyclerView2 != null ? overScrollRecyclerView2.o0(iW) : null;
                        b bVar = h3VarO0 instanceof b ? (b) h3VarO0 : null;
                        n(bVar != null ? bVar.i() : null, false);
                        iW++;
                    }
                }
            } catch (Exception e16) {
                m2.e("AdLookbookLogic", "hideVideoStatusIcon, exp=" + e16, null);
            }
            SnsMethodCalculate.markEndTimeMs("hideVideoStatusIcon", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        } else {
            p();
            SnsMethodCalculate.markStartTimeMs("triggerPlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            this.f417430j.postDelayed(new i0(this), 150L);
            SnsMethodCalculate.markEndTimeMs("triggerPlayThemePag", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
            OverScrollRecyclerView overScrollRecyclerView3 = this.f417422b;
            if (overScrollRecyclerView3 != null) {
                overScrollRecyclerView3.setActive(true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("startPlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.k0.p():void");
    }
}
