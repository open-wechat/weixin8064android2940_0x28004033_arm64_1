package pr3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class m0 {

    /* renamed from: s */
    public static final a0 f330304s = new a0(null);

    /* renamed from: a */
    public mt3.y f330305a;

    /* renamed from: b */
    public View f330306b;

    /* renamed from: c */
    public ct3.a f330307c;

    /* renamed from: d */
    public final oh5.g f330308d = oh5.h.a(new j0(this));

    /* renamed from: e */
    public final oh5.g f330309e = oh5.h.a(new h0(this));

    /* renamed from: f */
    public final oh5.g f330310f = oh5.h.a(new f0(this));

    /* renamed from: g */
    public final oh5.g f330311g = oh5.h.a(new k0(this));

    /* renamed from: h */
    public final oh5.g f330312h = oh5.h.a(new i0(this));

    /* renamed from: i */
    public final oh5.g f330313i = oh5.h.a(new l0(this));

    /* renamed from: j */
    public final oh5.g f330314j = oh5.h.a(new e0(this));

    /* renamed from: k */
    public final oh5.g f330315k = oh5.h.a(new c0(this));

    /* renamed from: l */
    public final oh5.g f330316l = oh5.h.a(new g0(this));

    /* renamed from: m */
    public final oh5.g f330317m = oh5.h.a(new b0(this));

    /* renamed from: n */
    public final oh5.g f330318n = oh5.h.a(new d0(this));

    /* renamed from: o */
    public boolean f330319o;

    /* renamed from: p */
    public boolean f330320p;

    /* renamed from: q */
    public long f330321q;

    /* renamed from: r */
    public long f330322r;

    public static final /* synthetic */ mt3.y a(m0 m0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getPageParam$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = m0Var.f330305a;
        SnsMethodCalculate.markEndTimeMs("access$getPageParam$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return yVar;
    }

    public static final /* synthetic */ View b(m0 m0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getRootView$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        View view = m0Var.f330306b;
        SnsMethodCalculate.markEndTimeMs("access$getRootView$p", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(float r28, android.widget.FrameLayout r29) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pr3.m0.c(float, android.widget.FrameLayout):void");
    }

    public final Drawable d(Context context, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getActionBarIcon", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        kotlin.jvm.internal.o.g(context, "context");
        Drawable drawable = z16 ? context.getDrawable(R.raw.actionbar_icon_light_back) : context.getDrawable(R.raw.actionbar_icon_light_close);
        SnsMethodCalculate.markEndTimeMs("getActionBarIcon", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return drawable;
    }

    public final i e() {
        SnsMethodCalculate.markStartTimeMs("getAdHalfScreenH5Helper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        i iVar = (i) ((oh5.n) this.f330317m).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdHalfScreenH5Helper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return iVar;
    }

    public final f1 f() {
        SnsMethodCalculate.markStartTimeMs("getAdHalfScreenHelper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        f1 f1Var = (f1) ((oh5.n) this.f330315k).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdHalfScreenHelper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return f1Var;
    }

    public final z g() {
        SnsMethodCalculate.markStartTimeMs("getAdHalfScreenMultipleMaterialHelper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        z zVar = (z) ((oh5.n) this.f330314j).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdHalfScreenMultipleMaterialHelper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return zVar;
    }

    public final u0 h() {
        SnsMethodCalculate.markStartTimeMs("getAdHalfScreenVideoHelper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        u0 u0Var = (u0) ((oh5.n) this.f330310f).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdHalfScreenVideoHelper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return u0Var;
    }

    public final ct3.b i() {
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = this.f330305a;
        ct3.b bVar = null;
        if ((yVar != null ? yVar.g() : null) == h1.f330267e) {
            z zVarG = g();
            zVarG.getClass();
            SnsMethodCalculate.markStartTimeMs("getCurrentMultipleMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
            LinkedList linkedList = zVarG.f330402i;
            if (linkedList.isEmpty()) {
                SnsMethodCalculate.markEndTimeMs("getCurrentMultipleMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
            } else {
                bVar = (ct3.b) linkedList.get(zVarG.f330399f);
                SnsMethodCalculate.markEndTimeMs("getCurrentMultipleMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
            }
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
            return bVar;
        }
        mt3.y yVar2 = this.f330305a;
        if ((yVar2 != null ? yVar2.g() : null) != h1.f330266d) {
            mt3.y yVar3 = this.f330305a;
            if ((yVar3 != null ? yVar3.g() : null) != h1.f330268f) {
                SnsMethodCalculate.markEndTimeMs("getCurrentMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
                return null;
            }
        }
        f1 f1VarF = f();
        if (f1VarF != null) {
            SnsMethodCalculate.markStartTimeMs("getTopMaterialSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
            ct3.b bVar2 = f1VarF.f330254f;
            SnsMethodCalculate.markEndTimeMs("getTopMaterialSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.IAdHalfScreenConfigUI");
            bVar = bVar2;
        }
        SnsMethodCalculate.markEndTimeMs("getCurrentMaterialTopSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return bVar;
    }

    public final View j() {
        SnsMethodCalculate.markStartTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = this.f330305a;
        if ((yVar != null ? yVar.g() : null) == h1.f330267e) {
            z zVarG = g();
            zVarG.getClass();
            SnsMethodCalculate.markStartTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
            ViewGroup viewGroupC = zVarG.c();
            ViewGroup viewGroup = viewGroupC != null ? (ViewGroup) viewGroupC.findViewById(R.id.fcs) : null;
            SnsMethodCalculate.markEndTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
            SnsMethodCalculate.markEndTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
            return viewGroup;
        }
        mt3.y yVar2 = this.f330305a;
        if ((yVar2 != null ? yVar2.g() : null) != h1.f330266d) {
            mt3.y yVar3 = this.f330305a;
            if ((yVar3 != null ? yVar3.g() : null) != h1.f330268f) {
                SnsMethodCalculate.markEndTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
                return null;
            }
        }
        FrameLayout frameLayoutL = l();
        SnsMethodCalculate.markEndTimeMs("getCurrentView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return frameLayoutL;
    }

    public final ViewGroup k() {
        SnsMethodCalculate.markStartTimeMs("getCurrentViewGroup", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = this.f330305a;
        if ((yVar != null ? yVar.g() : null) == h1.f330267e) {
            ViewGroup viewGroupC = g().c();
            SnsMethodCalculate.markEndTimeMs("getCurrentViewGroup", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
            return viewGroupC;
        }
        mt3.y yVar2 = this.f330305a;
        if ((yVar2 != null ? yVar2.g() : null) != h1.f330266d) {
            mt3.y yVar3 = this.f330305a;
            if ((yVar3 != null ? yVar3.g() : null) != h1.f330268f) {
                SnsMethodCalculate.markEndTimeMs("getCurrentViewGroup", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
                return null;
            }
        }
        SnsMethodCalculate.markStartTimeMs("getTopContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f330311g).getValue();
        SnsMethodCalculate.markEndTimeMs("getTopContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        SnsMethodCalculate.markEndTimeMs("getCurrentViewGroup", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return frameLayout;
    }

    public final FrameLayout l() {
        SnsMethodCalculate.markStartTimeMs("getMaterialContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f330312h).getValue();
        SnsMethodCalculate.markEndTimeMs("getMaterialContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return frameLayout;
    }

    public final FrameLayout m() {
        SnsMethodCalculate.markStartTimeMs("getViewPagerContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f330313i).getValue();
        SnsMethodCalculate.markEndTimeMs("getViewPagerContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "notifyH5KeyboardHeight"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            mt3.y r2 = r6.f330305a
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            int r2 = r2.b()
            if (r2 != 0) goto L16
            r2 = r3
            goto L17
        L16:
            r2 = r4
        L17:
            if (r2 != 0) goto L28
            mt3.y r2 = r6.f330305a
            if (r2 == 0) goto L25
            int r2 = r2.b()
            r5 = 5
            if (r2 != r5) goto L25
            goto L26
        L25:
            r3 = r4
        L26:
            if (r3 == 0) goto L40
        L28:
            pr3.i r2 = r6.e()
            r2.getClass()
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r3)
            com.tencent.mm.plugin.webview.ui.tools.widget.y1 r2 = r2.f330273s
            if (r2 == 0) goto L3d
            com.tencent.mm.plugin.webview.ui.tools.widget.n4 r2 = (com.tencent.mm.plugin.webview.ui.tools.widget.n4) r2
            r2.n2(r7, r4)
        L3d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r3)
        L40:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pr3.m0.n(int):void");
    }

    public final void o() {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = this.f330305a;
        if ((yVar != null ? yVar.g() : null) == h1.f330268f) {
            u0 u0VarH = h();
            u0VarH.getClass();
            SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
            AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = u0VarH.f330383d;
            if (adLandingGeneralVideoWrapper != null) {
                adLandingGeneralVideoWrapper.x();
            }
            SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        mt3.y yVar = this.f330305a;
        if ((yVar != null ? yVar.g() : null) == h1.f330268f) {
            u0 u0VarH = h();
            u0VarH.getClass();
            SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
            AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = u0VarH.f330383d;
            if (adLandingGeneralVideoWrapper != null) {
                adLandingGeneralVideoWrapper.A();
            }
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
    }
}
