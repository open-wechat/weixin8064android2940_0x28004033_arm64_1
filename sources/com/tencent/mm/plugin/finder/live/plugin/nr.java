package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.finder.live.view.FinderLiveInputLayout;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayoutImpl;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a22;
import wq4.a72;
import wq4.ac1;
import wq4.ad1;
import wq4.al2;
import wq4.kg1;
import wq4.rv3;
import wq4.sd1;
import wq4.sh2;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class nr extends i {
    public static final long A1;
    public static final long B1;
    public static final int C1;
    public static final float D1;
    public final ImageView A;
    public final TextView B;
    public final WeImageView C;
    public final ImageView D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public final View I;

    /* renamed from: J */
    public final com.tencent.mm.pluginsdk.ui.chat.r7 f107610J;
    public final RecyclerView K;
    public od2.f4 L;
    public ad2.c M;
    public int N;
    public ad2.d P;
    public vf Q;
    public final SmileyPanel R;
    public final FinderLiveVoiceInputPanel S;
    public final Context T;
    public ks U;
    public boolean V;
    public int W;
    public String X;
    public th1 Y;
    public long Z;

    /* renamed from: l1 */
    public long f107611l1;

    /* renamed from: p */
    public final aj0.c f107612p;

    /* renamed from: p0 */
    public boolean f107613p0;

    /* renamed from: p1 */
    public a72 f107614p1;

    /* renamed from: q */
    public final int f107615q;

    /* renamed from: q1 */
    public boolean f107616q1;

    /* renamed from: r */
    public final int f107617r;

    /* renamed from: r1 */
    public ArrayList f107618r1;

    /* renamed from: s */
    public final int f107619s;

    /* renamed from: s1 */
    public String f107620s1;

    /* renamed from: t */
    public int f107621t;

    /* renamed from: t1 */
    public boolean f107622t1;

    /* renamed from: u */
    public final FinderLiveInputLayout f107623u;

    /* renamed from: u1 */
    public final List f107624u1;

    /* renamed from: v */
    public final LinearLayout f107625v;

    /* renamed from: v1 */
    public int f107626v1;

    /* renamed from: w */
    public final LinearLayout f107627w;

    /* renamed from: w1 */
    public boolean f107628w1;

    /* renamed from: x */
    public final View f107629x;

    /* renamed from: x0 */
    public long f107630x0;

    /* renamed from: x1 */
    public String f107631x1;

    /* renamed from: y */
    public final MMEditText f107632y;

    /* renamed from: y0 */
    public int f107633y0;

    /* renamed from: y1 */
    public boolean f107634y1;

    /* renamed from: z */
    public final TextView f107635z;

    /* renamed from: z1 */
    public boolean f107636z1;

    static {
        x52.nl nlVar = x52.nl.f420402a;
        long jLongValue = ((Number) ((o32.g) ((oh5.n) x52.nl.L2).getValue()).p()).longValue();
        A1 = jLongValue;
        B1 = jLongValue;
        C1 = com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX;
        D1 = js4.e.f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107612p = statusMonitor;
        this.f107615q = 1;
        this.f107617r = 2;
        this.f107619s = 3;
        this.f107621t = 120;
        FinderLiveInputLayout finderLiveInputLayout = (FinderLiveInputLayout) root.findViewById(R.id.ruk);
        this.f107623u = finderLiveInputLayout;
        this.f107625v = (LinearLayout) root.findViewById(R.id.i9x);
        this.f107627w = (LinearLayout) root.findViewById(R.id.tem);
        View viewFindViewById = root.findViewById(R.id.ia5);
        viewFindViewById.setOnClickListener(mq.f107470d);
        this.f107629x = viewFindViewById;
        MMEditText mMEditText = (MMEditText) root.findViewById(R.id.ia7);
        this.f107632y = mMEditText;
        TextView textView = (TextView) root.findViewById(R.id.iel);
        this.f107635z = textView;
        ImageView imageView = (ImageView) root.findViewById(R.id.i_z);
        this.A = imageView;
        this.B = (TextView) root.findViewById(R.id.ia4);
        WeImageView weImageView = (WeImageView) root.findViewById(R.id.tel);
        this.C = weImageView;
        this.D = (ImageView) root.findViewById(R.id.rul);
        this.E = root.findViewById(R.id.rum);
        this.F = root.findViewById(R.id.rn7);
        this.G = root.findViewById(R.id.rn5);
        this.H = root.findViewById(R.id.rn6);
        this.I = root.findViewById(R.id.ia8);
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.iaa);
        this.K = recyclerView;
        new ArrayList();
        new ArrayList();
        this.R = vj.y9.c(root.getContext(), true);
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.S = new FinderLiveVoiceInputPanel(context, null);
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        this.T = context2;
        this.W = 0;
        this.X = "";
        this.f107624u1 = new ArrayList();
        this.W = 0;
        imageView.setOnClickListener(new uo(this));
        com.tencent.mm.feature.emoji.api.x6 x6Var = (com.tencent.mm.feature.emoji.api.x6) bv4.n0.c(com.tencent.mm.feature.emoji.api.x6.class);
        Configuration configuration = new Configuration(context2.getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
        Context contextCreateConfigurationContext = context2.createConfigurationContext(configuration);
        kotlin.jvm.internal.o.f(contextCreateConfigurationContext, "createConfigurationContext(...)");
        ((com.tencent.mm.feature.emoji.qa) x6Var).getClass();
        com.tencent.mm.pluginsdk.ui.chat.c9 c9Var = new com.tencent.mm.pluginsdk.ui.chat.c9(contextCreateConfigurationContext, null, null, null);
        this.f107610J = c9Var;
        up upVar = new up(new kr(this));
        jr jrVar = jr.f107105a;
        c9Var.f179934f = imageView;
        c9Var.f179935g = upVar;
        c9Var.f179936h = jrVar;
        c9Var.f179952x = com.tencent.mm.pluginsdk.ui.chat.o7.kLive;
        c9Var.f179947s = new ir(this);
        od2.f4 f4Var = new od2.f4(context2);
        this.L = f4Var;
        recyclerView.setAdapter(f4Var);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f3734d.getContext());
        linearLayoutManager.setItemPrefetchEnabled(true);
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(new androidx.recyclerview.widget.z());
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(recyclerView, "finder_live_room_fast_comment");
        fq fqVar = new fq(this);
        od2.f4 f4Var2 = this.L;
        if (f4Var2 != null) {
            f4Var2.f318122f = fqVar;
        }
        gq gqVar = new gq(this);
        if (f4Var2 != null) {
            f4Var2.f318123g = gqVar;
        }
        if (!nt0.b2.X()) {
            od2.f4 f4Var3 = this.L;
            if (f4Var3 != null) {
                ArrayList arrayList = f4Var3.f318121e;
                String string = f4Var3.f318120d.getResources().getString(R.string.deu);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                arrayList.add(new od2.b4(string, 0, 0L, 0));
                f4Var3.notifyDataSetChanged();
            }
            zp zpVar = new zp(this);
            cq cqVar = new cq(this);
            dq dqVar = new dq(this);
            to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
            if (!c0Var.A3()) {
                zpVar.invoke();
            } else if (nt0.kc.a() - c0Var.D3() < 300000) {
                dqVar.invoke();
            } else {
                cqVar.invoke();
            }
        }
        D1();
        int i16 = (int) (C1 * D1);
        int i17 = com.tencent.mm.ui.nk.b(this.f3734d.getContext()).y / 2;
        this.f107633y0 = i16 > i17 ? i17 : i16;
        T1(this.f107621t);
        mMEditText.setOnKeyListener(new vo(this));
        mMEditText.addTextChangedListener(new xo(this));
        mMEditText.setOnTouchListener(new yo(this));
        if (v0()) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(com.tencent.mm.ui.nk.c(root.getContext()));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(textView, "finder_live_room_reply_btn");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(textView, 8, 25561);
        textView.setOnClickListener(new zo(this));
        finderLiveInputLayout.setOnSingleTouListener(new ap(this));
        weImageView.setOnClickListener(new cp(this));
        md2.k4.m3(md2.k4.f304092a, root, "Finder.LiveInputPlugin", true, false, 8, null);
        K1();
        this.f107631x1 = "";
    }

    public static final void A1(nr nrVar, float f16, float f17) {
        nrVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "getPoiCityInfo: longitude:" + f16 + ", latitude:" + f17, null);
        rv3 rv3Var = new rv3();
        rv3Var.f409327d = f16;
        rv3Var.f409328e = f17;
        rv3Var.f409332i = 0;
        rv3Var.f409329f = 1;
        ((vb3.f) ((yo4.f) bv4.n0.c(yo4.f.class))).aa(6, rv3Var, false, new dr(nrVar, f16, f17));
    }

    public static void G1(nr nrVar, int i16, int i17, String content, String str, di5.a aVar, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            aVar = null;
        }
        nrVar.getClass();
        kotlin.jvm.internal.o.g(content, "content");
        ah0.v.V(new wp(i16, i17, nrVar, content, str, aVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String J1(com.tencent.mm.plugin.finder.live.plugin.nr r3, java.lang.Boolean r4, int r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nr.J1(com.tencent.mm.plugin.finder.live.plugin.nr, java.lang.Boolean, int, java.lang.Object):java.lang.String");
    }

    public static final oh5.l s1(nr nrVar) {
        y62.me meVar = (y62.me) nrVar.T0(y62.me.class);
        boolean z16 = meVar != null && meVar.f431258r;
        Context context = nrVar.T;
        if (!z16) {
            return new oh5.l(Boolean.FALSE, context.getString(R.string.nil));
        }
        y62.me meVar2 = (y62.me) nrVar.T0(y62.me.class);
        if (!(meVar2 != null && meVar2.f431257q)) {
            return new oh5.l(Boolean.FALSE, context.getString(R.string.nim));
        }
        if (!nrVar.M1()) {
            return new oh5.l(Boolean.FALSE, context.getString(R.string.nio));
        }
        if (((zd2.b2) nrVar.P0(zd2.b2.class)).f443599u || (nrVar.v0() && ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) nrVar.S0().a(zd2.b2.class)).f443591m).getValue()).booleanValue())) {
            return new oh5.l(Boolean.FALSE, context.getString(R.string.nin));
        }
        y62.h3 h3Var = (y62.h3) nrVar.T0(y62.h3.class);
        return h3Var != null && h3Var.S3() ? new oh5.l(Boolean.FALSE, context.getString(R.string.nip)) : new oh5.l(Boolean.TRUE, "");
    }

    public static final void t1(nr nrVar, a72 a72Var) throws JSONException {
        String string;
        String strM;
        xd2.q qVar;
        xd2.q qVar2;
        String str;
        String str2;
        String strR = null;
        if (!nrVar.f107616q1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "doSendLocationMsg: mounted = false", null);
            return;
        }
        if (a72Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "doSendLocationMsg: finderLocation is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "doSendLocationMsg: longitude:" + a72Var.getFloat(0) + ", latitude:" + a72Var.getFloat(1) + ", city:" + a72Var.getString(2), null);
        if (nrVar.N1()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "shop box can not send loc", null);
            return;
        }
        od2.f4 f4Var = nrVar.L;
        if (f4Var != null) {
            f4Var.x(a72Var);
        }
        od2.f4 f4Var2 = nrVar.L;
        if (f4Var2 != null && (str = f4Var2.f318126m) != null && (str2 = f4Var2.f318124h) != null) {
            strR = wk5.i0.r(str2, "<%@>", str, false);
        }
        boolean zM1 = nrVar.M1();
        aj0.c cVar = nrVar.f107612p;
        if (!zM1) {
            if (nrVar.L1()) {
                zd2.e0 e0Var = (zd2.e0) nrVar.P0(zd2.e0.class);
                kg1 kg1Var = (kg1) e0Var.f443734m.getValue();
                if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
                    string = "";
                }
                kg1 kg1Var2 = new kg1();
                int i16 = xb5.v.f422314a;
                kg1Var2.set(0, 1);
                kg1Var2.set(1, string);
                kotlin.jvm.internal.o.g(nrVar.S0(), "liveData");
                xa1 xa1Var = new xa1();
                ad1 ad1Var = new ad1();
                ad1Var.set(0, a72Var);
                ad1Var.set(1, strR);
                xa1Var.set(4, com.tencent.mm.protobuf.g.b(ad1Var.toByteArray()));
                xa1Var.set(1, 20035);
                xa1Var.set(2, md2.j4.f304079a.m());
                kg1Var2.getString(1);
                th1 th1Var = new th1();
                FinderContact finderContact = new FinderContact();
                finderContact.setUsername(nt0.w1.s());
                tb2.e eVar = tb2.e.f363001m;
                if (eVar == null || (strM = ((zd2.v0) eVar.a(zd2.v0.class)).q4()) == null) {
                    strM = nt0.w1.m();
                }
                finderContact.setNickname(strM);
                finderContact.setHeadUrl("");
                th1Var.set(0, finderContact);
                xa1Var.set(13, th1Var);
                xa1Var.set(8, kg1Var2);
                e0Var.G3(string, xa1Var);
                aj0.b bVar = aj0.b.P;
                Bundle bundle = new Bundle();
                bundle.putInt("PARAM_FINDER_LIVE_BOX_MSG_TYPE", 20035);
                bundle.putString("PARAM_FINDER_LIVE_BOX_MSG_CONTENT", strR);
                bundle.putInt("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_TYPE", 3);
                bundle.putBoolean("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_UPDATE", false);
                cVar.statusChange(bVar, bundle);
                return;
            }
            return;
        }
        i62.l0 l0Var = i62.m0.f267338w;
        tb2.e liveData = nrVar.S0();
        int iJ3 = ((zd2.b2) nrVar.P0(zd2.b2.class)).J3();
        kotlin.jvm.internal.o.g(liveData, "liveData");
        xa1 xa1Var2 = new xa1();
        ad1 ad1Var2 = new ad1();
        ad1Var2.set(0, a72Var);
        ad1Var2.set(1, strR);
        xa1Var2.set(4, com.tencent.mm.protobuf.g.b(ad1Var2.toByteArray()));
        xa1Var2.set(10, Integer.valueOf(iJ3));
        xa1Var2.set(9, Integer.valueOf(iJ3 > 0 ? 1 : 0));
        xa1Var2.set(1, 20035);
        xa1Var2.set(2, md2.j4.f304079a.m());
        th1 th1Var2 = new th1();
        md2.k4 k4Var = md2.k4.f304092a;
        th1Var2.set(0, k4Var.o0(liveData));
        th1Var2.set(11, ((zd2.v0) liveData.a(zd2.v0.class)).f444155h);
        th1Var2.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var2.set(13, th1Var2);
        al2 al2Var = new al2();
        xd2.n nVar = qb2.nc.D;
        al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
        xd2.n nVar2 = qb2.nc.D;
        al2Var.set(5, Integer.valueOf((nVar2 == null || (qVar = nVar2.f422707c) == null) ? 0 : qVar.f422755k));
        new i62.m0(xa1Var2, nrVar.S0(), al2Var, new yp(nrVar)).j();
        nrVar.f107634y1 = false;
        if (!k4Var.K1(nrVar.S0())) {
            k4Var.a(xa1Var2.getString(2), nrVar.S0());
            qb2.w8 w8Var = new qb2.w8(xa1Var2);
            ((zd2.t4) nrVar.P0(zd2.t4.class)).f444085f.add(w8Var);
            ((zd2.b2) nrVar.P0(zd2.b2.class)).C3(w8Var);
        }
        xi0.h.f423953a.a();
        aj0.b bVar2 = aj0.b.N;
        Bundle bundle2 = new Bundle();
        bundle2.putInt("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_TYPE", 3);
        bundle2.putBoolean("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_UPDATE", false);
        cVar.statusChange(bVar2, bundle2);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        String string2 = a72Var.getString(5);
        String string3 = a72Var.getString(3);
        String string4 = a72Var.getString(2);
        p0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        if (string2 == null) {
            string2 = "";
        }
        jSONObject.put("poi_id", string2);
        if (string3 == null) {
            string3 = "";
        }
        jSONObject.put("poi_name", string3);
        jSONObject.put("city_name", string4 != null ? string4 : "");
        yc2.p0.Ma(p0Var, yc2.q3.U2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public static final void u1(nr nrVar, float f16, float f17) {
        nrVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "getPoiCityInfo: longitude:" + f16 + ", latitude:" + f17, null);
        rv3 rv3Var = new rv3();
        rv3Var.f409327d = f16;
        rv3Var.f409328e = f17;
        rv3Var.f409332i = 0;
        rv3Var.f409329f = 1;
        ((vb3.f) ((yo4.f) bv4.n0.c(yo4.f.class))).aa(6, rv3Var, false, new eq(nrVar, f16, f17));
    }

    public static final void v1(nr nrVar) {
        nrVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "getPoiInfoError", null);
        Context context = nrVar.T;
        tw4.u7.g(context, context.getString(R.string.dle));
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        p0Var.getClass();
        yc2.p0.Ma(p0Var, yc2.q3.V2, null, 0L, null, null, null, null, null, 252, null);
    }

    public static final void w1(nr nrVar) {
        nrVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "handlePoiNoPermission", null);
        b32.i1 i1Var = (b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class);
        Context context = nrVar.T;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        b32.i1.f0(i1Var, (MMActivity) context, false, 2, null);
        nrVar.f107634y1 = true;
    }

    public static final void x1(nr nrVar, boolean z16, long j16, String str) {
        nrVar.getClass();
        if (z16) {
            ah0.v.V(new qq(j16, str, nrVar));
            nrVar.f107613p0 = false;
        }
    }

    public static final void y1(nr nrVar, String str, String str2) {
        MMEditText mMEditText = nrVar.f107632y;
        String string = mMEditText.getText().toString();
        int selectionEnd = mMEditText.getSelectionEnd();
        int length = string.length();
        if (selectionEnd > length) {
            selectionEnd = length;
        }
        int i16 = selectionEnd - 1;
        if (i16 < 0) {
            i16 = 0;
        }
        String str3 = kotlin.jvm.internal.o.b(string.subSequence(i16, selectionEnd).toString(), "@") ? "" : "@";
        if (selectionEnd > string.length()) {
            selectionEnd = string.length();
        }
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = string.substring(0, selectionEnd);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append(str3);
        sb6.append(str2);
        sb6.append('\u2005');
        String strSubstring2 = string.substring(selectionEnd, string.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        String string2 = sb6.toString();
        int length2 = str3.length() + str2.length() + selectionEnd + 1;
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(nrVar.T, string2));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "[inputEt.setText-v3] " + ((Object) mMEditText.getText()), null);
        mMEditText.setSelection(length2);
        if (nrVar.f107618r1 == null) {
            nrVar.f107618r1 = new ArrayList();
        }
        ArrayList arrayList = nrVar.f107618r1;
        if (arrayList != null) {
            th1 th1Var = new th1();
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(str);
            finderContact.setNickname(str2);
            th1Var.set(0, finderContact);
            arrayList.add(new dp(th1Var, selectionEnd, length2));
        }
        nrVar.Y = null;
        nrVar.Z = 0L;
    }

    public static final void z1(nr nrVar, IEmojiInfo emojiInfo, ep epVar) throws JSONException, Resources.NotFoundException {
        String string;
        String strM;
        aj0.c cVar;
        xa1 xa1VarB;
        qb2.kd b7Var;
        xd2.q qVar;
        xd2.q qVar2;
        boolean zM1 = nrVar.M1();
        aj0.c cVar2 = nrVar.f107612p;
        int i16 = 0;
        if (zM1) {
            if (nrVar.Y != null) {
                i62.l0 l0Var = i62.m0.f267338w;
                tb2.e liveData = nrVar.S0();
                th1 th1Var = nrVar.Y;
                kotlin.jvm.internal.o.d(th1Var);
                cVar = cVar2;
                long j16 = nrVar.Z;
                vh0.e eVarA = sh0.w.f356154a.a();
                String str = eVarA != null ? eVarA.B : null;
                kotlin.jvm.internal.o.g(liveData, "liveData");
                kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
                xa1VarB = new xa1();
                xa1VarB.set(0, th1Var);
                th1 th1Var2 = new th1();
                md2.k4 k4Var = md2.k4.f304092a;
                th1Var2.set(0, k4Var.o0(liveData));
                th1Var2.set(11, ((zd2.v0) liveData.a(zd2.v0.class)).f444155h);
                th1Var2.set(7, Integer.valueOf(k4Var.h0()));
                xa1VarB.set(13, th1Var2);
                sd1 sd1Var = new sd1();
                sh2 sh2Var = new sh2();
                sh2Var.set(0, str);
                sd1Var.set(1, sh2Var);
                sd1Var.set(6, emojiInfo.getMd5());
                sd1Var.set(7, ((com.tencent.mm.feature.emoji.l2) ((com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class))).da(emojiInfo));
                sd1Var.set(5, 1);
                xa1VarB.set(4, com.tencent.mm.protobuf.g.b(sd1Var.toByteArray()));
                xa1VarB.set(1, 20002);
                xa1VarB.set(2, md2.j4.f304079a.m());
                xa1VarB.set(3, Long.valueOf(j16));
            } else {
                cVar = cVar2;
                xa1VarB = i62.m0.f267338w.b(nrVar.S0(), emojiInfo, false);
            }
            al2 al2Var = new al2();
            xd2.n nVar = qb2.nc.D;
            al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
            xd2.n nVar2 = qb2.nc.D;
            if (nVar2 != null && (qVar = nVar2.f422707c) != null) {
                i16 = qVar.f422755k;
            }
            al2Var.set(5, Integer.valueOf(i16));
            new i62.m0(xa1VarB, nrVar.S0(), al2Var, new yq(nrVar)).j();
            nrVar.f107632y.setText((CharSequence) null);
            md2.k4 k4Var2 = md2.k4.f304092a;
            if (!k4Var2.K1(nrVar.S0())) {
                k4Var2.a(xa1VarB.getString(2), nrVar.S0());
                if (xa1VarB.getInteger(1) == 20124) {
                    xa1 xa1VarB2 = i62.m0.f267338w.b(nrVar.S0(), emojiInfo, true);
                    xa1VarB2.set(2, xa1VarB.getString(2));
                    b7Var = new qb2.y4(xa1VarB2);
                } else {
                    b7Var = new qb2.b7(xa1VarB);
                }
                ((zd2.t4) nrVar.P0(zd2.t4.class)).f444085f.add(b7Var);
                ((zd2.v0) nrVar.P0(zd2.v0.class)).f444224t4.add(b7Var);
            }
            xi0.h.f423953a.a();
            Bundle bundle = new Bundle();
            if (epVar != ep.f106555e) {
                bundle.putInt("PARAM_FINDER_LIVE_EMOJI_COMMENT_RECOMMEND_SRC", epVar.f106559d);
            }
            cVar.statusChange(aj0.b.N, bundle);
            if (((Boolean) ((q32.a) ((oh5.n) x52.nl.G6).getValue()).p()).booleanValue()) {
                ah0.v.T(5000L, new zq(nrVar, xa1VarB));
            }
        } else if (nrVar.L1()) {
            zd2.e0 e0Var = (zd2.e0) nrVar.P0(zd2.e0.class);
            kg1 kg1Var = (kg1) e0Var.f443734m.getValue();
            if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
                string = "";
            }
            kg1 kg1Var2 = new kg1();
            int i17 = xb5.v.f422314a;
            kg1Var2.set(0, 1);
            kg1Var2.set(1, string);
            kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
            xa1 xa1Var = new xa1();
            ac1 ac1Var = new ac1();
            ac1Var.set(0, emojiInfo.getMd5());
            xa1Var.set(4, com.tencent.mm.protobuf.g.b(ac1Var.toByteArray()));
            xa1Var.set(1, 20124);
            xa1Var.set(2, nt0.w1.s() + System.currentTimeMillis());
            kg1Var2.getString(1);
            th1 th1Var3 = new th1();
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(nt0.w1.s());
            tb2.e eVar = tb2.e.f363001m;
            if (eVar == null || (strM = ((zd2.v0) eVar.a(zd2.v0.class)).q4()) == null) {
                strM = nt0.w1.m();
            }
            finderContact.setNickname(strM);
            finderContact.setHeadUrl("");
            th1Var3.set(0, finderContact);
            xa1Var.set(13, th1Var3);
            xa1Var.set(8, kg1Var2);
            e0Var.G3(string, xa1Var);
            aj0.b bVar = aj0.b.P;
            Bundle bundle2 = new Bundle();
            bundle2.putInt("PARAM_FINDER_LIVE_BOX_MSG_TYPE", 20124);
            cVar2.statusChange(bVar, bundle2);
        }
        nrVar.F1();
    }

    @Override // aj0.a
    public boolean B0() throws JSONException {
        if (u0() != 0) {
            return false;
        }
        if (this.W == this.f107617r) {
            this.R.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
            this.W = 0;
            O1(0);
        } else {
            C1(true);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B1() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nr.B1():void");
    }

    public final void C1(boolean z16) throws JSONException {
        ArrayList arrayList;
        d72.c0 c0Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "changeToPreviewMode: notify=" + z16, null);
        this.W = 0;
        K0(4);
        ks ksVar = this.U;
        if (ksVar != null) {
            if (ksVar.f107227p) {
                vf vfVarF = ksVar.f();
                if (vfVarF != null) {
                    vfVarF.K0(0);
                }
                ksVar.f107227p = false;
            }
            y62.xd xdVar = (y62.xd) ksVar.f107218d.T0(y62.xd.class);
            if (xdVar != null && (c0Var = xdVar.f432149p) != null) {
                c0Var.c(0);
            }
        }
        MMEditText mMEditText = this.f107632y;
        mMEditText.clearFocus();
        ViewGroup viewGroup = this.f3734d;
        Object systemService = viewGroup.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(mMEditText.getWindowToken(), 0);
        H1(false);
        zc2.g gVar = (zc2.g) T0(zc2.g.class);
        if (gVar != null) {
            gVar.O3();
        }
        ad2.c cVar = this.M;
        if (cVar != null && (arrayList = cVar.f2525a) != null) {
            ah0.v.a0(arrayList, new ad2.b(3));
        }
        ((ArrayList) this.f107624u1).clear();
        if (z16) {
            viewGroup.post(new lp(this));
        }
        this.f107622t1 = false;
        this.f107626v1 = 0;
    }

    public final void D1() {
        ArrayList arrayList;
        zd2.v0 v0Var = (zd2.v0) S0().a(zd2.v0.class);
        int i16 = ((zd2.v0) S0().a(zd2.v0.class)).X3;
        a22 a22Var = (a22) ph5.n0.X(v0Var.Y3);
        if (this.N == i16) {
            return;
        }
        ad2.c cVarA = ad2.c.f2524b.a(a22Var);
        StringBuilder sb6 = new StringBuilder("quickReplyInfo pre: models:");
        ad2.c cVar = this.M;
        sb6.append((cVar == null || (arrayList = cVar.f2525a) == null) ? null : Integer.valueOf(arrayList.size()));
        sb6.append(",version:");
        sb6.append(this.N);
        sb6.append(", new: models:");
        ArrayList arrayList2 = cVarA.f2525a;
        sb6.append(arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null);
        sb6.append(",version:");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", sb6.toString(), null);
        this.M = cVarA;
        this.N = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0021  */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.TextView, com.tencent.mm.ui.widget.MMEditText] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E1() {
        /*
            r5 = this;
            java.lang.Class<zd2.m0> r0 = zd2.m0.class
            androidx.lifecycle.c1 r0 = r5.P0(r0)
            zd2.m0 r0 = (zd2.m0) r0
            boolean r1 = r0.f443938g
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L18
            wq4.d30 r0 = r0.f443937f
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getString(r2)
            goto L22
        L18:
            wq4.d30 r0 = r0.f443937f
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getString(r3)
            goto L22
        L21:
            r0 = r4
        L22:
            if (r0 == 0) goto L2a
            int r1 = r0.length()
            if (r1 != 0) goto L2b
        L2a:
            r3 = r2
        L2b:
            if (r3 != 0) goto L2e
            goto L4b
        L2e:
            java.lang.Class<x90.x> r0 = x90.x.class
            bv4.m r0 = bv4.n0.c(r0)
            x90.x r0 = (x90.x) r0
            java.lang.String r1 = J1(r5, r4, r2, r4)
            java.lang.String r2 = ":"
            java.lang.String r1 = r1.concat(r2)
            w90.e r0 = (w90.e) r0
            r0.getClass()
            android.content.Context r0 = r5.T
            android.text.SpannableString r0 = com.tencent.mm.pluginsdk.ui.span.a0.i(r0, r1)
        L4b:
            com.tencent.mm.ui.widget.MMEditText r1 = r5.f107632y
            r1.setHint(r0)
            r1.setText(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nr.E1():void");
    }

    public final void F1() throws JSONException, Resources.NotFoundException {
        if (((zd2.e0) P0(zd2.e0.class)).D3()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "inBox, keep show keyboard", null);
            E1();
            return;
        }
        P1();
        R1();
        Context context = this.T;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context).hideVKB();
        C1(true);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void G0(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.G0(i16, permissions, grantResults);
        if (i16 == 80) {
            if (!(!(grantResults.length == 0)) || grantResults[0] == 0) {
                return;
            }
            Context context = this.T;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            if (s3.h.e((MMActivity) context, "android.permission.RECORD_AUDIO")) {
                return;
            }
            ViewGroup viewGroup = this.f3734d;
            tw4.e1.B(viewGroup.getContext(), viewGroup.getContext().getString(R.string.hhn), viewGroup.getContext().getString(R.string.hht), viewGroup.getContext().getString(R.string.g6z), viewGroup.getContext().getString(R.string.aq7), false, new sq(this), null);
        }
    }

    public final void H1(boolean z16) {
        ((zd2.v0) P0(zd2.v0.class)).D1 = z16;
        aj0.b bVar = aj0.b.S2;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) P0(zd2.v0.class)).D1);
        this.f107612p.statusChange(bVar, bundle);
    }

    public final vf I1() {
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0159 A[EDGE_INSN: B:239:0x0159->B:198:0x0159 BREAK  A[LOOP:3: B:182:0x012a->B:243:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[LOOP:3: B:182:0x012a->B:243:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v3, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K0(int r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nr.K0(int):void");
    }

    public final void K1() {
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.S;
        finderLiveVoiceInputPanel.c();
        MMEditText inputEt = this.f107632y;
        kotlin.jvm.internal.o.f(inputEt, "inputEt");
        finderLiveVoiceInputPanel.setTextArea(inputEt);
        finderLiveVoiceInputPanel.setCloseBtnListener(new jq(this));
        finderLiveVoiceInputPanel.setCallback(new lq(this));
    }

    public final boolean L1() {
        kg1 kg1Var = (kg1) ((zd2.e0) P0(zd2.e0.class)).f443734m.getValue();
        if (kg1Var == null) {
            return false;
        }
        int integer = kg1Var.getInteger(0);
        int i16 = xb5.v.f422314a;
        return integer == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:626:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0abd  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:864:0x0b64  */
    /* JADX WARN: Removed duplicated region for block: B:867:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x0b82  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x0bae  */
    /* JADX WARN: Removed duplicated region for block: B:880:0x0bd0  */
    /* JADX WARN: Removed duplicated region for block: B:893:0x0493 A[EDGE_INSN: B:893:0x0493->B:630:0x0493 BREAK  A[LOOP:3: B:609:0x0438->B:896:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:896:? A[LOOP:3: B:609:0x0438->B:896:?, LOOP_END, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r42, android.os.Bundle r43) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3057
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nr.M0(aj0.b, android.os.Bundle):void");
    }

    public final boolean M1() {
        return (L1() || N1()) ? false : true;
    }

    public final boolean N1() {
        y62.ju juVar = (y62.ju) T0(y62.ju.class);
        if (juVar != null) {
            return juVar.f431044s;
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        androidx.lifecycle.o lifecycle;
        super.O0();
        this.R.setOnTextOperationListener(null);
        ViewParent viewParent = this.R;
        androidx.lifecycle.v vVar = viewParent instanceof androidx.lifecycle.v ? (androidx.lifecycle.v) viewParent : null;
        if (vVar != null) {
            Context context = this.T;
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                lifecycle.c(vVar);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "removeObserver", null);
            }
        }
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.S;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveVoiceInputPanel.f128564d, "destroy", null);
        finderLiveVoiceInputPanel.d();
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = finderLiveVoiceInputPanel.f128565e;
        if (finderLiveVoiceInputLayout != null) {
            finderLiveVoiceInputLayout.setVoiceDetectListener(null);
        }
        finderLiveVoiceInputPanel.f128565e = null;
        if (finderLiveVoiceInputPanel.f128583z != null && finderLiveVoiceInputPanel.mPhoneStateListener != null) {
            ((com.tencent.mm.sdk.platformtools.p5) bv4.n0.c(com.tencent.mm.sdk.platformtools.p5.class)).ga(finderLiveVoiceInputPanel.mPhoneStateListener);
            yo2.t tVar = finderLiveVoiceInputPanel.mPhoneStateListener;
            if (tVar != null) {
                tVar.f438212a = null;
            }
            finderLiveVoiceInputPanel.mPhoneStateListener = null;
        }
        finderLiveVoiceInputPanel.f128583z = null;
        Integer num = (Integer) ph5.n0.Y(finderLiveVoiceInputPanel.C, finderLiveVoiceInputPanel.A);
        if (num != null) {
            int iIntValue = num.intValue();
            yo2.c cVar = finderLiveVoiceInputPanel.f128582y;
            if (cVar != null) {
                synchronized (cVar) {
                    yo2.c.f438187j = iIntValue;
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINOF_FINDER_LIVE_VOICE_INPUT_DEF_LANG_HISTORY_INT_SYNC, Integer.valueOf(yo2.c.f438187j));
                }
            }
        }
        View viewFindViewById = finderLiveVoiceInputPanel.findViewById(R.id.p5x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FinderLiveVoiceInputLayoutImpl finderLiveVoiceInputLayoutImpl = (FinderLiveVoiceInputLayoutImpl) viewFindViewById;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveVoiceInputPanel.f128564d, "voiceInputLayout do stop!", null);
        finderLiveVoiceInputLayoutImpl.b();
        com.tencent.mm.sdk.platformtools.q3 mmHandler = finderLiveVoiceInputLayoutImpl.getMmHandler();
        if (mmHandler != null) {
            mmHandler.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.sdk.platformtools.q3 callUiHandler = finderLiveVoiceInputLayoutImpl.getCallUiHandler();
        if (callUiHandler != null) {
            callUiHandler.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.sdk.platformtools.e4 amplitudeTimer = finderLiveVoiceInputLayoutImpl.getAmplitudeTimer();
        if (amplitudeTimer != null) {
            amplitudeTimer.d();
        }
        this.f107616q1 = false;
    }

    public final void O1(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "[layoutInputView]", null);
        ViewGroup viewGroup = this.f3734d;
        if (viewGroup.getContext() instanceof Activity) {
            View view = this.f107629x;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            boolean zV0 = v0();
            Context context = this.T;
            if (zV0) {
                layoutParams2.bottomMargin = i16;
            } else {
                layoutParams2.bottomMargin = com.tencent.mm.ui.nk.c(context) + i16;
            }
            view.setLayoutParams(layoutParams);
            B1();
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, i16);
            if (v0()) {
                layoutParams3.setMarginEnd(com.tencent.mm.ui.nk.c(context));
            } else {
                layoutParams3.bottomMargin = com.tencent.mm.ui.nk.c(context);
            }
            SmileyPanel smileyPanel = this.R;
            smileyPanel.setLayoutParams(layoutParams3);
            if (smileyPanel.getParent() == null) {
                this.f107625v.addView(smileyPanel, layoutParams3);
            }
            FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.S;
            finderLiveVoiceInputPanel.setLayoutParams(layoutParams3);
            if (finderLiveVoiceInputPanel.getParent() == null) {
                this.f107627w.addView(finderLiveVoiceInputPanel, layoutParams3);
            }
            viewGroup.post(new nq(this, i16));
        }
    }

    public final void P1() throws Resources.NotFoundException {
        Q1(this.R);
        Drawable drawable = this.f3734d.getContext().getResources().getDrawable(R.raw.icons_filled_sticker);
        com.tencent.mm.ui.gk.f(drawable, -1);
        this.A.setImageDrawable(drawable);
        this.W = 0;
    }

    public final void Q1(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        view.animate().alpha(0.0f).setDuration(220L).setListener(new rq(view)).start();
    }

    public final void R1() throws Resources.NotFoundException {
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = this.S;
        Q1(finderLiveVoiceInputPanel);
        yo2.r rVar = finderLiveVoiceInputPanel.f128571n;
        String str = finderLiveVoiceInputPanel.f128564d;
        if (rVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "closePanel onClearBtnDown", null);
            if (finderLiveVoiceInputPanel.f128575r != 0) {
                finderLiveVoiceInputPanel.f128575r = 0L;
            }
        }
        TextView textView = finderLiveVoiceInputPanel.f128569i;
        if (textView != null) {
            textView.setVisibility(finderLiveVoiceInputPanel.C.size() < 2 ? 8 : 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "pause", null);
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = finderLiveVoiceInputPanel.f128565e;
        if (finderLiveVoiceInputLayout != null) {
            finderLiveVoiceInputLayout.a();
        }
        Drawable drawable = this.f3734d.getContext().getResources().getDrawable(R.raw.voice_input_filled);
        com.tencent.mm.ui.gk.f(drawable, -1);
        this.C.setImageDrawable(drawable);
        this.W = 0;
    }

    public final void S1(View view) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "onShowPanel", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "onShowPanel", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "onShowPanel", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin", "onShowPanel", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.animate().alpha(1.0f).setDuration(220L).setListener(null).start();
    }

    public final void T1(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "setInputEtFilter maxTextNum:" + i16, null);
        this.f107632y.setFilters(new InputFilter[]{er.f106563d, new fr(i16, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2)});
    }

    public final void U1() throws Resources.NotFoundException {
        S1(this.R);
        R1();
        Context context = this.T;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context).hideVKB();
        O1(this.f107633y0);
        Drawable drawable = this.f3734d.getContext().getResources().getDrawable(R.raw.icons_filled_keyboard);
        com.tencent.mm.ui.gk.f(drawable, -1);
        this.A.setImageDrawable(drawable);
        this.W = this.f107619s;
    }

    public final void V1(long j16, String scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        ah0.v.T(j16, new mr(this, scene));
    }

    public final void W1(Bundle bundle, String str) {
        List list = this.f107624u1;
        if (!list.isEmpty()) {
            bundle.putInt("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_TYPE", ((od2.b4) ph5.n0.V(list)).a());
            Iterator it = ((ArrayList) list).iterator();
            String str2 = "";
            while (it.hasNext()) {
                str2 = str2 + ((od2.b4) it.next()).f318010a;
            }
            bundle.putBoolean("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_UPDATE", !kotlin.jvm.internal.o.b(str, str2));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // aj0.a
    public void w0(boolean z16, int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "show:" + z16 + ", height:" + i16 + ", curMode:" + this.W, null);
        if (i16 > 0 && i16 != this.f107633y0) {
            this.f107633y0 = i16;
        }
        int i17 = this.f107615q;
        if (z16) {
            R1();
            P1();
            O1(i16);
            this.W = i17;
            return;
        }
        int i18 = this.W;
        if (i18 == i17 || i18 == 0) {
            this.W = 0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
            this.R.setLayoutParams(layoutParams);
            this.S.setLayoutParams(layoutParams);
            O1(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() throws Resources.NotFoundException {
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.o lifecycle;
        super.y0();
        SmileyPanel smileyPanel = this.R;
        smileyPanel.setOnTextOperationListener(new hq(this));
        androidx.lifecycle.v vVar = smileyPanel instanceof androidx.lifecycle.v ? (androidx.lifecycle.v) smileyPanel : null;
        Context context = this.T;
        if (vVar != null) {
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                lifecycle.a(vVar);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "addObserver", null);
            }
        }
        this.f107616q1 = true;
        TextView textView = this.f107635z;
        Layout.getDesiredWidth(textView.getText(), textView.getPaint());
        com.tencent.mm.ui.lk.e(context, R.dimen.dj);
        textView.getPaddingStart();
        textView.getPaddingEnd();
        y62.h3 h3Var = (y62.h3) T0(y62.h3.class);
        if (h3Var != null && (j0Var = h3Var.f430797p) != null) {
            j0Var.observe(this, new oq(this));
        }
        K1();
    }
}
