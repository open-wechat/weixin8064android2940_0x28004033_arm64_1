package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.gift.FinderLiveChooseGiftFactory;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveGiftTagView;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveLevelProgressView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftPreviewView;
import com.tencent.mm.plugin.finder.view.FinderMaxSizeLinearLayout;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import wq4.jo1;
import wq4.yj1;

/* loaded from: classes3.dex */
public class rk extends i implements View.OnClickListener {
    public static final String C1;
    public static final int D1;
    public final od2.t4 A;
    public int A1;
    public final TextView B;
    public long B1;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public af4.k G;
    public boolean H;
    public long I;

    /* renamed from: J */
    public volatile boolean f108122J;
    public final Object K;
    public String L;
    public final com.tencent.mm.plugin.finder.view.w2 M;
    public final ArrayList N;
    public final WxRecyclerAdapter P;
    public final si Q;
    public String R;
    public String S;
    public final LinearLayout T;
    public final LinearLayout U;
    public final ImageView V;
    public final TextView W;
    public final TextView X;
    public final View Y;
    public final View Z;

    /* renamed from: l1 */
    public final oh5.g f108123l1;

    /* renamed from: p */
    public final aj0.c f108124p;

    /* renamed from: p0 */
    public final ViewGroup f108125p0;

    /* renamed from: p1 */
    public final oh5.g f108126p1;

    /* renamed from: q */
    public final ri f108127q;

    /* renamed from: q1 */
    public final oh5.g f108128q1;

    /* renamed from: r */
    public final String f108129r;

    /* renamed from: r1 */
    public final oh5.g f108130r1;

    /* renamed from: s */
    public final View f108131s;

    /* renamed from: s1 */
    public final oh5.g f108132s1;

    /* renamed from: t */
    public final ViewPager f108133t;

    /* renamed from: t1 */
    public k82.i0 f108134t1;

    /* renamed from: u */
    public final FinderLiveGiftTagView f108135u;

    /* renamed from: u1 */
    public boolean f108136u1;

    /* renamed from: v */
    public final TextView f108137v;

    /* renamed from: v1 */
    public final ArrayList f108138v1;

    /* renamed from: w */
    public final LiveBottomSheetPanel f108139w;

    /* renamed from: w1 */
    public Bundle f108140w1;

    /* renamed from: x */
    public final TextView f108141x;

    /* renamed from: x0 */
    public boolean f108142x0;

    /* renamed from: x1 */
    public z52.h f108143x1;

    /* renamed from: y */
    public final FinderLiveLevelProgressView f108144y;

    /* renamed from: y0 */
    public final oh5.g f108145y0;

    /* renamed from: y1 */
    public final oh5.g f108146y1;

    /* renamed from: z */
    public final View f108147z;

    /* renamed from: z1 */
    public final i82.h f108148z1;

    static {
        String string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.d5o);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        C1 = string;
        D1 = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(ViewGroup root, aj0.c statusMonitor, ri riVar) throws Resources.NotFoundException {
        FinderMaxSizeLinearLayout finderMaxSizeLinearLayout;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108124p = statusMonitor;
        this.f108127q = riVar;
        this.f108129r = "Finder.FinderLiveGiftPanelPlugin";
        od2.t4 t4Var = new od2.t4();
        this.A = t4Var;
        this.f108122J = true;
        this.K = root.getContext().getSystemService("vibrator");
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(root.getContext());
        this.M = w2Var;
        ArrayList arrayList = new ArrayList();
        this.N = arrayList;
        this.f108145y0 = oh5.h.a(new yi(root, this));
        this.f108123l1 = oh5.h.a(new aj(root));
        this.f108126p1 = oh5.h.a(new zi(root, this));
        this.f108128q1 = oh5.h.a(new bj(root));
        this.f108130r1 = oh5.h.a(new gj(root, this));
        this.f108132s1 = oh5.h.a(new ej(root, this));
        this.f108138v1 = new ArrayList();
        this.f108146y1 = oh5.h.a(kj.f107188d);
        View viewFindViewById = root.findViewById(R.id.f1g);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f108137v = textView;
        h12.f fVar = h12.f.f257991a;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 15.0f, 0.0f, 8, null);
        View viewFindViewById2 = root.findViewById(R.id.f1a);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.f16);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f108131s = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f3s);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewFindViewById4;
        this.f108133t = viewPager;
        View viewFindViewById5 = root.findViewById(R.id.f3d);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f108135u = (FinderLiveGiftTagView) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.f1_);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewFindViewById6;
        this.f108139w = liveBottomSheetPanel;
        View viewFindViewById7 = root.findViewById(R.id.f1d);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById7;
        this.f108141x = textView2;
        View viewFindViewById8 = root.findViewById(R.id.f32);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f108144y = (FinderLiveLevelProgressView) viewFindViewById8;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView2, 15.0f, 0.0f, 8, null);
        View viewFindViewById9 = root.findViewById(R.id.f1c);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f108147z = viewFindViewById9;
        View viewFindViewById10 = root.findViewById(R.id.f1o);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById10;
        this.B = textView3;
        Context context3 = root.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        h12.f.a(fVar, context3, textView3, 14.0f, 0.0f, 8, null);
        View viewFindViewById11 = root.findViewById(R.id.f1l);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.C = viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.f1m);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.D = viewFindViewById12;
        View viewFindViewById13 = root.findViewById(R.id.f1k);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.E = viewFindViewById13;
        View viewFindViewById14 = root.findViewById(R.id.f1n);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.F = viewFindViewById14;
        View viewFindViewById15 = root.findViewById(R.id.ihz);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById15;
        this.T = linearLayout;
        View viewFindViewById16 = root.findViewById(R.id.ij1);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.U = (LinearLayout) viewFindViewById16;
        View viewFindViewById17 = root.findViewById(R.id.q5e);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.X = (TextView) viewFindViewById17;
        View viewFindViewById18 = root.findViewById(R.id.f18);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.W = (TextView) viewFindViewById18;
        View viewFindViewById19 = root.findViewById(R.id.f17);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.V = (ImageView) viewFindViewById19;
        View viewFindViewById20 = root.findViewById(R.id.grk);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.Y = viewFindViewById20;
        View viewFindViewById21 = root.findViewById(R.id.f3t);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.Z = viewFindViewById21;
        View viewFindViewById22 = root.findViewById(R.id.f1e);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.f108125p0 = (ViewGroup) viewFindViewById22;
        liveBottomSheetPanel.setOnVisibilityListener(new oi(this));
        liveBottomSheetPanel.setOnTranslateYChangeListener(new pi(this));
        liveBottomSheetPanel.setForbidNestScroll(true);
        viewPager.setAdapter(t4Var);
        imageView.setOnClickListener(this);
        viewFindViewById3.setOnClickListener(this);
        viewFindViewById11.setOnClickListener(this);
        textView2.setOnClickListener(this);
        linearLayout.setOnClickListener(this);
        G1(this, imageView, "finder_live_room_gift_back_icon", 0, 4, null);
        G1(this, viewFindViewById3, "finder_live_room_gift_blank", 0, 4, null);
        G1(this, viewFindViewById11, "finder_live_room_wecoin_icon", 0, 4, null);
        int iC = com.tencent.mm.ui.nk.c(root.getContext());
        if (v0()) {
            liveBottomSheetPanel.getLayoutParams().width = com.tencent.mm.ui.nk.b(root.getContext()).y;
            liveBottomSheetPanel.setTranslationX(com.tencent.mm.ui.nk.b(root.getContext()).x);
        } else {
            liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(root.getContext()).y);
            liveBottomSheetPanel.setPadding(liveBottomSheetPanel.getPaddingLeft(), liveBottomSheetPanel.getPaddingTop(), liveBottomSheetPanel.getPaddingRight(), liveBottomSheetPanel.getPaddingBottom() + iC);
        }
        ux1.o.f376775r = false;
        b32.s1 s1VarV1 = v1();
        String strG0 = s1VarV1 != null ? s1VarV1.G0() : C1;
        b32.s1 s1VarV12 = v1();
        this.Q = new si("", strG0, s1VarV12 != null ? s1VarV12.getAvatarUrl() : null);
        w2Var.f(R.layout.arr);
        ViewGroup viewGroup = w2Var.f125232y;
        if (viewGroup != null && (finderMaxSizeLinearLayout = (FinderMaxSizeLinearLayout) viewGroup.findViewById(R.id.bud)) != null) {
            finderMaxSizeLinearLayout.setMaxHeight(((int) ((com.tencent.mm.ui.nk.b(root.getContext()).y - com.tencent.mm.ui.nk.c(root.getContext())) * 0.75f)) - is4.a.b(root.getContext(), 54));
        }
        w2Var.f125222o = true;
        w2Var.c(false);
        if (w2Var.f125216f != null) {
            w2Var.f125232y.setBackgroundResource(R.drawable.b8l);
            View view = w2Var.f125227t;
            Context context4 = w2Var.f125215e;
            view.setBackgroundColor(context4.getResources().getColor(R.color.v));
            w2Var.f125228u.setTextColor(context4.getResources().getColor(R.color.BW_100_Alpha_0_8));
            w2Var.f125228u.setBackgroundResource(R.drawable.qv);
        }
        View viewFindViewById23 = w2Var.f125216f.findViewById(R.id.ihw);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById23;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new FinderLiveChooseGiftFactory(this, new qi(this)), arrayList, false);
        this.P = wxRecyclerAdapter;
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        if (!md2.k4.f304092a.X1(S0())) {
            E1();
        }
        ri riVar2 = ri.f108112e;
        ViewGroup viewGroup2 = this.f3734d;
        if (riVar == riVar2) {
            textView.setText(viewGroup2.getContext().getResources().getString(R.string.eko));
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById11, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "handlerOptionMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById11.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById11, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "handlerOptionMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView.setText(viewGroup2.getContext().getResources().getString(R.string.djj));
        }
        this.f108148z1 = new zj(this, root);
    }

    public static void C1(rk rkVar, ViewGroup viewGroup, String str, int i16, boolean z16, boolean z17, z52.h hVar, boolean z18, int i17, Object obj) {
        z52.h hVarE;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpToSendGift");
        }
        ViewGroup viewGroup2 = (i17 & 1) != 0 ? null : viewGroup;
        int i18 = (i17 & 4) != 0 ? 1 : i16;
        boolean z19 = (i17 & 8) != 0 ? true : z16;
        boolean z26 = (i17 & 16) != 0 ? false : z17;
        z52.h hVar2 = (i17 & 32) != 0 ? null : hVar;
        boolean z27 = (i17 & 64) != 0 ? false : z18;
        rkVar.L = str;
        StringBuilder sb6 = new StringBuilder("jumpToSendGift curGiftId:");
        sb6.append(rkVar.L);
        sb6.append(" click!, sendGiftTargetContact = ");
        si siVar = rkVar.Q;
        sb6.append(siVar);
        sb6.append(", wecoinBalanceValid = ");
        sb6.append(rkVar.H);
        com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, sb6.toString(), null);
        rkVar.z1();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z28 = z19;
        boolean z29 = jCurrentTimeMillis - rkVar.B1 < ((long) 500);
        rkVar.B1 = jCurrentTimeMillis;
        if (z29) {
            return;
        }
        if (!rkVar.H) {
            ViewGroup viewGroup3 = rkVar.f3734d;
            tw4.u7.m(viewGroup3.getContext(), viewGroup3.getContext().getResources().getString(R.string.dk6));
            return;
        }
        String str2 = rkVar.L;
        if (str2 == null) {
            str2 = "";
        }
        if (rkVar.B1(str2, hVar2)) {
            ((zd2.v0) rkVar.P0(zd2.v0.class)).t5(com.tencent.mm.sdk.platformtools.x8.E1(rkVar.B.getText().toString()));
            if (viewGroup2 != null && (hVarE = qb2.w6.f335063a.e(rkVar.L)) != null) {
                float fR0 = hVarE.R0();
                if (((zd2.v0) rkVar.P0(zd2.v0.class)).f444163i3 >= ((int) fR0)) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_gift_send", Float.valueOf(fR0), ph5.b1.d(new oh5.l("live_gift_id", rkVar.L)), 25561);
                }
            }
            qb2.w6.f335063a.h(rkVar.L, false);
            if (rkVar.L != null) {
                Object obj2 = rkVar.K;
                if (obj2 instanceof Vibrator) {
                    ((Vibrator) obj2).vibrate(50L);
                }
            }
            rkVar.A1();
            aj0.b bVar = aj0.b.T1;
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", rkVar.L);
            String str3 = rkVar.R;
            if (!(str3 == null || str3.length() == 0)) {
                bundle.putString("PARAM_FINDER_LIVE_SING_SONG_NAME", rkVar.R);
            }
            bundle.putInt("PARAM_FINDER_LIVE_GIFT_BATCH_SUM", i18);
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_SEND_BTN", z28);
            bundle.putBoolean("PARAM_FINDER_LIVE_GIFT_IS_PKG", z26);
            bundle.putBoolean("PARAM_FINDER_LIVE_IS_FREE_GIFT", z27);
            Bundle bundle2 = rkVar.f108140w1;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (siVar != null) {
                bundle.putString("PARAM_FINDER_LIVE_SEND_GIFT_TARGET_USER_NAME", siVar.f108280a);
            }
            rkVar.f108124p.statusChange(bVar, bundle);
        }
    }

    public static void G1(rk rkVar, View view, String str, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setReportSdkPolicy");
        }
        if ((i17 & 4) != 0) {
            i16 = 8;
        }
        rkVar.getClass();
        lq1.a.h(view, str);
        lq1.a.k(view, i16, 25561);
    }

    public static void H1(rk rkVar, si siVar, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showGiftListContent");
        }
        if ((i16 & 1) != 0) {
            siVar = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        if (!((zd2.v0) rkVar.P0(zd2.v0.class)).a4()) {
            if (rkVar.f108127q != ri.f108112e) {
                com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "showGiftListContent business(LiveCommonSlice::class.java).enableGift:" + ((zd2.v0) rkVar.P0(zd2.v0.class)).a4(), null);
                return;
            }
        }
        rkVar.H = false;
        rkVar.F1();
        rkVar.L1(null);
        ah0.v.V(new gk(siVar, rkVar, str, str2));
        aj0.c.e(rkVar.f108124p, aj0.b.U1, null, 2, null);
    }

    public static final void K1(rk rkVar, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        if (rkVar.f108127q == ri.f108111d) {
            qb2.w6 w6Var = qb2.w6.f335063a;
            Map map = qb2.w6.f335073k;
            if ((!map.values().isEmpty()) || (!((h62.t) rkVar.P0(h62.t.class)).C3().isEmpty())) {
                com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "[updateGiftPage] pkgGiftList = " + map.keySet() + ", batchInfoList = " + w6Var.f().keySet(), null);
                arrayList.addAll(map.values());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                List listC3 = ((h62.t) rkVar.P0(h62.t.class)).C3();
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listC3, 10));
                Iterator it = listC3.iterator();
                while (it.hasNext()) {
                    String str = ((yj1) it.next()).f415274e;
                    if (str == null) {
                        str = "";
                    }
                    arrayList2.add(str);
                }
                linkedHashSet.addAll(ph5.n0.D0(arrayList2, new kk()));
                qb2.w6 w6Var2 = qb2.w6.f335063a;
                Collection collectionValues = qb2.w6.f335073k.values();
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(collectionValues, 10));
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(((z52.h) it5.next()).field_rewardProductId);
                }
                linkedHashSet.addAll(arrayList3);
                String string = rkVar.f3734d.getContext().getString(R.string.dj5);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                linkedHashMap.put(string, ph5.n0.Q0(linkedHashSet));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void s1(com.tencent.mm.plugin.finder.live.plugin.rk r10) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rk.s1(com.tencent.mm.plugin.finder.live.plugin.rk):void");
    }

    public static final void t1(rk rkVar, si siVar) {
        rkVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "refreshTargetContact: contact = " + siVar, null);
        si siVar2 = rkVar.Q;
        if (siVar2 != null) {
            siVar2.f108280a = siVar.f108280a;
        }
        if (siVar2 != null) {
            siVar2.f108281b = siVar.f108281b;
        }
        if (siVar2 == null) {
            return;
        }
        siVar2.f108282c = siVar.f108282c;
    }

    public final void A1() {
        ah0.v.V(new hj(this));
    }

    @Override // aj0.a
    public boolean B0() throws JSONException {
        if (u0() != 0) {
            return false;
        }
        A1();
        if (this.f108124p.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434142q, "", 0);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean B1(java.lang.String r11, z52.h r12) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rk.B1(java.lang.String, z52.h):boolean");
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        Object next;
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        si siVar = this.Q;
        if (siVar != null) {
            List listY1 = y1();
            String str = siVar.f108280a;
            if (str == null || str.length() == 0) {
                return;
            }
            if (((ArrayList) listY1).isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "onAudienceMicUserChanged no mic users, restore to anchor target", null);
                ah0.v.V(new ek(this));
                return;
            }
            synchronized (listY1) {
                Iterator it = ((ArrayList) listY1).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422721c, siVar.f108280a)) {
                            break;
                        }
                    }
                }
            }
            if (next == null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "onAudienceMicUserChanged mic users change, restore to anchor target", null);
                ah0.v.V(new ek(this));
            }
        }
    }

    public final void D1(String curGiftId) {
        kotlin.jvm.internal.o.g(curGiftId, "curGiftId");
        com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "notifyPreviewLoading giftId:".concat(curGiftId), null);
        od2.t4 t4Var = this.A;
        t4Var.getClass();
        Iterator it = t4Var.f318580e.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) it.next()).getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.adapter.FinderLiveGiftGridAdapter");
            od2.s4 s4Var = (od2.s4) adapter;
            ArrayList arrayList = s4Var.f318538g;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                z52.h hVar = (z52.h) obj;
                androidx.recyclerview.widget.h3 h3VarO0 = s4Var.f318536e.o0(i16);
                od2.g4 g4Var = h3VarO0 instanceof od2.g4 ? (od2.g4) h3VarO0 : null;
                if (g4Var != null) {
                    boolean zB = kotlin.jvm.internal.o.b(hVar.field_rewardProductId, curGiftId);
                    FinderLiveGiftPreviewView finderLiveGiftPreviewView = g4Var.f318201p;
                    if (zB) {
                        com.tencent.mm.sdk.platformtools.m2.j("GiftItemPreview", curGiftId.concat(" show preview loading"), null);
                        MMProcessBar mMProcessBar = finderLiveGiftPreviewView.f109582n;
                        if (mMProcessBar == null) {
                            mMProcessBar = (MMProcessBar) finderLiveGiftPreviewView.findViewById(R.id.f10);
                        }
                        finderLiveGiftPreviewView.f109582n = mMProcessBar;
                        if (mMProcessBar != null) {
                            mMProcessBar.setVisibility(0);
                        }
                        finderLiveGiftPreviewView.f109577f.setAlpha(0.0f);
                    } else {
                        String field_rewardProductId = hVar.field_rewardProductId;
                        kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
                        com.tencent.mm.sdk.platformtools.m2.j("GiftItemPreview", field_rewardProductId.concat(" hide preview loading"), null);
                        MMProcessBar mMProcessBar2 = finderLiveGiftPreviewView.f109582n;
                        if (mMProcessBar2 != null) {
                            mMProcessBar2.setVisibility(8);
                        }
                        finderLiveGiftPreviewView.f109577f.setAlpha(1.0f);
                    }
                }
            }
        }
    }

    public final void E1() {
        if (this.f108142x0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "observeData have observe", null);
            return;
        }
        this.f108142x0 = true;
        LiveMutableData liveMutableData = ((zd2.k2) P0(zd2.k2.class)).f443866f;
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new lj(this));
        ((zd2.k2) P0(zd2.k2.class)).f443870m.observe(this, new mj(this));
        ((zd2.k2) P0(zd2.k2.class)).f443871n.observe(this, new pj(this));
        ((zd2.k2) P0(zd2.k2.class)).f443873p.observe(this, new tj(this));
    }

    public final void F1() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "refreshWecoinLayout, wecoinBalanceValid:" + this.H, null);
        boolean z16 = this.H;
        TextView textView = this.B;
        if (z16) {
            View view = this.F;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.D;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(0);
            View view3 = this.E;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.F;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.D;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(8);
        View view6 = this.E;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "refreshWecoinLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final void I1() throws Resources.NotFoundException {
        String str = this.f108129r;
        com.tencent.mm.sdk.platformtools.m2.j(str, "showGiftPage", null);
        oh5.l lVarW1 = w1();
        boolean z16 = ((h62.t) P0(h62.t.class)).f259303h;
        Object obj = lVarW1.f319907d;
        if (!((List) obj).isEmpty() && z16) {
            qb2.dd ddVarV0 = V0();
            if (ddVarV0 != null) {
                qb2.dd.f(ddVarV0, ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) P0(zd2.x0.class)).f444313m, ((zd2.x0) P0(zd2.x0.class)).f444321u, 1, null, 16, null);
            }
            J1((List) obj, (LinkedHashMap) lVarW1.f319908e);
            return;
        }
        StringBuilder sb6 = new StringBuilder("getGiftListFromCgi loading:");
        sb6.append(this.f108147z.getVisibility() == 0);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        View view = this.f108147z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "getGiftListFromCgi", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "getGiftListFromCgi", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f108133t.setVisibility(8);
        this.f108141x.setVisibility(8);
        qb2.dd ddVarV02 = V0();
        if (ddVarV02 != null) {
            ((qb2.e4) ddVarV02).z(((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) P0(zd2.x0.class)).f444313m, ((zd2.x0) P0(zd2.x0.class)).f444321u, 1, new wi(this));
        }
    }

    @Override // aj0.a
    public void J0() {
        if (u0() == 0) {
            L1(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:320:0x0376  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J1(java.util.List r32, java.util.LinkedHashMap r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rk.J1(java.util.List, java.util.LinkedHashMap):void");
    }

    public final void L1(Long l16) {
        if (l16 != null) {
            ah0.v.V(new fk(this, l16.longValue()));
            return;
        }
        this.I = System.currentTimeMillis();
        qb2.dd ddVarV0 = V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).P(this.I, new qk(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            E1();
            return;
        }
        if (iOrdinal == 27) {
            af4.k kVar = this.G;
            if (kVar != null) {
                ((ef4.s) kVar).d();
                return;
            }
            return;
        }
        if (iOrdinal != 78) {
            if (iOrdinal == 123 && !((zd2.v0) P0(zd2.v0.class)).a4()) {
                if (u0() == 0) {
                    A1();
                }
                af4.k kVar2 = this.G;
                if (kVar2 != null) {
                    ((ef4.s) kVar2).d();
                    return;
                }
                return;
            }
            return;
        }
        boolean z16 = false;
        if (bundle != null && bundle.containsKey("PARAM_FINDER_LIVE_GIFT_UPDATE_WECOIN")) {
            z16 = true;
        }
        Long lValueOf = (!z16 || bundle == null) ? null : Long.valueOf(bundle.getLong("PARAM_FINDER_LIVE_GIFT_UPDATE_WECOIN"));
        if (lValueOf != null) {
            L1(lValueOf);
        } else {
            L1(null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f108142x0 = false;
        this.A.b();
        this.I = 0L;
        LiveBottomSheetPanel liveBottomSheetPanel = this.f108139w;
        if (liveBottomSheetPanel == null) {
            return;
        }
        liveBottomSheetPanel.setOnTranslateYChangeListener(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        String str = string != null ? string : "";
        com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "onPortraitAction action: ".concat(str), null);
        if (kotlin.jvm.internal.o.b(str, "PORTRAIT_ACTION_CHANGE_GIFT_JUMP_CLICK")) {
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                ((k82.j) ((oh5.n) this.f108145y0).getValue()).e(str2);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(str, "PORTRAIT_ACTION_PARAMS_SHOW_CUSTOM_TEXT_PANEL")) {
            byte[] bArr = obj instanceof byte[] ? (byte[]) obj : null;
            if (bArr != null) {
                z52.f fVar = z52.h.J1;
                jo1 jo1Var = new jo1();
                jo1Var.parseFrom(bArr);
                ah0.v.T(1000L, new ak(fVar.b(jo1Var)));
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(str, "PORTRAIT_ACTION_PARAMS_SHOW_CUSTOM_GIFT")) {
            byte[] bArr2 = obj instanceof byte[] ? (byte[]) obj : null;
            if (bArr2 != null) {
                z52.f fVar2 = z52.h.J1;
                jo1 jo1Var2 = new jo1();
                jo1Var2.parseFrom(bArr2);
                ah0.v.T(1000L, new bk(this, fVar2.b(jo1Var2)));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        af4.k kVarH = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.f1a) || (numValueOf != null && numValueOf.intValue() == R.id.f16)) {
            A1();
            if (this.f108124p.getLiveRole() == 0) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434142q, "", 0);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f1l) {
            if (this.f3734d.getContext() instanceof FragmentActivity) {
                if (this.f108124p.getLiveRole() == 0) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434136h, "", 0);
                }
                A1();
                qb2.dd ddVarV0 = V0();
                if (ddVarV0 != null) {
                    Context context = this.f3734d.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    kVarH = qb2.dd.h(ddVarV0, (FragmentActivity) context, 1, 0, new uj(this), 4, null);
                }
                this.G = kVarH;
                if (kVarH != null) {
                    ((ef4.s) kVarH).f221090m = new vj(this);
                }
                if (kVarH != null) {
                    ((ef4.s) kVarH).f221091n = new wj(this);
                }
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f1d) {
            I1();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ihz) {
            A1();
            this.N.clear();
            if (!md2.k4.f304092a.A1()) {
                ArrayList arrayList2 = this.N;
                b32.s1 s1VarV1 = v1();
                String strG0 = s1VarV1 != null ? s1VarV1.G0() : C1;
                b32.s1 s1VarV12 = v1();
                String avatarUrl = s1VarV12 != null ? s1VarV12.getAvatarUrl() : null;
                si siVar = this.Q;
                arrayList2.add(new i82.i("", strG0, avatarUrl, true, (siVar == null || (str = siVar.f108280a) == null || !str.equals("")) ? false : true));
            }
            List listY1 = y1();
            synchronized (listY1) {
                Iterator it = ((ArrayList) listY1).iterator();
                while (it.hasNext()) {
                    xd2.p pVar = (xd2.p) it.next();
                    ArrayList arrayList3 = this.N;
                    String str2 = pVar.f422721c;
                    String str3 = pVar.f422722d;
                    String str4 = pVar.f422720b;
                    si siVar2 = this.Q;
                    arrayList3.add(new i82.i(str2, str3, str4, false, kotlin.jvm.internal.o.b(str2, siVar2 != null ? siVar2.f108280a : null)));
                }
            }
            WxRecyclerAdapter wxRecyclerAdapter = this.P;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            this.M.i();
            this.M.f125225r = new xj(this);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftPanelPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void u1(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "[dimissPkgRedDot], " + str, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_NEED_SHOW_PKG_REDDOT_BOOLEAN_SYNC, Boolean.FALSE);
        ((zd2.k2) P0(zd2.k2.class)).f443872o.postValue(Boolean.TRUE);
    }

    public final b32.s1 v1() {
        return b32.h.f11556a.b(((zd2.v0) P0(zd2.v0.class)).f444185n);
    }

    public final oh5.l w1() {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        oh5.f0 f0Var;
        Object next;
        qb2.w6 w6Var = qb2.w6.f335063a;
        Collection collectionValues = qb2.w6.f335066d.values();
        synchronized (collectionValues) {
            arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                z52.h hVar = (z52.h) next2;
                hVar.c1();
                if (((this.A1 == 1 && hVar.Z0()) || ah0.v.y(hVar.field_flag, 2)) ? false : true) {
                    arrayList.add(next2);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "getCacheGiftList cacheGiftListSize:" + arrayList.size() + " \nlist = " + arrayList, null);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        qb2.w6 w6Var2 = qb2.w6.f335063a;
        Iterator it5 = qb2.w6.f335065c.values().iterator();
        while (it5.hasNext()) {
            arrayList3.addAll((List) it5.next());
        }
        if (!arrayList3.isEmpty()) {
            ah0.v.a0(arrayList2, new ui(arrayList3, this));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "getCacheGiftList display cacheGiftListSize:" + arrayList.size() + " \nlist = " + arrayList, null);
        qb2.w6 w6Var3 = qb2.w6.f335063a;
        Map map = qb2.w6.f335065c;
        kotlin.jvm.internal.o.d(map);
        if (!(!map.isEmpty())) {
            map = null;
        }
        if (map != null) {
            linkedHashMap = new LinkedHashMap(qb2.w6.f335065c);
            Iterator it6 = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it6.next();
                Object value = entry.getValue();
                LinkedList linkedList = value instanceof LinkedList ? (LinkedList) value : null;
                Iterator it7 = linkedList != null ? linkedList.iterator() : null;
                if (it7 != null) {
                    while (it7.hasNext()) {
                        Object next3 = it7.next();
                        kotlin.jvm.internal.o.f(next3, "next(...)");
                        String str = (String) next3;
                        Iterator it8 = arrayList2.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it8.next();
                            if (kotlin.jvm.internal.o.b(((z52.h) next).field_rewardProductId, str)) {
                                break;
                            }
                        }
                        if (next == null) {
                            it7.remove();
                        }
                    }
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f108129r, "[getCacheGiftList] iterator is null , clear tabInfo", null);
                    linkedHashMap.clear();
                    break;
                }
                if (((List) entry.getValue()).isEmpty()) {
                    it6.remove();
                }
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        return new oh5.l(arrayList2, linkedHashMap);
    }

    public final k82.e1 x1() {
        return (k82.e1) ((oh5.n) this.f108132s1).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x004c A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:39:0x0010, B:40:0x0019, B:42:0x001f, B:44:0x0031, B:46:0x003a, B:52:0x004c, B:56:0x0059), top: B:63:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List y1() {
        /*
            r9 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r9.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            java.util.List r0 = r0.f443714w
            java.lang.String r1 = "<get-audienceLinkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5f
            r1.<init>()     // Catch: java.lang.Throwable -> L5f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L5f
        L19:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L5f
            r4 = r3
            xd2.p r4 = (xd2.p) r4     // Catch: java.lang.Throwable -> L5f
            int r5 = r4.f422731m     // Catch: java.lang.Throwable -> L5f
            r6 = 16
            boolean r5 = ah0.v.y(r5, r6)     // Catch: java.lang.Throwable -> L5f
            r6 = 0
            if (r5 != 0) goto L57
            java.lang.String r5 = r4.f422721c     // Catch: java.lang.Throwable -> L5f
            boolean r7 = j42.k.g(r5)     // Catch: java.lang.Throwable -> L5f
            r8 = 1
            if (r7 != 0) goto L49
            md2.j4 r7 = md2.j4.f304079a     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = nt0.w1.s()     // Catch: java.lang.Throwable -> L5f
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.D0(r5, r7)     // Catch: java.lang.Throwable -> L5f
            if (r5 == 0) goto L47
            goto L49
        L47:
            r5 = r6
            goto L4a
        L49:
            r5 = r8
        L4a:
            if (r5 != 0) goto L57
            java.lang.Boolean r4 = r4.f422738t     // Catch: java.lang.Throwable -> L5f
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L5f
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)     // Catch: java.lang.Throwable -> L5f
            if (r4 != 0) goto L57
            r6 = r8
        L57:
            if (r6 == 0) goto L19
            r1.add(r3)     // Catch: java.lang.Throwable -> L5f
            goto L19
        L5d:
            monitor-exit(r0)
            return r1
        L5f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rk.y1():java.util.List");
    }

    public final void z1() {
        ((k82.j) ((oh5.n) this.f108145y0).getValue()).c();
        ((k82.r) ((oh5.n) this.f108123l1).getValue()).c();
        ((k82.q) ((oh5.n) this.f108126p1).getValue()).a();
        ((k82.k0) ((oh5.n) this.f108128q1).getValue()).c();
        ((k82.e1) ((oh5.n) this.f108130r1).getValue()).f();
        x1().f();
        this.A.b();
        k82.i0 i0Var = this.f108134t1;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public /* synthetic */ rk(ViewGroup viewGroup, aj0.c cVar, ri riVar, int i16, kotlin.jvm.internal.i iVar) {
        this(viewGroup, cVar, (i16 & 4) != 0 ? ri.f108111d : riVar);
    }
}
