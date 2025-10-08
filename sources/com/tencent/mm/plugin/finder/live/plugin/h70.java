package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.ji1;

/* loaded from: classes3.dex */
public final class h70 {

    /* renamed from: a */
    public final ViewGroup f106821a;

    /* renamed from: b */
    public final i f106822b;

    /* renamed from: c */
    public final RelativeLayout f106823c;

    /* renamed from: d */
    public final RelativeLayout f106824d;

    /* renamed from: e */
    public final TextureView f106825e;

    /* renamed from: f */
    public final View f106826f;

    /* renamed from: g */
    public final FinderLiveFloatContainer f106827g;

    /* renamed from: h */
    public final int f106828h;

    /* renamed from: i */
    public String f106829i;

    /* renamed from: j */
    public String f106830j;

    /* renamed from: k */
    public String f106831k;

    /* renamed from: l */
    public final int f106832l;

    /* renamed from: m */
    public int f106833m;

    /* renamed from: n */
    public final LinkedHashMap f106834n;

    public h70(ViewGroup root, i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f106821a = root;
        this.f106822b = basePlugin;
        View viewFindViewById = root.findViewById(R.id.ex2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f106823c = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.ex1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f106824d = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.ex0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f106825e = (TextureView) viewFindViewById3;
        this.f106826f = root.getRootView().findViewById(R.id.ejw);
        View viewFindViewById4 = root.findViewById(R.id.ex4);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        FinderLiveFloatContainer finderLiveFloatContainer = (FinderLiveFloatContainer) viewFindViewById4;
        this.f106827g = finderLiveFloatContainer;
        this.f106832l = com.tencent.mm.ui.lk.a(root.getContext(), 16);
        int iE = e();
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f106828h = k4Var.Z1(context) ? com.tencent.mm.ui.lk.a(root.getContext(), 8) : (int) ((com.tencent.mm.ui.nk.b(root.getContext()).x - iE) - com.tencent.mm.ui.lk.a(root.getContext(), 16));
        finderLiveFloatContainer.setTranslationX(0.0f);
        finderLiveFloatContainer.setRadius(is4.a.b(root.getContext(), 8));
        finderLiveFloatContainer.setOnTouchCallback(new z60(this));
        finderLiveFloatContainer.setOnAnimCallback(new a70(this));
        this.f106834n = new LinkedHashMap();
    }

    public final void a(View view) {
        Size size;
        vh0.p pVar;
        vh0.p pVar2;
        ViewGroup viewGroup = this.f106821a;
        viewGroup.setVisibility(0);
        int iA = com.tencent.mm.ui.lk.a(viewGroup.getContext(), 160);
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zZ1 = k4Var.Z1(context);
        FinderLiveFloatContainer finderLiveFloatContainer = this.f106827g;
        int i16 = this.f106828h;
        if (zZ1) {
            iA = (com.tencent.mm.ui.nk.b(viewGroup.getContext()).y - finderLiveFloatContainer.getHeight()) / 2;
            ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = iA;
                marginLayoutParams.setMarginEnd(i16);
            }
            int iH = com.tencent.mm.ui.nk.h(viewGroup.getContext());
            finderLiveFloatContainer.f109524u = iH;
            finderLiveFloatContainer.f109525v = iH;
            finderLiveFloatContainer.f109526w = i16;
            finderLiveFloatContainer.f109527x = i16;
        } else {
            ViewGroup.LayoutParams layoutParams2 = finderLiveFloatContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = iA;
                marginLayoutParams2.setMarginEnd(i16);
            }
            int iC = c();
            finderLiveFloatContainer.f109524u = iA;
            finderLiveFloatContainer.f109525v = iC;
            int i17 = this.f106832l;
            finderLiveFloatContainer.f109526w = i17;
            finderLiveFloatContainer.f109527x = i17;
        }
        ViewGroup.LayoutParams layoutParams3 = finderLiveFloatContainer.getLayoutParams();
        if (layoutParams3 != null) {
            size = new Size(layoutParams3.width, layoutParams3.height);
        } else {
            oh5.g gVar = ei0.i1.f221423p;
            size = new Size(((Number) ((oh5.n) ei0.i1.f221423p).getValue()).intValue(), ((Number) ((oh5.n) ei0.i1.f221424q).getValue()).intValue());
        }
        ei0.v0 v0VarD = d();
        if (v0VarD != null) {
            v0VarD.F0(true, this.f106825e, size, view);
        }
        h();
        ei0.v0 v0VarD2 = d();
        if ((v0VarD2 == null || (pVar2 = v0VarD2.D) == null || !pVar2.e()) ? false : true) {
            b();
        } else {
            finderLiveFloatContainer.setVisibility(0);
            finderLiveFloatContainer.post(new b70(this));
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        if (h4Var.f433950f0 == 0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.f433950f0 = System.currentTimeMillis();
            lf0.g gVar2 = new lf0.g();
            yc2.r2[] r2VarArr = yc2.r2.f434482d;
            gVar2.s("type", 3);
            String str = this.f106831k;
            if (str == null) {
                str = "other";
            }
            gVar2.s("result", str);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.H, gVar2.toString(), null, 4, null);
        }
        if (k4Var.B1()) {
            aj0.c cVar = this.f106822b.f106920g;
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) cVar;
            ei0.v0 v0VarD3 = d();
            lf0.g gVar3 = v0VarD3 != null ? ((th0.q) v0VarD3).I1 : null;
            ei0.v0 v0VarD4 = d();
            JSONObject jSONObjectH = v0VarD4 != null ? v0VarD4.H() : null;
            ei0.v0 v0VarD5 = d();
            com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(k0Var, gVar3, jSONObjectH, v0VarD5 != null ? ((th0.q) v0VarD5).S0() : null, false, null, 24, null);
        }
        StringBuilder sb6 = new StringBuilder("startScreenShare isAudioMode:");
        ei0.v0 v0VarD6 = d();
        sb6.append((v0VarD6 == null || (pVar = v0VarD6.D) == null) ? null : Boolean.valueOf(pVar.e()));
        sb6.append(" topBoundary:");
        sb6.append(iA);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", sb6.toString(), null);
    }

    public final void b() {
        zd2.v0 v0Var;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObject finderObject2;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        String string = (v0Var2 == null || (finderObject2 = v0Var2.f444180m) == null || (objectDesc2 = finderObject2.getObjectDesc()) == null || (liveDesc = objectDesc2.getLiveDesc()) == null) ? null : liveDesc.getString(0);
        if ((string == null || string.length() == 0) && ((v0Var = (zd2.v0) ncVar.i(zd2.v0.class)) == null || (finderObject = v0Var.f444180m) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null || (string = finderMedia.getUrl()) == null)) {
            string = "";
        }
        this.f106827g.setVisibility(8);
        StringBuilder sb6 = new StringBuilder("liveCoverUrl:");
        sb6.append(string);
        sb6.append(", liveData.audioModeHolderBm:");
        zd2.v0 v0Var3 = (zd2.v0) ncVar.i(zd2.v0.class);
        sb6.append(v0Var3 != null ? v0Var3.A4 : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", sb6.toString(), null);
    }

    public final int c() {
        ViewGroup viewGroup = this.f106821a;
        int iA = com.tencent.mm.ui.lk.a(viewGroup.getContext(), 90) + com.tencent.mm.ui.nk.c(viewGroup.getContext());
        vf vfVar = (vf) this.f106822b.W0(vf.class);
        return iA + (vfVar != null ? vfVar.f108695w.getF109754g() : 0);
    }

    public final ei0.v0 d() {
        return qb2.nc.f334681a.e();
    }

    public final int e() {
        ViewGroup.LayoutParams layoutParams = this.f106827g.getLayoutParams();
        if (layoutParams != null) {
            Integer numValueOf = Integer.valueOf(layoutParams.width);
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return com.tencent.mm.ui.lk.a(this.f106821a.getContext(), 72);
    }

    public final void f(boolean z16) {
        int i16;
        boolean z17;
        wm0.o oVar;
        vh0.f fVar;
        vh0.f fVar2;
        vh0.p pVar;
        ei0.v0 v0VarD = d();
        if ((v0VarD == null || (pVar = v0VarD.D) == null || !pVar.f381735i) ? false : true) {
            if (z16) {
                b();
                return;
            }
            FinderLiveFloatContainer finderLiveFloatContainer = this.f106827g;
            finderLiveFloatContainer.setVisibility(0);
            finderLiveFloatContainer.post(new b70(this));
            ei0.v0 v0VarD2 = d();
            if (v0VarD2 != null) {
                qb2.nc ncVar = qb2.nc.f334681a;
                zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var != null && v0Var.E4()) {
                    th0.q qVarE = ncVar.e();
                    i16 = qVarE != null && !qVarE.U() ? 3 : 1;
                } else {
                    i16 = 0;
                }
                vh0.i iVar = v0VarD2.C;
                if (iVar == null || (fVar2 = iVar.f381706d) == null) {
                    z17 = !(v0VarD2.f221509w != null && !wm0.c.f393528h);
                } else {
                    z17 = fVar2.f381677b;
                }
                v0VarD2.T(z17);
                vh0.i iVar2 = v0VarD2.C;
                boolean z18 = (iVar2 == null || (fVar = iVar2.f381706d) == null || !fVar.f381678c) ? false : true;
                ri0.j0 j0Var = v0VarD2.f221499r;
                if (z18 && (oVar = v0VarD2.f221507v) != null) {
                    oVar.i(j0Var.getFrameDataCallback());
                }
                gi0.c cVar = gi0.b.f247236a;
                cVar.a().getClass();
                cVar.d().getClass();
                ii0.b bVarB = cVar.b();
                wm0.o oVar2 = v0VarD2.f221507v;
                bVarB.f270147a = oVar2 != null ? oVar2.f() : 0;
                j0Var.getClass();
                j0Var.t(new ri0.t(j0Var));
                j0Var.m(null);
                j0Var.l(new ei0.p(v0VarD2, i16));
            }
            h();
        }
    }

    public final void g(int i16, LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        this.f106833m = i16;
        LinkedHashMap linkedHashMap = this.f106834n;
        linkedHashMap.clear();
        linkedHashMap.putAll(micUserMap);
        this.f106827g.getViewTreeObserver().addOnPreDrawListener(new f70(this, i16, micUserMap));
    }

    public final void h() {
        TextureView textureView = this.f106825e;
        ViewParent parent = textureView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(textureView);
        }
        if (viewGroup != null) {
            viewGroup.addView(textureView);
        }
        LinkedHashMap linkedHashMap = this.f106834n;
        if (!linkedHashMap.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(linkedHashMap);
            g(this.f106833m, linkedHashMap2);
        }
    }

    public final void i() {
        lf0.g gVar = new lf0.g();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        long j16 = (jCurrentTimeMillis - h4Var.f433950f0) / 1000;
        yc2.r2[] r2VarArr = yc2.r2.f434482d;
        gVar.s("type", 4);
        gVar.s("result", Long.valueOf(j16));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.H, gVar.toString(), null, 4, null);
        lf0.d dVar = new lf0.d();
        dVar.e("type", this.f106831k);
        dVar.e("time", Long.valueOf(j16));
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        h4Var.f433952g0.q(dVar);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        h4Var.f433950f0 = 0L;
    }

    public final void j() {
        ei0.v0 v0VarD;
        Point pointA;
        Point pointA2;
        Point pointA3;
        StringBuilder sb6 = new StringBuilder("restoreScreenShare floatPosition:");
        ei0.v0 v0VarD2 = d();
        sb6.append(v0VarD2 != null ? v0VarD2.O().a() : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", sb6.toString(), null);
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f106821a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (k4Var.Z1(context) || (v0VarD = d()) == null || (pointA = v0VarD.O().a()) == null) {
            return;
        }
        if (pointA.x == 0 && pointA.y == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f106827g.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            ei0.v0 v0VarD3 = d();
            int i16 = 0;
            marginLayoutParams.setMarginEnd((v0VarD3 == null || (pointA3 = v0VarD3.O().a()) == null) ? 0 : pointA3.x);
            ei0.v0 v0VarD4 = d();
            if (v0VarD4 != null && (pointA2 = v0VarD4.O().a()) != null) {
                i16 = pointA2.y;
            }
            marginLayoutParams.topMargin = i16;
        }
    }

    public final void k(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f106831k = "public_word";
        yb0.n2 n2Var = (yb0.n2) bv4.n0.c(yb0.n2.class);
        Context context = this.f106821a.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.plugin.webview.ui.tools.widget.y1 y1VarAa = ((xb0.a) n2Var).aa((Activity) context, url, null, new com.tencent.mm.plugin.webview.ui.tools.widget.e0(0.0f, null, false, 0, null, true, null, null, null, false, 991, null));
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var != null) {
            v0Var.f444153g5 = url;
        }
        com.tencent.mm.plugin.webview.ui.tools.widget.y1.t6(y1VarAa, null, 1, null);
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new g70(((com.tencent.mm.plugin.webview.ui.tools.widget.n4) y1VarAa).f177285i, this, y1VarAa));
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(int r18) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.h70.l(int):void");
    }
}
