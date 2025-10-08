package com.tencent.mm.plugin.radar.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import ch3.c;
import ch3.e;
import ch3.m;
import ch3.p;
import ch3.q;
import ch3.r;
import ch3.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.oj;
import dh3.a1;
import dh3.b1;
import dh3.e1;
import dh3.l0;
import dh3.p0;
import dh3.w0;
import dh3.x0;
import dh3.y0;
import gr.k;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.cc;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import r53.i3;
import r53.q3;
import rg0.j1;
import wq4.l65;
import wq4.m65;
import wq4.n65;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003:;<B\u001b\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0004\b8\u00109R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010+R$\u00103\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarViewController;", "Landroid/widget/RelativeLayout;", "Lch3/q;", "Lch3/c;", "Lcom/tencent/mm/plugin/radar/ui/RadarWaveView;", "d", "Loh5/g;", "getWaveView", "()Lcom/tencent/mm/plugin/radar/ui/RadarWaveView;", "waveView", "Lcom/tencent/mm/plugin/radar/ui/RadarMemberView;", "e", "getMemberDetailView", "()Lcom/tencent/mm/plugin/radar/ui/RadarMemberView;", "memberDetailView", "Lcom/tencent/mm/plugin/radar/ui/RadarSpecialGridView;", "f", "getGrid", "()Lcom/tencent/mm/plugin/radar/ui/RadarSpecialGridView;", "grid", "Lcom/tencent/mm/plugin/radar/ui/RadarTipsView;", "g", "getRadarTips", "()Lcom/tencent/mm/plugin/radar/ui/RadarTipsView;", "radarTips", "Landroid/widget/TextView;", "h", "getNewRadarTip", "()Landroid/widget/TextView;", "newRadarTip", "Landroid/widget/ProgressBar;", "i", "getNewRadarTipLoading", "()Landroid/widget/ProgressBar;", "newRadarTipLoading", "Landroid/widget/Button;", "m", "getQuitBtn", "()Landroid/widget/Button;", "quitBtn", "Landroid/view/View;", "n", "getRadarBgMask", "()Landroid/view/View;", "radarBgMask", "Lch3/r;", "<set-?>", "r", "Lch3/r;", "getRadarStatus", "()Lch3/r;", "radarStatus", "Landroid/content/Context;", "mContext", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dh3/n0", "dh3/p0", "dh3/q0", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RadarViewController extends RelativeLayout implements q, c {

    /* renamed from: w */
    public static final /* synthetic */ int f145818w = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public final g waveView;

    /* renamed from: e, reason: from kotlin metadata */
    public final g memberDetailView;

    /* renamed from: f, reason: from kotlin metadata */
    public final g grid;

    /* renamed from: g, reason: from kotlin metadata */
    public final g radarTips;

    /* renamed from: h, reason: from kotlin metadata */
    public final g newRadarTip;

    /* renamed from: i, reason: from kotlin metadata */
    public final g newRadarTipLoading;

    /* renamed from: m, reason: from kotlin metadata */
    public final g quitBtn;

    /* renamed from: n, reason: from kotlin metadata */
    public final g radarBgMask;

    /* renamed from: o */
    public final w f145827o;

    /* renamed from: p */
    public final m f145828p;

    /* renamed from: q */
    public p0 f145829q;

    /* renamed from: r, reason: from kotlin metadata */
    public r radarStatus;

    /* renamed from: s */
    public boolean f145831s;

    /* renamed from: t */
    public final View.OnClickListener f145832t;

    /* renamed from: u */
    public final int f145833u;

    /* renamed from: v */
    public final int f145834v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarViewController(Context mContext, AttributeSet attributeSet) {
        super(mContext, attributeSet);
        o.g(mContext, "mContext");
        this.waveView = h.a(new b1(this));
        this.memberDetailView = e1.a(this, R.id.lh8);
        this.grid = e1.a(this, R.id.lhm);
        this.radarTips = e1.a(this, R.id.lho);
        this.newRadarTip = e1.a(this, R.id.lhc);
        this.newRadarTipLoading = e1.a(this, R.id.lhd);
        this.quitBtn = e1.a(this, R.id.lhg);
        this.radarBgMask = e1.a(this, R.id.lh2);
        this.radarStatus = r.f23866d;
        this.f145832t = new x0(this);
        this.f145833u = 33554433;
        this.f145834v = 33554434;
        Context applicationContext = mContext.getApplicationContext();
        o.f(applicationContext, "getApplicationContext(...)");
        this.f145827o = new w(this, applicationContext);
        this.f145828p = new m(this, mContext);
    }

    public static final void a(RadarViewController radarViewController, String str, n65 n65Var, e eVar) {
        long jC = radarViewController.f145828p.c(str);
        w wVar = radarViewController.f145827o;
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        wVar.f23888r.put(Long.valueOf(jC), new p(n65Var, eVar));
        radarViewController.r(str, e.f23823e);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(com.tencent.mm.plugin.radar.ui.RadarViewController r11, java.lang.String r12, wq4.n65 r13, ch3.e r14) {
        /*
            ch3.m r0 = r11.f145828p
            r0.getClass()
            java.lang.String r1 = "username"
            kotlin.jvm.internal.o.g(r12, r1)
            java.lang.Class<r53.i3> r1 = r53.i3.class
            wg0.a r1 = rg0.j1.s(r1)
            r53.i3 r1 = (r53.i3) r1
            com.tencent.mm.plugin.messenger.foundation.u1 r1 = (com.tencent.mm.plugin.messenger.foundation.u1) r1
            com.tencent.mm.storage.o3 r1 = r1.fa()
            r2 = 1
            com.tencent.mm.storage.d3 r1 = r1.n(r12, r2)
            r3 = 0
            java.lang.String r4 = "MicroMsg.RadarAddContact"
            if (r1 != 0) goto L2a
            java.lang.String r0 = "verifyContact: contact is null"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r0, r3)
            goto L6a
        L2a:
            java.lang.String r5 = r1.h1()
            r6 = 0
            if (r5 == 0) goto L3a
            boolean r5 = wk5.n0.K(r5)
            if (r5 == 0) goto L38
            goto L3a
        L38:
            r5 = r6
            goto L3b
        L3a:
            r5 = r2
        L3b:
            if (r5 == 0) goto L3f
            r1 = r12
            goto L48
        L3f:
            java.lang.String r1 = r1.h1()
            java.lang.String r5 = "getUsername(...)"
            kotlin.jvm.internal.o.f(r1, r5)
        L48:
            java.util.HashMap r5 = r0.f23851g
            java.lang.Object r5 = r5.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L5b
            boolean r7 = wk5.n0.K(r5)
            if (r7 == 0) goto L59
            goto L5b
        L59:
            r7 = r6
            goto L5c
        L5b:
            r7 = r2
        L5c:
            if (r7 == 0) goto L6d
            java.lang.String r2 = "Verify Contact username(%s) error, verifyTicket is null"
            java.lang.Object[] r5 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r5)
            r0.c(r1)
        L6a:
            r0 = -1
            goto Lba
        L6d:
            com.tencent.mm.storage.h8 r4 = com.tencent.mm.storage.h8.f(r5)
            long r7 = java.lang.System.currentTimeMillis()
            ch3.b r9 = new ch3.b
            ch3.l r10 = new ch3.l
            r10.<init>(r5, r0, r7)
            r9.<init>(r0, r10)
            java.lang.String r0 = r4.f183454t
            java.lang.String r4 = "getVerifyTicket(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            int r4 = r1.length()
            if (r4 <= 0) goto L8d
            goto L8e
        L8d:
            r2 = r6
        L8e:
            java.lang.String r4 = "username is null"
            nh5.a.g(r4, r2)
            com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
            r4 = 30
            r2.a(r4, r9)
            com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
            java.lang.Class<gr.k> r4 = gr.k.class
            bv4.m r4 = bv4.n0.c(r4)
            gr.k r4 = (gr.k) r4
            fr.a r4 = (fr.a) r4
            r4.getClass()
            com.tencent.mm.pluginsdk.model.a3 r4 = new com.tencent.mm.pluginsdk.model.a3
            r5 = 3
            r6 = 48
            r4.<init>(r5, r1, r0, r6)
            r2.g(r4)
            r0 = r7
        Lba:
            ch3.w r2 = r11.f145827o
            if (r2 == 0) goto Ld2
            java.util.Map r2 = r2.f23888r
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            ch3.p r1 = new ch3.p
            r1.<init>(r13, r14)
            r2.put(r0, r1)
            ch3.e r13 = ch3.e.f23823e
            r11.r(r12, r13)
            return
        Ld2:
            java.lang.String r11 = "radarManager"
            kotlin.jvm.internal.o.o(r11)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.radar.ui.RadarViewController.d(com.tencent.mm.plugin.radar.ui.RadarViewController, java.lang.String, wq4.n65, ch3.e):void");
    }

    private final RadarSpecialGridView getGrid() {
        return (RadarSpecialGridView) this.grid.getValue();
    }

    public final RadarMemberView getMemberDetailView() {
        return (RadarMemberView) this.memberDetailView.getValue();
    }

    private final TextView getNewRadarTip() {
        return (TextView) this.newRadarTip.getValue();
    }

    private final ProgressBar getNewRadarTipLoading() {
        return (ProgressBar) this.newRadarTipLoading.getValue();
    }

    private final Button getQuitBtn() {
        return (Button) this.quitBtn.getValue();
    }

    private final View getRadarBgMask() {
        return (View) this.radarBgMask.getValue();
    }

    private final RadarTipsView getRadarTips() {
        return (RadarTipsView) this.radarTips.getValue();
    }

    public final RadarWaveView getWaveView() {
        Object value = ((n) this.waveView).getValue();
        o.f(value, "getValue(...)");
        return (RadarWaveView) value;
    }

    public final void e() throws Resources.NotFoundException {
        k kVar = (k) n0.c(k.class);
        getContext();
        kVar.getClass();
        View viewFindViewById = findViewById(R.id.lh7);
        o.f(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        layoutParams2.width = displayMetrics.widthPixels;
        relativeLayout.setLayoutParams(layoutParams2);
        getRadarTips().c();
        RadarTipsView radarTips = getRadarTips();
        l0 l0Var = radarTips.f145813q;
        l0Var.sendEmptyMessageDelayed(radarTips.f145810n, 1000);
        l0Var.sendEmptyMessageDelayed(radarTips.f145809m, 9000);
        getRadarTips().setPressingDown(true);
        getQuitBtn().setOnClickListener(this.f145832t);
        ViewGroup.LayoutParams layoutParams3 = getQuitBtn().getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        int iP = layoutParams4.topMargin;
        if (oj.u(getContext(), false)) {
            iP += oj.p(getContext());
        }
        layoutParams4.setMargins(layoutParams4.leftMargin, iP, layoutParams4.rightMargin, layoutParams4.bottomMargin);
        getQuitBtn().setLayoutParams(layoutParams4);
        RadarWaveView waveView = getWaveView();
        waveView.f145835d = waveView.findViewById(R.id.lhk);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(waveView.getContext(), R.anim.dp);
        waveView.f145836e = animationLoadAnimation;
        o.d(animationLoadAnimation);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        dh3.c cVar = dh3.c.f211520a;
        View viewFindViewById2 = findViewById(R.id.ml8);
        o.f(viewFindViewById2, "findViewById(...)");
        String strS = w1.s();
        o.f(strS, "getUsernameFromUserInfo(...)");
        cVar.a((ImageView) viewFindViewById2, strS);
        getMemberDetailView().setListener(new w0(this));
        RadarSpecialGridView grid = getGrid();
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f145829q = new p0(this, grid, context2);
        getGrid().setOnItemClickListener(new a1(this));
    }

    public final boolean f(LinkedList linkedList) {
        o.d(linkedList);
        Iterator it = linkedList.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            n65 n65Var = (n65) it.next();
            w wVar = this.f145827o;
            if (wVar == null) {
                o.o("radarManager");
                throw null;
            }
            o.d(n65Var);
            e eVarA = wVar.a(n65Var, false);
            if (eVarA == null) {
                String str = n65Var.f405437d;
                if (str == null && (str = n65Var.f405441h) == null) {
                    str = "";
                }
                e eVarD = this.f145828p.d(str);
                if (wVar == null) {
                    o.o("radarManager");
                    throw null;
                }
                wVar.c(str, eVarD);
                eVarA = eVarD;
            }
            if (eVarA == e.f23824f) {
                z16 = true;
            }
        }
        return z16;
    }

    public void g(boolean z16, boolean z17, String str, String str2, long j16) {
        String str3;
        w wVar = this.f145827o;
        if (z16) {
            r(str2, e.f23824f);
        } else if (z17) {
            r(str2, e.f23823e);
        } else {
            RadarTipsView radarTips = getRadarTips();
            String str4 = "";
            if (str == null) {
                str = "";
            }
            radarTips.d(str);
            if (wVar == null) {
                o.o("radarManager");
                throw null;
            }
            p pVar = (p) ((LinkedHashMap) wVar.f23888r).get(Long.valueOf(j16));
            if (pVar != null) {
                n65 member = pVar.f23864a;
                o.g(member, "member");
                String str5 = member.f405437d;
                if (str5 == null && (str5 = member.f405441h) == null) {
                    str5 = "";
                }
                e eVar = pVar.f23865b;
                r(str5, eVar);
                if (member != null && ((str3 = member.f405441h) != null || (str3 = member.f405437d) != null)) {
                    str4 = str3;
                }
                r(str4, eVar);
            }
        }
        if (wVar != null) {
            wVar.f23888r.remove(Long.valueOf(j16));
        } else {
            o.o("radarManager");
            throw null;
        }
    }

    public final r getRadarStatus() {
        return this.radarStatus;
    }

    public final void h() {
        m mVar = this.f145828p;
        mVar.getClass();
        ((u1) ((i3) j1.s(i3.class))).fa().e(mVar);
        mVar.f23852h.dead();
        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
        cc.f314154a.n("addcontact", mVar.f23853i, true);
        w wVar = this.f145827o;
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        j1.d().s(425, wVar);
        j1.d().s(602, wVar);
        wVar.g();
        ru0.e eVar = wVar.f23879f;
        if (eVar != null) {
            ((ru0.p) eVar).k(wVar.f23892v);
        }
        getWaveView().getClass();
    }

    public void i(boolean z16, Location location) {
        if (z16) {
            return;
        }
        RadarTipsView radarTips = getRadarTips();
        String string = getContext().getString(R.string.hr2);
        o.f(string, "getString(...)");
        radarTips.d(string);
        if (this.f145831s || l2.a()) {
            return;
        }
        this.f145831s = true;
        tw4.e1.B(getContext(), getContext().getString(R.string.fs_), getContext().getString(R.string.yv), getContext().getString(R.string.g6z), getContext().getString(R.string.sg), false, new y0(this), null);
    }

    public void j(int i16, int i17, LinkedList linkedList, int i18) {
        if (i16 == 0 && i17 == 0) {
            o(linkedList);
            return;
        }
        m2.e("MicroMsg.Radar.RadarViewController", "radar member return error : %s, type : %s ", Integer.valueOf(i17), Integer.valueOf(i16));
        if (2 == i16) {
            RadarTipsView radarTips = getRadarTips();
            String string = getContext().getString(R.string.wu);
            o.f(string, "getString(...)");
            radarTips.d(string);
            return;
        }
        RadarTipsView radarTips2 = getRadarTips();
        String string2 = getContext().getString(R.string.hr3);
        o.f(string2, "getString(...)");
        radarTips2.d(string2);
    }

    public void k(int i16, int i17, LinkedList linkedList, int i18) {
        String str;
        LinkedList linkedList2 = linkedList;
        if (i16 != 0 || i17 != 0 || linkedList2 == null) {
            s(r.f23866d);
            RadarTipsView radarTips = getRadarTips();
            String string = getContext().getString(R.string.hr3);
            o.f(string, "getString(...)");
            radarTips.d(string);
            return;
        }
        s(r.f23868f);
        p0 p0Var = this.f145829q;
        if (p0Var == null) {
            o.o("adapter");
            throw null;
        }
        RadarViewController radarViewController = p0Var.f211564k;
        w wVar = radarViewController.f145827o;
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        ((LinkedHashMap) wVar.f23889s).clear();
        w wVar2 = radarViewController.f145827o;
        if (wVar2 == null) {
            o.o("radarManager");
            throw null;
        }
        ((LinkedHashMap) wVar2.f23885o).clear();
        p0Var.f211559f.clear();
        HashMap map = p0Var.f211560g;
        map.clear();
        if (linkedList.size() > 0) {
            LinkedList linkedList3 = new LinkedList();
            int size = linkedList.size();
            int i19 = 0;
            while (true) {
                String str2 = "";
                if (i19 < size) {
                    Object obj = linkedList2.get(i19);
                    o.f(obj, "get(...)");
                    l65 l65Var = (l65) obj;
                    m65 m65Var = new m65();
                    m65Var.f404701d = l65Var.f403804d;
                    linkedList3.add(m65Var);
                    if (wVar2 == null) {
                        o.o("radarManager");
                        throw null;
                    }
                    Map map2 = wVar2.f23885o;
                    String EncodeUserName = l65Var.f403806f;
                    o.f(EncodeUserName, "EncodeUserName");
                    String UserName = l65Var.f403804d;
                    o.f(UserName, "UserName");
                    map2.put(EncodeUserName, UserName);
                    String str3 = l65Var.f403806f;
                    if (str3 != null || (str3 = l65Var.f403804d) != null) {
                        str2 = str3;
                    }
                    map.put(str2, 0);
                    i19++;
                    linkedList2 = linkedList;
                } else {
                    for (n65 n65Var : p0Var.f211558e) {
                        if (wVar2 == null) {
                            o.o("radarManager");
                            throw null;
                        }
                        Map map3 = wVar2.f23885o;
                        if (n65Var == null || ((str = n65Var.f405441h) == null && (str = n65Var.f405437d) == null)) {
                            str = "";
                        }
                        if (!x8.K0((String) ((LinkedHashMap) map3).get(str))) {
                            p0 p0Var2 = radarViewController.f145829q;
                            if (p0Var2 == null) {
                                o.o("adapter");
                                throw null;
                            }
                            p0Var2.b(n65Var);
                            if (wVar2 == null) {
                                o.o("radarManager");
                                throw null;
                            }
                            wVar2.e(n65Var);
                        }
                    }
                }
            }
        }
        if (wVar2 == null) {
            o.o("radarManager");
            throw null;
        }
        p0 p0Var3 = this.f145829q;
        if (p0Var3 == null) {
            o.o("adapter");
            throw null;
        }
        p0Var3.a();
    }

    public void l(d3 contact) {
        o.g(contact, "contact");
        if (getMemberDetailView().getVisibility() == 0) {
            RadarMemberView memberDetailView = getMemberDetailView();
            String strQ0 = contact.Q0();
            o.f(strQ0, "getEncryptUsername(...)");
            memberDetailView.g(strQ0, e.f23824f);
        }
        String strH1 = contact.h1();
        e eVar = e.f23824f;
        r(strH1, eVar);
        r(contact.Q0(), eVar);
    }

    public void m(d3 contact) {
        o.g(contact, "contact");
        w wVar = this.f145827o;
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        String strH1 = contact.h1();
        o.f(strH1, "getUsername(...)");
        if (wVar.b(strH1, false) == null) {
            String strQ0 = contact.Q0();
            o.f(strQ0, "getEncryptUsername(...)");
            if (wVar.b(strQ0, false) == null) {
                LinkedList linkedList = new LinkedList();
                String strH12 = contact.h1();
                o.f(strH12, "getUsername(...)");
                String strQ02 = contact.Q0();
                o.f(strQ02, "getEncryptUsername(...)");
                String strS0 = contact.S0();
                o.f(strS0, "getNickname(...)");
                n65 n65Var = new n65();
                n65Var.f405438e = 100;
                n65Var.f405437d = strH12;
                n65Var.f405439f = strS0;
                n65Var.f405440g = "";
                n65Var.f405441h = strQ02;
                linkedList.add(n65Var);
                o(linkedList);
            }
        }
        if (getMemberDetailView().getVisibility() == 0) {
            RadarMemberView memberDetailView = getMemberDetailView();
            String strQ03 = contact.Q0();
            o.f(strQ03, "getEncryptUsername(...)");
            memberDetailView.g(strQ03, e.f23825g);
        }
        String strH13 = contact.h1();
        e eVar = e.f23825g;
        r(strH13, eVar);
        r(contact.Q0(), eVar);
    }

    public void n(boolean z16, String str, String str2, long j16) {
        w wVar = this.f145827o;
        if (z16) {
            r(str2, e.f23824f);
        } else {
            RadarTipsView radarTips = getRadarTips();
            if (str == null) {
                str = "";
            }
            radarTips.d(str);
            if (wVar == null) {
                o.o("radarManager");
                throw null;
            }
            p pVar = (p) ((LinkedHashMap) wVar.f23888r).get(Long.valueOf(j16));
            if (pVar != null) {
                n65 member = pVar.f23864a;
                o.g(member, "member");
                String str3 = member.f405437d;
                r((str3 == null && (str3 = member.f405441h) == null) ? "" : str3, pVar.f23865b);
            }
        }
        if (wVar != null) {
            wVar.f23888r.remove(Long.valueOf(j16));
        } else {
            o.o("radarManager");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x00f7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.util.LinkedList r14) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.radar.ui.RadarViewController.o(java.util.LinkedList):void");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        if (i16 == 4) {
            if (getMemberDetailView().getVisibility() == 0) {
                getMemberDetailView().c();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        getWaveView().a();
    }

    public final void q() {
        getWaveView().b();
    }

    public final void r(String str, e eVar) {
        w wVar = this.f145827o;
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        o.d(str);
        e eVarB = wVar.b(str, false);
        if (eVarB == null || eVarB == eVar) {
            return;
        }
        wVar.c(str, eVar);
        p0 p0Var = this.f145829q;
        if (p0Var != null) {
            p0Var.a();
        } else {
            o.o("adapter");
            throw null;
        }
    }

    public final void s(r rVar) {
        this.radarStatus = rVar;
        int iOrdinal = rVar.ordinal();
        w wVar = this.f145827o;
        if (iOrdinal == 0) {
            View radarBgMask = getRadarBgMask();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(radarBgMask, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            radarBgMask.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(radarBgMask, "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getQuitBtn().setText(R.string.hqx);
            getNewRadarTipLoading().setVisibility(8);
            getNewRadarTip().setText("");
            getWaveView().a();
            getWaveView().setVisibility(0);
            if (wVar != null) {
                wVar.f();
                return;
            } else {
                o.o("radarManager");
                throw null;
            }
        }
        if (iOrdinal == 1) {
            View radarBgMask2 = getRadarBgMask();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(radarBgMask2, arrayList2.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            radarBgMask2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(radarBgMask2, "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getNewRadarTipLoading().setVisibility(8);
            getNewRadarTip().setText("");
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                View radarBgMask3 = getRadarBgMask();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                a.d(radarBgMask3, arrayList3.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                radarBgMask3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(radarBgMask3, "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (wVar == null) {
                    o.o("radarManager");
                    throw null;
                }
                wVar.h();
                getNewRadarTipLoading().setVisibility(8);
                getNewRadarTip().setText(R.string.hqp);
                getGrid().setVisibility(0);
                return;
            }
            if (iOrdinal != 4) {
                return;
            }
            View radarBgMask4 = getRadarBgMask();
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(radarBgMask4, arrayList4.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            radarBgMask4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(radarBgMask4, "com/tencent/mm/plugin/radar/ui/RadarViewController", "swithcRadarUI", "(Lcom/tencent/mm/plugin/radar/model/RadarManager$RadarStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (wVar == null) {
                o.o("radarManager");
                throw null;
            }
            wVar.h();
            getNewRadarTipLoading().setVisibility(0);
            getNewRadarTip().setText(R.string.hqq);
            return;
        }
        if (getRadarBgMask().getVisibility() != 0) {
            getRadarBgMask().setAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.dh));
            View radarBgMask5 = getRadarBgMask();
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            a.d(radarBgMask5, arrayList5.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController", "radarBackgroundFadeIn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            radarBgMask5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            a.f(radarBgMask5, "com/tencent/mm/plugin/radar/ui/RadarViewController", "radarBackgroundFadeIn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        getQuitBtn().setText(R.string.sg);
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        wVar.h();
        getNewRadarTipLoading().setVisibility(0);
        getNewRadarTip().setText(R.string.hqz);
        getWaveView().b();
        getWaveView().setVisibility(4);
        getGrid().setVisibility(4);
        p0 p0Var = this.f145829q;
        if (p0Var == null) {
            o.o("adapter");
            throw null;
        }
        p0Var.f211560g.clear();
        HashMap map = p0Var.f211563j;
        map.clear();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            View view = (View) map.get((String) it.next());
            if (view != null) {
                dh3.n0 n0Var = p0Var.f211561h;
                n0Var.getClass();
                Object tag = view.getTag(n0Var.f211549d.f145833u);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                if (iIntValue > 0) {
                    n0Var.f211548c.removeMessages(iIntValue);
                }
                view.clearAnimation();
            }
        }
        p0Var.a();
    }
}
