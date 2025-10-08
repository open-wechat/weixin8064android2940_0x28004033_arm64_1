package wk2;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.na;
import dz0.pa;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.j9;
import pp2.s8;
import qb2.ge;
import qb2.nc;
import wq4.ao1;
import wq4.cx3;
import wq4.gn2;
import wq4.gu2;
import wq4.os5;
import wq4.ro4;
import wq4.t12;
import wq4.yw3;
import wq4.zt2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class u5 implements View.OnClickListener {
    public final oh5.g A;
    public final oh5.g B;
    public final TextView C;
    public final ViewGroup D;
    public final ViewGroup E;
    public final zk2.s3 F;
    public zk2.m G;
    public zk2.m H;
    public kotlinx.coroutines.q2 I;

    /* renamed from: d, reason: collision with root package name */
    public final uk2.h1 f393095d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f393096e;

    /* renamed from: f, reason: collision with root package name */
    public final tb2.e f393097f;

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f393098g;

    /* renamed from: h, reason: collision with root package name */
    public final String f393099h;

    /* renamed from: i, reason: collision with root package name */
    public final View f393100i;

    /* renamed from: m, reason: collision with root package name */
    public final View f393101m;

    /* renamed from: n, reason: collision with root package name */
    public final View f393102n;

    /* renamed from: o, reason: collision with root package name */
    public final View f393103o;

    /* renamed from: p, reason: collision with root package name */
    public final View f393104p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f393105q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f393106r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f393107s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f393108t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f393109u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f393110v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f393111w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f393112x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f393113y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f393114z;

    public u5(uk2.h1 shoppingList, ViewGroup root, tb2.e buContext, kotlinx.coroutines.x0 x0Var) {
        kotlin.jvm.internal.o.g(shoppingList, "shoppingList");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f393095d = shoppingList;
        this.f393096e = root;
        this.f393097f = buContext;
        this.f393098g = x0Var;
        this.f393099h = "ShoppingPanelHeaderHolder";
        this.f393100i = root.findViewById(R.id.qye);
        View viewFindViewById = root.findViewById(R.id.qyd);
        this.f393101m = viewFindViewById;
        this.f393102n = viewFindViewById.findViewById(R.id.r1k);
        this.f393103o = viewFindViewById.findViewById(R.id.f8u);
        this.f393104p = viewFindViewById.findViewById(R.id.qyy);
        View viewFindViewById2 = root.findViewById(R.id.flz);
        TextView textView = (TextView) viewFindViewById2;
        oj.o0(textView.getPaint(), 0.8f);
        float f16 = 400;
        textView.setTextSize(1, (js4.e.g() * 15.0f) / f16);
        kotlin.jvm.internal.o.f(viewFindViewById2, "apply(...)");
        this.f393105q = oh5.h.a(new a5(this));
        oh5.h.a(new b5(this));
        this.f393106r = oh5.h.a(new p5(this));
        View viewFindViewById3 = z().findViewById(R.id.mui);
        TextView textView2 = (TextView) viewFindViewById3;
        oj.o0(textView2.getPaint(), 0.8f);
        textView2.setTextSize(1, (15.0f * js4.e.g()) / f16);
        kotlin.jvm.internal.o.f(viewFindViewById3, "apply(...)");
        this.f393107s = (TextView) viewFindViewById3;
        this.f393108t = oh5.h.a(new o5(this));
        this.f393109u = oh5.h.a(new n5(this));
        View viewFindViewById4 = w().findViewById(R.id.mug);
        TextView textView3 = (TextView) viewFindViewById4;
        md2.k4 k4Var = md2.k4.f304092a;
        kotlin.jvm.internal.o.d(textView3);
        try {
            textView3.setTypeface(Typeface.createFromAsset(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets(), "fonts/SF-Pro-Text-MediumItalic.ttf"));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveUtil", "setShopScoreTypeFace() Exception:" + e16.getMessage(), null);
        }
        oj.o0(textView3.getPaint(), 0.8f);
        h12.f fVar = h12.f.f257991a;
        fVar.g(textView3, 13.0f);
        kotlin.jvm.internal.o.f(viewFindViewById4, "apply(...)");
        this.f393110v = (TextView) viewFindViewById4;
        View viewFindViewById5 = w().findViewById(R.id.mue);
        TextView textView4 = (TextView) viewFindViewById5;
        oj.o0(textView4.getPaint(), 0.8f);
        fVar.g(textView4, 12.0f);
        kotlin.jvm.internal.o.f(viewFindViewById5, "apply(...)");
        this.f393111w = (TextView) viewFindViewById5;
        this.f393112x = oh5.h.a(new k5(this));
        oh5.h.a(new l5(this));
        oh5.h.a(new m5(this));
        this.f393113y = oh5.h.a(new o4(this));
        this.f393114z = oh5.h.a(new g5(this));
        this.A = oh5.h.a(new e5(this));
        this.B = oh5.h.a(new f5(this));
        View viewFindViewById6 = w().findViewById(R.id.mua);
        TextView textView5 = (TextView) viewFindViewById6;
        kotlin.jvm.internal.o.d(textView5);
        fVar.g(textView5, 12.0f);
        kotlin.jvm.internal.o.f(viewFindViewById6, "apply(...)");
        this.C = (TextView) viewFindViewById6;
        View viewFindViewById7 = this.f393100i.findViewById(R.id.s5y);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.D = (ViewGroup) viewFindViewById7;
        View viewFindViewById8 = this.f393100i.findViewById(R.id.s5v);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.E = (ViewGroup) viewFindViewById8;
        View viewFindViewById9 = this.f393096e.findViewById(R.id.f40278bd4);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.F = new zk2.s3((ViewGroup) viewFindViewById9, l());
        s65.a1.h(z(), new j5(this));
        MapExpandKt.visitChild(A(), n4.f392999d);
    }

    public static final void a(u5 u5Var) throws JSONException, IOException {
        String string;
        String string2;
        int i16;
        yw3 yw3Var;
        u5 u5Var2 = u5Var;
        tb2.e eVar = u5Var2.f393097f;
        os5 os5Var = ((c6) eVar.a(c6.class)).I;
        if (os5Var != null) {
            gu2 gu2Var = (gu2) os5Var.getCustom(2);
            if (gu2Var == null || (string = gu2Var.getString(0)) == null) {
                string = "";
            }
            gu2 gu2Var2 = (gu2) os5Var.getCustom(2);
            if (gu2Var2 == null || (string2 = gu2Var2.getString(1)) == null) {
                string2 = "";
            }
            long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
            String anchorUserName = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
            String sessionId = String.valueOf(((zd2.v0) eVar.a(zd2.v0.class)).f444144f2);
            String requestId = ((zd2.v0) eVar.a(zd2.v0.class)).E3;
            String str = ((zd2.v0) eVar.a(zd2.v0.class)).S2;
            String str2 = str != null ? str : "";
            kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            kotlin.jvm.internal.o.g(requestId, "requestId");
            String string3 = x8.r0().toString();
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = string;
            w0Var.f275960f = string2;
            w0Var.f275965i = new ge();
            w0Var.f275967k = 1177;
            w0Var.f275968l = "shop_window:" + j16 + ':' + anchorUserName + "::" + sessionId + ':' + string3 + ':' + requestId + ':' + str2;
            md2.j4 j4Var = md2.j4.f304079a;
            w0Var.f275954c = j4Var.x();
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            String sceneNote = w0Var.f275968l;
            kotlin.jvm.internal.o.f(sceneNote, "sceneNote");
            h4Var.getClass();
            h4Var.f433959n = sceneNote;
            ux1.i iVar = ux1.o.f376758a;
            kotlin.jvm.internal.o.g(string3, "<set-?>");
            ux1.o.f376774q = string3;
            j9 j9Var = (j9) bv4.n0.c(j9.class);
            String appId = w0Var.f275952b;
            kotlin.jvm.internal.o.f(appId, "appId");
            ((fk2.f3) j9Var).Xe(3L, appId, string3, 1177L, sessionId, "shop_window", requestId);
            uk2.b2.f373613a.k(w0Var);
            h21.e3 e3Var = h21.e3.POPUP;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
            int integer = os5Var.getInteger(1);
            ViewGroup viewGroup = u5Var2.f393096e;
            if (integer == 0) {
                if (os5Var.getInteger(16) == 2) {
                    w0Var.G = new HalfScreenConfig(false, 0, null, false, null, false, null, h21.a2.f258100d, false, false, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -130, 2047, null);
                }
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((q9) ((s8) zVar.a((AppCompatActivity) context).c(s8.class))).I3(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), w0Var);
                qb2.d4 d4Var = qb2.d4.f334257a;
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                qb2.d4.n(d4Var, context2, u5Var2.f393097f, w0Var, true, null, 16, null);
            } else {
                if (os5Var.getInteger(1) == 1) {
                    bv4.m mVarC = bv4.n0.c(pa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pa paVar = (pa) mVarC;
                    Context context3 = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context3, "getContext(...)");
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    finderJumpInfo.setJumpinfo_type(6);
                    cx3 cx3Var = (cx3) os5Var.getCustom(3);
                    if (cx3Var != null) {
                        yw3Var = new yw3();
                        yw3Var.set(0, cx3Var.getString(0));
                        yw3Var.set(1, cx3Var.getString(1));
                        i16 = 2;
                        yw3Var.set(2, URLDecoder.decode(cx3Var.getString(2), rv.f32703b));
                    } else {
                        i16 = 2;
                        yw3Var = null;
                    }
                    finderJumpInfo.setLite_app_info(yw3Var);
                    MiniAppInfo miniAppInfo = new MiniAppInfo();
                    miniAppInfo.setApp_id(w0Var.f275952b);
                    miniAppInfo.setPath(w0Var.f275960f);
                    gu2 gu2Var3 = (gu2) os5Var.getCustom(i16);
                    miniAppInfo.setAppusername(gu2Var3 != null ? gu2Var3.getString(i16) : null);
                    miniAppInfo.setVersion_type(j4Var.x());
                    finderJumpInfo.setMini_app_info(miniAppInfo);
                    Context context4 = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context4, "getContext(...)");
                    d05.z zVar2 = d05.z.f207384a;
                    if (!(context4 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((q9) ((s8) zVar2.a((AppCompatActivity) context4).c(s8.class))).G3(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), finderJumpInfo);
                    pa.Y6(paVar, context3, finderJumpInfo, w0Var, 0, null, 24, null);
                }
                u5Var2 = u5Var;
            }
        } else {
            u5Var2 = u5Var;
        }
        u5Var2.f393095d.t();
    }

    public static final void b(u5 u5Var, yc2.u3 u3Var) throws JSONException {
        JSONObject jSONObject;
        os5 os5Var = ((c6) u5Var.f393097f.a(c6.class)).I;
        Integer numValueOf = os5Var != null ? Integer.valueOf(os5Var.getInteger(18)) : null;
        if (numValueOf != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("window_type", numValueOf.intValue());
            jSONObject = jSONObject2;
        } else {
            jSONObject = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(u5Var.f393099h, "report shopwindow action = " + u3Var.name() + ", type = " + numValueOf, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, u3Var, null, null, null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
    }

    public static final void f(u5 u5Var, boolean z16) {
        os5 os5Var = ((c6) u5Var.f393097f.a(c6.class)).I;
        int integer = os5Var != null ? os5Var.getInteger(11) : 0;
        tb2.e eVar = u5Var.f393097f;
        os5 os5Var2 = ((c6) eVar.a(c6.class)).I;
        String string = os5Var2 != null ? os5Var2.getString(12) : null;
        os5 os5Var3 = ((c6) eVar.a(c6.class)).I;
        String string2 = os5Var3 != null ? os5Var3.getString(13) : null;
        oh5.g gVar = u5Var.f393114z;
        oh5.g gVar2 = u5Var.B;
        oh5.g gVar3 = u5Var.A;
        if (!z16 || integer == 0) {
            Object value = ((oh5.n) gVar3).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((ImageView) value).setVisibility(8);
            Object value2 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((TextView) value2).setVisibility(8);
            Object value3 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            View view = (View) value3;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkScore$setGuarantee", "(Lcom/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkScore$setGuarantee", "(Lcom/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        View view2 = (View) value4;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkScore$setGuarantee", "(Lcom/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkScore$setGuarantee", "(Lcom/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value5 = ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((ImageView) value5).setVisibility(0);
        Object value6 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ((TextView) value6).setVisibility(0);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.z3 z3Var = new oe2.z3(string, f40.f119621e);
        Object value7 = ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        dVarE.c(z3Var, (ImageView) value7, p1Var.h(oe2.o1.f319037s));
        Object value8 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value8, "getValue(...)");
        ((TextView) value8).setText(string2);
    }

    public final View A() {
        os5 os5Var = ((c6) this.f393097f.a(c6.class)).I;
        boolean z16 = false;
        if (os5Var != null && os5Var.getInteger(16) == 1) {
            z16 = true;
        }
        if (z16) {
            View view = this.f393101m;
            kotlin.jvm.internal.o.d(view);
            return view;
        }
        View view2 = this.f393100i;
        kotlin.jvm.internal.o.d(view2);
        return view2;
    }

    public final void B() {
        gu2 gu2Var = ((c6) this.f393097f.a(c6.class)).f443654p0;
        if (gu2Var == null) {
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = gu2Var.getString(0);
        w0Var.f275960f = gu2Var.getString(1);
        w0Var.f275967k = 1177;
        w0Var.W = h21.q0.f258334e;
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = this.f393096e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d4Var.m(context, this.f393097f, w0Var, true, null);
    }

    public final void C(String str, boolean z16) throws JSONException {
        int i16 = z16 ? 1031 : i51.c.CTRL_INDEX;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("commerceAction", i16);
        jSONObject.put("btn_word", str);
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final boolean c() {
        t12 t12Var;
        tb2.e eVar = this.f393097f;
        ao1 ao1Var = ((c6) eVar.a(c6.class)).f443651n;
        if ((ao1Var != null ? (t12) ao1Var.getCustom(11) : null) == null) {
            return false;
        }
        ao1 ao1Var2 = ((c6) eVar.a(c6.class)).f443651n;
        return !(ao1Var2 != null && (t12Var = (t12) ao1Var2.getCustom(11)) != null && t12Var.getInteger(0) == 0);
    }

    public final void d() throws JSONException {
        tb2.e eVar = this.f393097f;
        ao1 ao1Var = ((c6) eVar.a(c6.class)).N;
        if ((ao1Var != null ? (gn2) ao1Var.getCustom(36) : null) == null) {
            ao1 ao1Var2 = ((c6) eVar.a(c6.class)).N;
            if ((ao1Var2 != null ? (gn2) ao1Var2.getCustom(37) : null) == null) {
                if (!(((c6) eVar.a(c6.class)).f443654p0 != null)) {
                    View viewJ = j();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewJ, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewJ.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewJ, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                h12.f fVar = h12.f.f257991a;
                View viewFindViewById = j().findViewById(R.id.fld);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                fVar.j(viewFindViewById, 20.0f, 20.0f);
                View viewFindViewById2 = j().findViewById(R.id.rn_);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                fVar.j(viewFindViewById2, 20.0f, 20.0f);
                View viewFindViewById3 = j().findViewById(R.id.fle);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                fVar.g((TextView) viewFindViewById3, 12.0f);
                if (j().getVisibility() != 0) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0 p0Var = (yc2.p0) mVarC;
                    yc2.q3 q3Var = yc2.q3.f434379s;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("commerceAction", i51.c.CTRL_INDEX);
                    jSONObject.put("btn_word", "\u8d2d\u7269\u8f66");
                    yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
                    View viewK = k();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewK, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewK.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewK, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewJ2 = j();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewJ2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewJ2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewJ2, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewL = l();
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewL, arrayList4.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewL.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewL, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                return;
            }
        }
        View viewJ3 = j();
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewJ3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewJ3.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewJ3, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkCartShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void e() throws JSONException {
        gn2 gn2Var;
        gn2 gn2Var2;
        tb2.e eVar = this.f393097f;
        ao1 ao1Var = ((c6) eVar.a(c6.class)).N;
        oe2.p1 p1Var = oe2.p1.f319052a;
        String str = this.f393099h;
        if (ao1Var != null && (gn2Var2 = (gn2) ao1Var.getCustom(36)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkFavShow 1 " + gn2Var2.getString(0), null);
            View viewK = k();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewK, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewK.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewK, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewL = l();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewL, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewL, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m().setVisibility(0);
            View viewJ = j();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewJ, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewJ.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewJ, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            n().setText(gn2Var2.getString(0));
            com.tencent.mm.sdk.platformtools.m2.j(str, "fav icon = " + gn2Var2.getString(1), null);
            p1Var.e().b(new oe2.z3(gn2Var2.getString(1), f40.f119622f), p1Var.h(oe2.o1.f319037s)).c(m());
            C("\u6536\u85cf", false);
            l().setOnClickListener(new p4(this, gn2Var2));
            return;
        }
        ao1 ao1Var2 = ((c6) eVar.a(c6.class)).N;
        if (ao1Var2 == null || (gn2Var = (gn2) ao1Var2.getCustom(37)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkFavShow 2 " + gn2Var.getString(0), null);
        View viewK2 = k();
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewK2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewK2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewK2, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewL2 = l();
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewL2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewL2.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewL2, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m().setVisibility(0);
        View viewJ2 = j();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewJ2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewJ2.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewJ2, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder", "checkFavShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n().setText(gn2Var.getString(0));
        com.tencent.mm.sdk.platformtools.m2.j(str, "fav icon = " + gn2Var.getString(1), null);
        p1Var.e().b(new oe2.z3(gn2Var.getString(1), f40.f119622f), p1Var.h(oe2.o1.f319037s)).c(m());
        C("\u62c7\u6307\u8d5e", false);
        l().setOnClickListener(new q4(this, gn2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x06da A[Catch: Exception -> 0x06d3, TRY_LEAVE, TryCatch #3 {Exception -> 0x06d3, blocks: (B:151:0x06ca, B:159:0x06da), top: B:250:0x06ca }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x06f7 A[Catch: Exception -> 0x070e, TryCatch #1 {Exception -> 0x070e, blocks: (B:161:0x06e6, B:162:0x06f7, B:164:0x06ff), top: B:247:0x06d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0754 A[Catch: Exception -> 0x074f, TRY_LEAVE, TryCatch #0 {Exception -> 0x074f, blocks: (B:170:0x0746, B:178:0x0754), top: B:244:0x0746 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x084f A[Catch: Exception -> 0x084a, TryCatch #2 {Exception -> 0x084a, blocks: (B:213:0x0841, B:221:0x084f, B:222:0x0854), top: B:249:0x0841 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0854 A[Catch: Exception -> 0x084a, TRY_LEAVE, TryCatch #2 {Exception -> 0x084a, blocks: (B:213:0x0841, B:221:0x084f, B:222:0x0854), top: B:249:0x0841 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x09b8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0746 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 2498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.u5.g():void");
    }

    public final void h(boolean z16) {
        Object next;
        String string;
        String string2;
        String string3;
        String str;
        ao1 ao1Var = ((c6) this.f393097f.a(c6.class)).f443651n;
        t12 t12Var = ao1Var != null ? (t12) ao1Var.getCustom(11) : null;
        Iterator it = this.f393095d.M.f383829p.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            sf2.j5 j5Var = (sf2.j5) next;
            if ((j5Var instanceof qd2.m0) && ((qd2.m0) j5Var).G == 1) {
                break;
            }
        }
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f393096e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qd2.m0 m0Var = (qd2.m0) ((sf2.j5) next);
        StringBuilder sb6 = new StringBuilder("#enterShopCustomerService ");
        sb6.append(m0Var != null ? Long.valueOf(m0Var.f335607w) : null);
        sb6.append(", ");
        sb6.append(t12Var != null ? Integer.valueOf(t12Var.getInteger(0)) : "null");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        if (t12Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "#enterShopCustomerService csInfo is null. jump to msg", null);
            md2.k4.O(context);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "#enterShopCustomerService " + ah0.b0.g(t12Var), null);
        int integer = t12Var.getInteger(0);
        if (integer == 1) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ce(2);
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(t12Var.getString(1), new md2.k1(t12Var, m0Var, context));
            return;
        }
        String str2 = "";
        if (integer == 2) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ce(4);
            bv4.m mVarC = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            na naVar = (na) mVarC;
            gu2 gu2Var = (gu2) t12Var.getCustom(2);
            String str3 = (gu2Var == null || (string2 = gu2Var.getString(0)) == null) ? "" : string2;
            gu2 gu2Var2 = (gu2) t12Var.getCustom(2);
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).rh(context, str3, (gu2Var2 == null || (string = gu2Var2.getString(1)) == null) ? "" : string, 1177, "");
            return;
        }
        if (integer == 3) {
            String string4 = t12Var.getString(3);
            if (string4 == null || string4.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "invalid h5 url", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", t12Var.getString(3));
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (integer != 4 && integer != 6) {
            md2.k4.O(context);
            return;
        }
        int integer2 = t12Var.getInteger(0);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ce(integer2 != 4 ? 5 : 3);
        zt2 zt2Var = (zt2) t12Var.getCustom(4);
        if (zt2Var == null || (string3 = zt2Var.getString(0)) == null) {
            string3 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "#enterShopCustomerService type = " + integer2 + " kfUrl=" + string3, null);
        mx0.z zVar = (mx0.z) bv4.n0.c(mx0.z.class);
        if (zVar != null) {
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
            openIMKefuStartConversationRequest.f68085d = context;
            openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
            openIMKefuStartConversationRequest.f68087f = 11;
            wq4.k4 k4Var2 = new wq4.k4();
            k4Var2.f402867d = string3;
            ro4 ro4Var = new ro4();
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && (str = v0Var.f444185n) != null) {
                str2 = str;
            }
            ro4Var.f409204e = str2;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "entityid " + ro4Var.f409204e, null);
            k4Var2.f402870g = ro4Var;
            openIMKefuStartConversationRequest.f68090i = k4Var2;
            openIMKefuStartConversationRequest.f68089h = mx0.f0.a(openIMKefuStartConversationRequest.f68087f);
            ((ox0.y1) zVar).da(openIMKefuStartConversationRequest);
        }
    }

    public final ImageView i() {
        Object value = ((oh5.n) this.f393113y).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final View j() {
        View viewFindViewById = A().findViewById(R.id.flc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public final View k() {
        View viewFindViewById = A().findViewById(R.id.dtw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public final View l() {
        View viewFindViewById = A().findViewById(R.id.t2h);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public final ImageView m() {
        View viewFindViewById = l().findViewById(R.id.t2i);
        ImageView imageView = (ImageView) viewFindViewById;
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(imageView);
        fVar.j(imageView, 20.0f, 20.0f);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        return (ImageView) viewFindViewById;
    }

    public final TextView n() {
        View viewFindViewById = l().findViewById(R.id.t2j);
        TextView textView = (TextView) viewFindViewById;
        kotlin.jvm.internal.o.d(textView);
        textView.setTextSize(1, ((12.0f * 1.0f) * js4.e.g()) / 400);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        return (TextView) viewFindViewById;
    }

    public final View o() {
        View viewFindViewById = A().findViewById(R.id.flm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0527  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.u5.onClick(android.view.View):void");
    }

    public final View p() {
        return this.f393095d.v() ? this.f393103o : this.f393102n;
    }

    public final View q() {
        View viewFindViewById = A().findViewById(R.id.flr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public final TextView r() {
        View viewFindViewById = A().findViewById(R.id.s3q);
        TextView textView = (TextView) viewFindViewById;
        kotlin.jvm.internal.o.d(textView);
        textView.setTextSize(1, ((12.0f * 1.0f) * js4.e.g()) / 400);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        return (TextView) viewFindViewById;
    }

    public final View s() {
        View viewFindViewById = A().findViewById(R.id.rnb);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.rne);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setTextSize(1, ((12.0f * 1.0f) * js4.e.g()) / 400);
        return viewFindViewById;
    }

    public final View t() {
        View viewFindViewById = A().findViewById(R.id.flw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public final WeImageView u() {
        View viewFindViewById = t().findViewById(R.id.flx);
        WeImageView weImageView = (WeImageView) viewFindViewById;
        h12.f fVar = h12.f.f257991a;
        kotlin.jvm.internal.o.d(weImageView);
        fVar.j(weImageView, 20.0f, 20.0f);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        return (WeImageView) viewFindViewById;
    }

    public final TextView v() {
        View viewFindViewById = t().findViewById(R.id.fly);
        TextView textView = (TextView) viewFindViewById;
        kotlin.jvm.internal.o.d(textView);
        textView.setTextSize(1, ((12.0f * 1.0f) * js4.e.g()) / 400);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        return (TextView) viewFindViewById;
    }

    public final View w() {
        Object value = this.f393109u.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final ImageView x() {
        Object value = ((oh5.n) this.f393108t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView y() {
        View viewFindViewById = this.f393100i.findViewById(R.id.s5x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final View z() {
        Object value = this.f393106r.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
