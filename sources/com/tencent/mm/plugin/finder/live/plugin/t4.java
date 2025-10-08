package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.du0;
import wq4.iz3;
import wq4.k52;
import wq4.kr2;
import wq4.ux3;

/* loaded from: classes3.dex */
public final class t4 extends i implements View.OnClickListener {
    public final View A;
    public final ViewGroup B;
    public final View C;
    public final View D;
    public final RelativeLayout E;
    public final RelativeLayout F;
    public final ViewGroup G;
    public final View H;
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public final View f108353J;
    public final View K;
    public final View L;
    public final View M;
    public final View N;
    public final View P;
    public final TextView Q;
    public final View R;
    public final TextView S;
    public final View T;
    public final ViewGroup U;
    public final View V;
    public final View W;
    public final View X;
    public View Y;
    public View Z;

    /* renamed from: l1, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.p9 f108354l1;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108355p;

    /* renamed from: p0, reason: collision with root package name */
    public final int f108356p0;

    /* renamed from: p1, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.id f108357p1;

    /* renamed from: q, reason: collision with root package name */
    public int f108358q;

    /* renamed from: q1, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.qv f108359q1;

    /* renamed from: r, reason: collision with root package name */
    public final ViewGroup f108360r;

    /* renamed from: r1, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.r8 f108361r1;

    /* renamed from: s, reason: collision with root package name */
    public final ViewGroup f108362s;

    /* renamed from: s1, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.fa f108363s1;

    /* renamed from: t, reason: collision with root package name */
    public final View f108364t;

    /* renamed from: t1, reason: collision with root package name */
    public final int f108365t1;

    /* renamed from: u, reason: collision with root package name */
    public final View f108366u;

    /* renamed from: u1, reason: collision with root package name */
    public int f108367u1;

    /* renamed from: v, reason: collision with root package name */
    public final RelativeLayout f108368v;

    /* renamed from: v1, reason: collision with root package name */
    public Map f108369v1;

    /* renamed from: w, reason: collision with root package name */
    public final ViewGroup f108370w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f108371x;

    /* renamed from: x0, reason: collision with root package name */
    public final int f108372x0;

    /* renamed from: y, reason: collision with root package name */
    public final WeImageView f108373y;

    /* renamed from: y0, reason: collision with root package name */
    public final int f108374y0;

    /* renamed from: z, reason: collision with root package name */
    public final View f108375z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t4(android.view.ViewGroup r27, aj0.c r28) {
        /*
            Method dump skipped, instructions count: 971
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.t4.<init>(android.view.ViewGroup, aj0.c):void");
    }

    public static final void s1(t4 t4Var) {
        vh0.p pVarC;
        com.tencent.mm.plugin.finder.live.widget.u3 u3Var;
        du0 du0Var;
        t4Var.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434336y0, t4Var.f108369v1, null, null, null, null, false, 124, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "clickAudioMode showScene:" + t4Var.f108358q, null);
        p62.a2.f324612a.a(((zd2.v0) t4Var.P0(zd2.v0.class)).Y3() ? 2 : 1);
        int i16 = t4Var.f108358q;
        ViewGroup viewGroup = t4Var.f3734d;
        if (i16 == 0) {
            if (((zd2.v0) t4Var.P0(zd2.v0.class)).Y3()) {
                tw4.u7.h(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dwj));
                ((zd2.v0) t4Var.P0(zd2.v0.class)).z5(0);
                t4Var.J1();
                com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) t4Var.T0(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
                if (w4Var != null) {
                    w4Var.X3();
                }
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                pp2.qa.wf(qaVar, 20L, "2", null, 4, null);
            } else {
                tw4.u7.h(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dwj));
                ((zd2.v0) t4Var.P0(zd2.v0.class)).z5(1);
                t4Var.z1(true);
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                pp2.qa qaVar2 = (pp2.qa) mVarC3;
                yc2.a1 a1Var2 = yc2.a1.f433727e;
                pp2.qa.wf(qaVar2, 20L, "1", null, 4, null);
            }
            androidx.lifecycle.c1 c1VarP0 = t4Var.P0(zd2.v0.class);
            b32.s1 s1Var = ((zd2.v0) t4Var.P0(zd2.v0.class)).B4;
            if (s1Var != null) {
                zd2.v0 v0Var = (zd2.v0) c1VarP0;
                if (v0Var.Y3()) {
                    int i17 = (int) s1Var.field_liveAnchorStatusFlag;
                    Pattern pattern = ah0.v.f3296a;
                    s1Var.field_liveAnchorStatusFlag = i17 | 256;
                } else {
                    int i18 = (int) s1Var.field_liveAnchorStatusFlag;
                    Pattern pattern2 = ah0.v.f3296a;
                    s1Var.field_liveAnchorStatusFlag = i18 & (-257);
                }
                b32.h.f11556a.o(s1Var);
                q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                int i19 = (int) ((bVarV2 == null || (du0Var = bVarV2.field_liveInfo) == null) ? 0L : du0Var.getLong(0));
                v0Var.Y6(v0Var.Y3() ? i19 | 256 : i19 & (-257));
            }
        } else if (((zd2.v0) t4Var.P0(zd2.v0.class)).Y3()) {
            t4Var.J1();
            ((zd2.v0) t4Var.P0(zd2.v0.class)).z5(0);
            s3 s3Var = (s3) t4Var.W0(s3.class);
            if (s3Var != null && (u3Var = s3Var.B) != null) {
                y62.u4.f431880n.b(u3Var.f113263f.S0());
            }
            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC4, yc2.i4.B, "2", null, 4, null);
        } else {
            tw4.u7.h(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dwj));
            ((zd2.v0) t4Var.P0(zd2.v0.class)).z5(1);
            t4Var.z1(true);
            bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC5, yc2.i4.B, "1", null, 4, null);
            sh0.f fVarA1 = t4Var.A1();
            if ((fVarA1 == null || (pVarC = ((sh0.t) fVarA1).c()) == null || !pVarC.f381735i) ? false : true) {
                lf0.g gVar = new lf0.g();
                yc2.r2[] r2VarArr = yc2.r2.f434482d;
                gVar.s("type", 5);
                bv4.m mVarC6 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC6, yc2.i4.H, gVar.toString(), null, 4, null);
            }
        }
        t4Var.w1();
        Object context = viewGroup.getContext();
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        View view = t4Var.Y;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "clickAudioMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "clickAudioMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (((zd2.v0) t4Var.P0(zd2.v0.class)).Y3()) {
            if (t4Var.H1()) {
                xc2.e eVar = xc2.e.f422337a;
                xc2.e.l(eVar, yVar, "anchorlive.bottom.audiosetting", view, null, null, 24, null);
                eVar.o(yVar, "anchorlive.bottom.videosetting", true);
                return;
            } else {
                xc2.e eVar2 = xc2.e.f422337a;
                xc2.e.l(eVar2, yVar, "startlive.bottom.audiosetting", view, null, null, 24, null);
                eVar2.o(yVar, "startlive.bottom.videosetting", true);
                return;
            }
        }
        if (t4Var.H1()) {
            xc2.e eVar3 = xc2.e.f422337a;
            xc2.e.l(eVar3, yVar, "anchorlive.bottom.videosetting", view, null, null, 24, null);
            eVar3.o(yVar, "anchorlive.bottom.audiosetting", true);
        } else {
            xc2.e eVar4 = xc2.e.f422337a;
            xc2.e.l(eVar4, yVar, "startlive.bottom.videosetting", view, null, null, 24, null);
            eVar4.o(yVar, "startlive.bottom.audiosetting", true);
        }
    }

    public static final void t1(t4 t4Var, boolean z16) {
        aj0.c cVar = t4Var.f108355p;
        if (z16) {
            if (t4Var.f108358q == 0) {
                aj0.c.e(cVar, aj0.b.Z3, null, 2, null);
                return;
            }
            ((zd2.v0) t4Var.P0(zd2.v0.class)).D1 = false;
            aj0.b bVar = aj0.b.S2;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) t4Var.P0(zd2.v0.class)).D1);
            cVar.statusChange(bVar, bundle);
            return;
        }
        if (t4Var.f108358q != 0) {
            ((zd2.v0) t4Var.P0(zd2.v0.class)).D1 = true;
            aj0.b bVar2 = aj0.b.S2;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) t4Var.P0(zd2.v0.class)).D1);
            cVar.statusChange(bVar2, bundle2);
            return;
        }
        Context context = t4Var.f3734d.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            d05.z zVar = d05.z.f207384a;
            ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).B = ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).f111024d;
            ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).D3();
        }
    }

    public static final void x1(t4 t4Var, String str) {
        if (((zd2.v0) t4Var.P0(zd2.v0.class)).P) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.A1, str, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 39L, str, null, 4, null);
        }
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        c72.x xVar;
        Uri data;
        Uri data2;
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel;
        String str;
        String str2;
        int i18 = this.f108372x0;
        ViewGroup viewGroup = this.f3734d;
        int i19 = 1;
        if (i16 != i18) {
            if (i16 == this.f108374y0) {
                String path = (intent == null || (data2 = intent.getData()) == null) ? null : data2.getPath();
                if (com.tencent.mm.sdk.platformtools.x8.K0((intent == null || (data = intent.getData()) == null) ? null : data.getPath())) {
                    j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                    String str3 = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                    ((i70.e) oVar).getClass();
                    path = com.tencent.mm.pluginsdk.ui.tools.g7.b((Activity) context, intent, str3);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "filePath[" + path + "] " + intent, null);
                if (path != null && path.length() != 0) {
                    i19 = 0;
                }
                if (i19 != 0 || (xVar = (c72.x) T0(c72.x.class)) == null) {
                    return;
                }
                xVar.l4(2, path);
                return;
            }
            return;
        }
        if (intent == null || (captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO")) == null) {
            return;
        }
        Boolean bool = captureDataManager$CaptureVideoNormalModel.f146450h;
        kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
        if (bool.booleanValue()) {
            str2 = captureDataManager$CaptureVideoNormalModel.f146448f;
            kotlin.jvm.internal.o.f(str2, "getThumbPath(...)");
            str = "";
        } else {
            str = captureDataManager$CaptureVideoNormalModel.f146447e;
            kotlin.jvm.internal.o.f(str, "getVideoPath(...)");
            str2 = captureDataManager$CaptureVideoNormalModel.f146448f;
            kotlin.jvm.internal.o.f(str2, "getThumbPath(...)");
        }
        iz3 iz3Var = new iz3();
        kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
        if (bool.booleanValue()) {
            iz3Var.set(0, str2);
            i19 = 0;
        } else {
            iz3Var.set(0, null);
            wq4.kc0 kc0Var = new wq4.kc0();
            kc0Var.set(0, str);
            kc0Var.set(1, str2);
            iz3Var.set(1, kc0Var);
        }
        iz3Var.set(2, Integer.valueOf(i19));
        md2.k4 k4Var = md2.k4.f304092a;
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        k4Var.o3(context2, S0(), iz3Var);
    }

    public final sh0.f A1() {
        qb2.nc ncVar = qb2.nc.f334681a;
        ei0.v0 v0Var = qb2.nc.f334685c;
        if (v0Var != null) {
            return v0Var.f221503t;
        }
        return null;
    }

    @Override // aj0.a
    public boolean B0() {
        switch (this.f108367u1) {
            case 0:
            default:
                return false;
            case 1:
                G1(false);
                break;
            case 2:
                G1(true);
                break;
            case 3:
                G1(true);
                break;
            case 4:
                G1(true);
                break;
            case 5:
                G1(true);
                break;
            case 6:
                G1(true);
                break;
        }
        return true;
    }

    public final String B1() {
        return H1() ? "anchorlive.bottom.videosetting.gesture" : "startlive.bottom.videosetting.gesture";
    }

    public final String C1() {
        return H1() ? "anchorlive.bottom.videosetting.mirror" : "startlive.bottom.videosetting.mirror";
    }

    public final String D1() {
        return H1() ? "anchorlive.bottom.audiosetting.background" : "startlive.bottom.audiosetting.background";
    }

    public final String E1() {
        return H1() ? "anchorlive.bottom.videosetting.switchcam" : "startlive.bottom.videosetting.switchcam";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F1() {
        /*
            r3 = this;
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r3.P0(r0)
            zd2.v0 r1 = (zd2.v0) r1
            boolean r1 = r1.D3
            if (r1 == 0) goto L1f
            xc2.e r1 = xc2.e.f422337a
            boolean r2 = r3.H1()
            if (r2 == 0) goto L17
            java.lang.String r2 = "anchorlive.bottom.videosetting.filter"
            goto L19
        L17:
            java.lang.String r2 = "startlive.bottom.videosetting.filter"
        L19:
            boolean r1 = r1.h(r2)
            if (r1 != 0) goto L88
        L1f:
            androidx.lifecycle.c1 r0 = r3.P0(r0)
            zd2.v0 r0 = (zd2.v0) r0
            boolean r0 = r0.C3
            if (r0 == 0) goto L3c
            xc2.e r0 = xc2.e.f422337a
            boolean r1 = r3.H1()
            if (r1 == 0) goto L34
            java.lang.String r1 = "anchorlive.bottom.videosetting.beauty"
            goto L36
        L34:
            java.lang.String r1 = "startlive.bottom.videosetting.beauty"
        L36:
            boolean r0 = r0.h(r1)
            if (r0 != 0) goto L88
        L3c:
            y62.f4 r0 = y62.u4.f431880n
            tb2.e r1 = r3.S0()
            boolean r0 = r0.a(r1)
            if (r0 == 0) goto L54
            xc2.e r0 = xc2.e.f422337a
            java.lang.String r1 = r3.B1()
            boolean r0 = r0.h(r1)
            if (r0 != 0) goto L88
        L54:
            xc2.e r0 = xc2.e.f422337a
            boolean r1 = r3.H1()
            if (r1 == 0) goto L5f
            java.lang.String r1 = "anchorlive.bottom.videosetting.makeup"
            goto L61
        L5f:
            java.lang.String r1 = "startlive.bottom.videosetting.makeup"
        L61:
            boolean r1 = r0.h(r1)
            if (r1 != 0) goto L88
            java.lang.String r1 = r3.C1()
            boolean r1 = r0.h(r1)
            if (r1 != 0) goto L88
            java.lang.String r1 = r3.E1()
            boolean r1 = r0.h(r1)
            if (r1 != 0) goto L88
            java.lang.String r1 = r3.D1()
            boolean r0 = r0.h(r1)
            if (r0 == 0) goto L86
            goto L88
        L86:
            r0 = 0
            goto L89
        L88:
            r0 = 1
        L89:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.t4.F1():boolean");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final void G1(boolean z16) {
        ah0.v.V(new r4(this, z16));
    }

    public final boolean H1() {
        vh0.p pVarC;
        sh0.f fVarA1 = A1();
        return (fVarA1 == null || (pVarC = ((sh0.t) fVarA1).c()) == null || !pVarC.h()) ? false : true;
    }

    public final void I1(View view, yc2.r1 r1Var, String str) throws JSONException {
        if (view.getVisibility() == 0) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, r1Var, this.f108369v1, null, null, null, null, false, 124, null);
        }
        if (!view.isShown() || str == null) {
            return;
        }
        xc2.e.f422337a.j(str, false);
    }

    @Override // aj0.a
    public void J0() {
        k52 k52Var;
        androidx.lifecycle.j0 j0VarL4 = ((zd2.v0) P0(zd2.v0.class)).L4();
        if (!(j0VarL4 != null ? kotlin.jvm.internal.o.b(j0VarL4.getValue(), Boolean.TRUE) : false)) {
            xc2.e eVar = xc2.e.f422337a;
            if (eVar.h("anchor_live_skin_seg")) {
                xc2.e.b(eVar, "anchor_live_skin_seg", false, false, 6, null);
                return;
            }
            return;
        }
        kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) P0(zd2.z0.class)).f444366m;
        if ((i2Var == null || (k52Var = (k52) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null || k52Var.getInteger(0) != 2) ? false : true) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SKIN_SEG_RED_SHOWN_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objM).booleanValue()) {
                return;
            }
            v1(true);
            v1(false);
        }
    }

    public final void J1() {
        vh0.p pVarC;
        vh0.p pVarC2;
        zd2.v0 v0Var = (zd2.v0) P0(zd2.v0.class);
        int i16 = ((zd2.v0) P0(zd2.v0.class)).f444195p;
        Pattern pattern = ah0.v.f3296a;
        v0Var.n5(i16 & (-257));
        ld2.g2.f297647a.f("openCamera", ((zd2.v0) P0(zd2.v0.class)).f444195p);
        int i17 = this.f108358q;
        aj0.c cVar = this.f108355p;
        boolean z16 = false;
        if (i17 == 1) {
            qb2.dd ddVarV0 = V0();
            if (ddVarV0 != null) {
                qb2.dd.a(ddVarV0, ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) P0(zd2.x0.class)).f444313m, ((zd2.v0) P0(zd2.v0.class)).f444195p, 256L, 0, null, 48, null);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false);
            cVar.statusChange(aj0.b.U3, bundle);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false);
        sh0.f fVarA1 = A1();
        if (fVarA1 != null && (pVarC2 = ((sh0.t) fVarA1).c()) != null) {
            z16 = pVarC2.f381735i;
        }
        bundle2.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", z16);
        cVar.statusChange(aj0.b.T3, bundle2);
        sh0.f fVarA12 = A1();
        if (fVarA12 == null || (pVarC = ((sh0.t) fVarA12).c()) == null) {
            return;
        }
        pVarC.m();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 27) {
            com.tencent.mm.plugin.finder.live.widget.id idVar = this.f108357p1;
            idVar.getClass();
            ux3 ux3Var = com.tencent.mm.plugin.finder.live.widget.id.f112078i;
            idVar.c(new com.tencent.mm.plugin.finder.live.widget.gd(ux3Var, ""));
            qb2.nc ncVar = qb2.nc.f334681a;
            qb2.nc.f334707s = 0L;
            ncVar.b0(new com.tencent.mm.plugin.finder.live.widget.gd(ux3Var, ""));
            com.tencent.mm.plugin.finder.live.widget.qv qvVar = this.f108359q1;
            qvVar.getClass();
            ux3 ux3Var2 = com.tencent.mm.plugin.finder.live.widget.qv.f112959i;
            qvVar.c(new com.tencent.mm.plugin.finder.live.widget.ov(ux3Var2, ""));
            qb2.nc.f334708t = 0L;
            ncVar.e0(new com.tencent.mm.plugin.finder.live.widget.ov(ux3Var2, ""));
            return;
        }
        if (iOrdinal != 136) {
            if (iOrdinal != 137) {
                return;
            }
            G1(false);
            return;
        }
        this.f108358q = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_CAMERA_OPT_SCENE", 0) : 0;
        StringBuilder sb6 = new StringBuilder("checkCameraOptionEnable business(LiveCommonSlice::class.java).exptFilterEnable:");
        sb6.append(((zd2.v0) P0(zd2.v0.class)).D3);
        sb6.append(" business(LiveCommonSlice::class.java).exptBeautyEnable:");
        sb6.append(((zd2.v0) P0(zd2.v0.class)).C3);
        sb6.append(" audioModeEnableBySwitchFlag:");
        md2.k4 k4Var = md2.k4.f304092a;
        b32.s1 s1Var = ((zd2.v0) P0(zd2.v0.class)).B4;
        sb6.append(ah0.v.y((int) (s1Var != null ? s1Var.field_liveSwitchFlag : 0L), 8));
        sb6.append(" audioModeEnableByExpt:");
        sb6.append(k4Var.k());
        sb6.append(" business(LiveCommonSlice::class.java).enableAudioMode():");
        sb6.append(((zd2.v0) P0(zd2.v0.class)).Y3());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", sb6.toString(), null);
        boolean z16 = ((zd2.v0) P0(zd2.v0.class)).D3;
        ViewGroup viewGroup = this.U;
        if (!z16) {
            viewGroup.removeView(this.B);
        }
        if (!((zd2.v0) P0(zd2.v0.class)).C3) {
            viewGroup.removeView(this.G);
        }
        if (((zd2.v0) P0(zd2.v0.class)).E4()) {
            View view = this.R;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkCameraOptionEnable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkCameraOptionEnable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.R;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkCameraOptionEnable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkCameraOptionEnable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        b32.s1 s1Var2 = ((zd2.v0) P0(zd2.v0.class)).B4;
        if (!ah0.v.y((int) (s1Var2 != null ? s1Var2.field_liveSwitchFlag : 0L), 8) || !k4Var.k() || !k4Var.B1()) {
            viewGroup.removeView(this.R);
        }
        if (!y62.u4.f431880n.a(S0())) {
            viewGroup.removeView(this.L);
        }
        i92.c cVar = i92.c.f268578a;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(i92.c.f268579b);
        if (arrayList3.isEmpty()) {
            viewGroup.removeView(this.E);
        }
        j92.c cVar2 = j92.c.f278649a;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(j92.c.f278650b);
        if (arrayList4.isEmpty()) {
            viewGroup.removeView(this.F);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "checkAudioMode audioModeEnable:" + ((zd2.v0) P0(zd2.v0.class)).Y3(), null);
        TextView titleTv = this.Q;
        kotlin.jvm.internal.o.f(titleTv, "titleTv");
        com.tencent.mm.ui.sj.a(titleTv);
        boolean zY3 = ((zd2.v0) P0(zd2.v0.class)).Y3();
        TextView textView = this.S;
        ViewGroup viewGroup2 = this.f3734d;
        if (zY3) {
            View view3 = this.T;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAudioMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAudioMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setVisibility(8);
            titleTv.setText(viewGroup2.getContext().getString(R.string.eix));
            textView.setText(viewGroup2.getContext().getString(R.string.d8k));
        } else {
            View view4 = this.T;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAudioMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAudioMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setVisibility(0);
            titleTv.setText(viewGroup2.getContext().getString(R.string.d86));
            textView.setText(viewGroup2.getContext().getString(R.string.d8l));
        }
        if (this.f108358q == 0) {
            this.f108369v1 = ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e);
            ah0.v.V(new s4(this));
            return;
        }
        this.f108369v1 = ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f);
        ah0.v.V(new s4(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 0);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434020t, jSONObject.toString(), null, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f108354l1.h();
        com.tencent.mm.plugin.finder.live.widget.id idVar = this.f108357p1;
        kotlinx.coroutines.x0 x0Var = idVar.f112080b;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        idVar.f112080b = null;
        com.tencent.mm.plugin.finder.live.widget.qv qvVar = this.f108359q1;
        kotlinx.coroutines.x0 x0Var2 = qvVar.f112961b;
        if (x0Var2 != null) {
            kotlinx.coroutines.y0.c(x0Var2, null);
        }
        qvVar.f112961b = null;
        this.f108363s1.e();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() throws Resources.NotFoundException {
        vh0.p pVar;
        if (((zd2.x0) P0(zd2.x0.class)).S3()) {
            ((zd2.v0) P0(zd2.v0.class)).z5(1);
            ei0.v0 v0VarY0 = Y0();
            if (v0VarY0 != null && (pVar = v0VarY0.D) != null) {
                pVar.l();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "onStartLive voice room close camera", null);
            z1(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        LinkedList linkedList;
        vh0.f fVar;
        vh0.f fVar2;
        vh0.f fVar3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.eta) {
            y1();
        } else {
            boolean z16 = false;
            ViewGroup viewGroup = this.f3734d;
            if (numValueOf != null && numValueOf.intValue() == R.id.et5) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Y, this.f108369v1, null, null, null, null, false, 124, null);
                vh0.i iVar = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                if ((iVar == null || (fVar3 = iVar.f381706d) == null || !fVar3.f381677b) ? false : true) {
                    vh0.i iVar2 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                    if (iVar2 != null && (fVar2 = iVar2.f381706d) != null && fVar2.f381680e) {
                        z16 = true;
                    }
                    WeImageView weImageView = this.f108373y;
                    if (z16) {
                        weImageView.animate().rotationY(180.0f).setDuration(200L).start();
                    } else {
                        weImageView.animate().rotationY(0.0f).setDuration(200L).start();
                    }
                    vh0.i iVar3 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                    vh0.f fVar4 = iVar3 != null ? iVar3.f381706d : null;
                    if (fVar4 != null) {
                        vh0.i iVar4 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                        fVar4.f381680e = !((iVar4 == null || (fVar = iVar4.f381706d) == null) ? true : fVar.f381680e);
                    }
                    sh0.f fVarA1 = A1();
                    if (fVarA1 != null) {
                        ((sh0.t) fVarA1).j(qb2.nc.f334681a.G());
                    }
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.f434026w, "", null, 4, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "clickMirror while using front camera, skip!", null);
                    tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dwh), 0).show();
                }
                xc2.e.b(xc2.e.f422337a, C1(), false, false, 6, null);
            } else {
                ViewGroup viewGroup2 = this.f108360r;
                if (numValueOf != null && numValueOf.intValue() == R.id.esw) {
                    if (!((zd2.v0) P0(zd2.v0.class)).D3) {
                        tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getString(R.string.egp), 0).show();
                    } else if (vi0.t0.f382088e) {
                        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                        pp2.qa.j5((pp2.qa) mVarC3, yc2.q1.X, this.f108369v1, null, null, null, null, false, 124, null);
                        y62.k0 k0Var = (y62.k0) T0(y62.k0.class);
                        if (k0Var != null) {
                            k0Var.O3(2, 3);
                        }
                        this.f108367u1 = 2;
                        viewGroup2.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new i4(this)).start();
                    } else {
                        ld2.u.e(this, null, null, new h4(this, null), 3, null);
                    }
                    xc2.e.b(xc2.e.f422337a, H1() ? "anchorlive.bottom.videosetting.filter" : "startlive.bottom.videosetting.filter", false, false, 6, null);
                } else if (numValueOf != null && numValueOf.intValue() == R.id.est) {
                    com.tencent.mm.plugin.finder.live.widget.id.b(this.f108357p1, 2, null, null, 0L, 14, null);
                    this.f108367u1 = 5;
                    viewGroup2.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new g4(this)).start();
                } else if (numValueOf != null && numValueOf.intValue() == R.id.nxm) {
                    com.tencent.mm.plugin.finder.live.widget.qv.b(this.f108359q1, 2, null, null, 0L, 14, null);
                    this.f108367u1 = 6;
                    viewGroup2.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new l4(this)).start();
                } else if (numValueOf != null && numValueOf.intValue() == R.id.esq) {
                    if (((zd2.v0) P0(zd2.v0.class)).C3) {
                        vi0.k kVar = vi0.d0.f381967c;
                        if (kVar != null && kVar.f382044a) {
                            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                            pp2.qa.j5((pp2.qa) mVarC4, yc2.q1.V, this.f108369v1, null, null, null, null, false, 124, null);
                            y62.k0 k0Var2 = (y62.k0) T0(y62.k0.class);
                            if (k0Var2 != null) {
                                k0Var2.O3(2, 1);
                            }
                            this.f108367u1 = 3;
                            viewGroup2.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new b4(this)).start();
                        } else {
                            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(viewGroup.getContext());
                            r1Var.g(viewGroup.getContext().getResources().getString(R.string.mi9));
                            String string = viewGroup.getContext().getResources().getString(R.string.d3z);
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                            r1Var.a(false);
                            r1Var.n(string);
                            r1Var.o();
                        }
                    } else {
                        tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getString(R.string.egp), 0).show();
                    }
                    xc2.e.b(xc2.e.f422337a, H1() ? "anchorlive.bottom.videosetting.beauty" : "startlive.bottom.videosetting.beauty", false, false, 6, null);
                } else if (numValueOf != null && numValueOf.intValue() == R.id.f41147et2) {
                    if (vi0.i1.f382033e) {
                        bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                        pp2.qa.j5((pp2.qa) mVarC5, yc2.q1.W, this.f108369v1, null, null, null, null, false, 124, null);
                        y62.k0 k0Var3 = (y62.k0) T0(y62.k0.class);
                        if (k0Var3 != null) {
                            k0Var3.O3(2, 2);
                        }
                        this.f108367u1 = 4;
                        viewGroup2.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new k4(this)).start();
                        xc2.e.b(xc2.e.f422337a, H1() ? "anchorlive.bottom.videosetting.makeup" : "startlive.bottom.videosetting.makeup", false, false, 6, null);
                    } else {
                        ld2.u.e(this, null, null, new j4(this, null), 3, null);
                    }
                } else if (numValueOf != null && numValueOf.intValue() == R.id.fmm) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, true);
                    String string2 = !((zd2.v0) P0(zd2.v0.class)).Y3() ? viewGroup.getContext().getResources().getString(R.string.cnh) : viewGroup.getContext().getResources().getString(R.string.cnf);
                    kotlin.jvm.internal.o.d(string2);
                    String string3 = !((zd2.v0) P0(zd2.v0.class)).Y3() ? viewGroup.getContext().getResources().getString(R.string.cng) : viewGroup.getContext().getResources().getString(R.string.cne);
                    kotlin.jvm.internal.o.d(string3);
                    i1Var.q(string2, 17, 0);
                    i1Var.H1.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
                    i1Var.f198461i = new c4(this, string3);
                    i1Var.f198469q = new d4(this);
                    i1Var.f198453d = new e4(this);
                    i1Var.f198455e = new f4(this);
                    i1Var.u();
                } else if (numValueOf != null && numValueOf.intValue() == R.id.etb) {
                    G1(false);
                    if (rg0.j1.u().l()) {
                        md2.k4 k4Var = md2.k4.f304092a;
                        Context context = viewGroup.getContext();
                        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                        k4Var.m1((MMActivity) context, this.f108372x0);
                    } else {
                        tw4.u7.l(viewGroup.getContext());
                    }
                    xc2.e.b(xc2.e.f422337a, D1(), false, false, 6, null);
                } else if (numValueOf != null && numValueOf.intValue() == R.id.etf) {
                    int i16 = this.f108367u1;
                    if (i16 == 3) {
                        bv4.m mVarC6 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC6, yc2.i4.f434022u, "", null, 4, null);
                        if (this.f108361r1.f113015c.getSuitMode()) {
                            G1(true);
                        }
                    } else if (i16 == 2) {
                        bv4.m mVarC7 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC7, yc2.i4.f434024v, "", null, 4, null);
                    } else if (i16 == 4) {
                        bv4.m mVarC8 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC8, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC8, yc2.i4.U, "", null, 4, null);
                    } else {
                        G1(false);
                    }
                } else if (numValueOf != null && numValueOf.intValue() == R.id.et8) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", 2);
                    String string4 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string4, "toString(...)");
                    if (((zd2.v0) P0(zd2.v0.class)).P) {
                        bv4.m mVarC9 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC9, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC9, yc2.i4.A1, string4, null, 4, null);
                    } else {
                        bv4.m mVarC10 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC10, "getService(...)");
                        pp2.qa qaVar = (pp2.qa) mVarC10;
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        pp2.qa.wf(qaVar, 39L, string4, null, 4, null);
                    }
                    long jH0 = md2.k4.f304092a.H0(S0());
                    boolean z17 = ah0.v.z(jH0, 256L);
                    boolean z18 = ah0.v.z(jH0, 512L);
                    int size = h62.g.F3((h62.g) P0(h62.g.class), false, 1, null).size();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "clickSticker liveFunSwitchFlags:" + jH0 + ",enableTextSticker:" + z17 + ",enablePictureSticker:" + z18 + ",textBubbleSize:" + size + '!', null);
                    if (z17 && size > 0 && z18) {
                        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), false, 1);
                        i1Var2.f198461i = new m4(this, 3, 1, 4, 2);
                        i1Var2.f198469q = new n4(1, this, 3, 2, 4);
                        i1Var2.u();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", 3);
                        String string5 = jSONObject2.toString();
                        kotlin.jvm.internal.o.f(string5, "toString(...)");
                        x1(this, string5);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type", 5);
                        String string6 = jSONObject3.toString();
                        kotlin.jvm.internal.o.f(string6, "toString(...)");
                        x1(this, string6);
                    } else if (z17 && size > 0) {
                        c72.x xVar = (c72.x) T0(c72.x.class);
                        if (xVar != null) {
                            xVar.l4(1, "");
                        }
                    } else if (z18) {
                        wq4.qe0 qe0Var = ((h62.g) P0(h62.g.class)).f259260g;
                        if (((qe0Var == null || (linkedList = qe0Var.f408221e) == null) ? 0 : linkedList.size()) > 0) {
                            c72.x xVar2 = (c72.x) T0(c72.x.class);
                            if (xVar2 != null) {
                                xVar2.l4(2, "");
                            }
                        } else {
                            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                            Context context2 = viewGroup.getContext();
                            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                            ((i70.e) oVar).getClass();
                            com.tencent.mm.pluginsdk.ui.tools.g7.d((Activity) context2, this.f108374y0, 1, 28, null);
                        }
                    }
                    G1(false);
                } else if (numValueOf != null && numValueOf.intValue() == R.id.f41136er3) {
                    G1(false);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void u1(boolean z16) {
        int i16 = z16 ? 24057 : 24021;
        String str = z16 ? "anchorlive.bottom.videosetting.gesture" : "startlive.bottom.videosetting.gesture";
        String str2 = z16 ? "anchorlive.bottom.videosetting" : "startlive.bottom.videosetting";
        ArrayList arrayList = new ArrayList();
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = 6;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = str;
        kr2Var.f403378m = str2;
        kr2Var.f403385t = 1;
        arrayList.add(kr2Var);
        kr2 kr2Var2 = new kr2();
        kr2Var2.f403376h = 2;
        kr2Var2.f403377i = str2;
        arrayList.add(kr2Var2);
        xc2.e.f422337a.i(i16, arrayList, "live_bottom_gesture_effect");
    }

    public final void v1(boolean z16) {
        int i16 = z16 ? 1025 : 1024;
        String str = z16 ? "anchorlive.bottom.videosetting" : "startlive.bottom.videosetting";
        String str2 = z16 ? "anchorlive.bottom.videosetting.beauty" : "startlive.bottom.videosetting.beauty";
        ArrayList arrayList = new ArrayList();
        kr2 kr2Var = new kr2();
        kr2Var.f403376h = 2;
        kr2Var.f403377i = str;
        arrayList.add(kr2Var);
        kr2 kr2Var2 = new kr2();
        kr2Var2.f403372d = 6;
        kr2Var2.f403376h = 2;
        kr2Var2.f403377i = str2;
        kr2Var2.f403378m = str;
        arrayList.add(kr2Var2);
        kr2 kr2Var3 = new kr2();
        kr2Var3.f403376h = 1;
        kr2Var3.f403377i = "anchor_live_skin_seg";
        kr2Var3.f403378m = str2;
        arrayList.add(kr2Var3);
        xc2.e.f422337a.i(i16, arrayList, "live_bottom_gesture_effect");
    }

    public final void w1() {
        View view = this.H;
        if (view != null) {
            int i16 = vi0.d0.f381965a.b() ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f108353J;
        if (view2 != null) {
            int i17 = vi0.i1.f382029a.c() ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.C;
        if (view3 != null) {
            int i18 = vi0.t0.f382084a.d() ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i18));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((zd2.v0) P0(zd2.v0.class)).Y3()) {
            View view4 = this.Z;
            if (view4 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (vi0.d0.f381965a.b() || vi0.i1.f382029a.c() || vi0.t0.f382084a.d()) {
            View view5 = this.Z;
            if (view5 == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view6 = this.Z;
        if (view6 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin", "checkAndAutoSetCustomRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.p9 p9Var = this.f108354l1;
        p9Var.f112797g.setAdapter(p9Var.f112798h);
        com.tencent.mm.plugin.finder.live.widget.id idVar = this.f108357p1;
        idVar.getClass();
        idVar.f112080b = kotlinx.coroutines.y0.b();
        idVar.f112081c.setAdapter(idVar.f112082d);
        com.tencent.mm.plugin.finder.live.widget.qv qvVar = this.f108359q1;
        qvVar.getClass();
        qvVar.f112961b = kotlinx.coroutines.y0.b();
        qvVar.f112962c.setAdapter(qvVar.f112963d);
        y62.f4 f4Var = y62.u4.f431880n;
        if (f4Var.b(S0()) && f4Var.a(S0())) {
            u1(true);
            u1(false);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "hasShowRedDot", null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_GESTURE_EFFECT_BOOLEAN_SYNC, Boolean.TRUE);
        }
    }

    public final void y1() {
        vh0.f fVar;
        vh0.f fVar2;
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Z, this.f108369v1, null, null, null, null, false, 124, null);
        vh0.i iVar = ((zd2.x0) P0(zd2.x0.class)).f444319s;
        vh0.f fVar3 = iVar != null ? iVar.f381706d : null;
        if (fVar3 != null) {
            vh0.i iVar2 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
            fVar3.f381677b = !((iVar2 == null || (fVar2 = iVar2.f381706d) == null) ? true : fVar2.f381677b);
        }
        aj0.b bVar = aj0.b.f3798q;
        Bundle bundle = new Bundle();
        aj0.c cVar = this.f108355p;
        cVar.statusChange(bVar, bundle);
        vh0.i iVar3 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
        boolean z16 = (iVar3 == null || (fVar = iVar3.f381706d) == null || !fVar.f381677b) ? false : true;
        TextView textView = this.f108371x;
        WeImageView weImageView = this.f108373y;
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.FG_0));
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_1));
        } else {
            weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
        }
        if (cVar.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.T.f434262o++;
            int i16 = gi0.b.f247236a.b().f270147a == 0 ? 2 : 1;
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.f434003f, String.valueOf(i16), null, 4, null);
        }
        xc2.e.b(xc2.e.f422337a, E1(), false, false, 6, null);
    }

    public final void z1(boolean z16) throws Resources.NotFoundException {
        vh0.p pVarC;
        vh0.p pVarC2;
        qb2.dd ddVarV0;
        zd2.v0 v0Var = (zd2.v0) P0(zd2.v0.class);
        int i16 = ((zd2.v0) P0(zd2.v0.class)).f444195p;
        Pattern pattern = ah0.v.f3296a;
        v0Var.n5(i16 | 256);
        ld2.g2.f297647a.f("closeCamera", ((zd2.v0) P0(zd2.v0.class)).f444195p);
        boolean z17 = false;
        if (z16 && this.f108358q == 1 && (ddVarV0 = V0()) != null) {
            qb2.dd.a(ddVarV0, ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) P0(zd2.x0.class)).f444313m, ((zd2.v0) P0(zd2.v0.class)).f444195p, 256L, 0, null, 48, null);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", true);
        sh0.f fVarA1 = A1();
        if (fVarA1 != null && (pVarC2 = ((sh0.t) fVarA1).c()) != null) {
            z17 = pVarC2.f381735i;
        }
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", z17);
        this.f108355p.statusChange(aj0.b.T3, bundle);
        if (this.f108358q != 1) {
            sh0.f fVarA12 = A1();
            if (fVarA12 == null || (pVarC = ((sh0.t) fVarA12).c()) == null) {
                return;
            }
            pVarC.l();
            return;
        }
        sh0.f fVarA13 = A1();
        if (fVarA13 != null) {
            Drawable drawable = this.f3734d.getContext().getResources().getDrawable(R.drawable.ajc);
            kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
            ((ei0.v0) ((sh0.t) fVarA13).f356116a).D0(ah0.v.n(drawable));
        }
    }
}
