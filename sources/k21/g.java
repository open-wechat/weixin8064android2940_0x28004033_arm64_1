package k21;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingAddHistoryRecordIPCData;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingEnterFullscreenIPCData;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingUpdateRecordIPCData;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g {

    /* renamed from: b */
    public final k6 f285772b;

    /* renamed from: c */
    public j f285773c = j.NOT_STARTED;

    /* renamed from: d */
    public final LinkedList f285774d = new LinkedList();

    /* renamed from: a */
    public final f f285771a = new c0();

    /* renamed from: e */
    public final c f285775e = new c(this);

    public g(k6 k6Var) {
        this.f285772b = k6Var;
    }

    public final void a() {
        CustomLoadingAddHistoryRecordIPCData customLoadingAddHistoryRecordIPCData = new CustomLoadingAddHistoryRecordIPCData();
        customLoadingAddHistoryRecordIPCData.f73124d = this.f285772b.f70470m;
        customLoadingAddHistoryRecordIPCData.f73125e = this.f285772b.f70472o.f72851g;
        customLoadingAddHistoryRecordIPCData.f73126f = this.f285772b.a0().f72862a2.f83046h;
        customLoadingAddHistoryRecordIPCData.f73127g = this.f285772b.a0().f72862a2.f83042d;
        d0.d(a3.f181961b, customLoadingAddHistoryRecordIPCData, i.class, new g$$a());
    }

    public void b() {
        j jVar = this.f285773c;
        j jVar2 = j.DESTROYED;
        if (jVar != jVar2) {
            c0 c0Var = (c0) this.f285772b.f79178z2.f285771a;
            c0Var.getClass();
            m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onDestroy", null);
            ConstraintLayout constraintLayout = c0Var.f285761e;
            if (constraintLayout != null) {
                constraintLayout.removeAllViews();
            }
            aa0.r rVar = (aa0.r) n0.c(aa0.r.class);
            String appId = c0Var.f285759c;
            z90.n nVar = (z90.n) rVar;
            synchronized (nVar) {
                kotlin.jvm.internal.o.g(appId, "appId");
                m2.j("MicroMsg.MagicGameLoadingFeatureService", "[gameload] biz stop ".concat(appId), null);
                g34.e eVar = nVar.f442872d;
                if (eVar != null) {
                    m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "removeFrameSetView", null);
                    MagicSclViewContainer magicSclViewContainer = eVar.A;
                    if (magicSclViewContainer != null) {
                        magicSclViewContainer.e();
                    }
                    eVar.A = null;
                }
                nVar.da("stop", appId, "");
                if (nVar.f442873e.decrementAndGet() <= 0) {
                    m2.j("MicroMsg.MagicGameLoadingFeatureService", "[gameload] stop reference < 0", null);
                    nVar.f442873e.set(0);
                    nVar.aa();
                }
            }
            ViewGroup viewGroup = c0Var.f285760d;
            ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
            if (parent instanceof ViewGroup) {
                m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] removeView", null);
                ViewGroup viewGroup2 = c0Var.f285760d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                ((ViewGroup) parent).removeView(c0Var.f285760d);
            }
            c0Var.f285757a.dead();
            this.f285773c = jVar2;
        }
    }

    public void c() {
        if (this.f285773c.ordinal() >= 2) {
            return;
        }
        this.f285773c = j.ENTERING_FULL_SCREEN;
        f fVar = this.f285771a;
        c0 c0Var = (c0) fVar;
        c0Var.getClass();
        m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onStartFullScreen", null);
        ((z90.n) ((aa0.r) n0.c(aa0.r.class))).da("fullScreenStart", c0Var.f285759c, "");
        c0 c0Var2 = (c0) fVar;
        c0Var2.getClass();
        m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onRotationStart", null);
        ((z90.n) ((aa0.r) n0.c(aa0.r.class))).da("rotationStart", c0Var2.f285759c, "");
        CustomLoadingEnterFullscreenIPCData customLoadingEnterFullscreenIPCData = new CustomLoadingEnterFullscreenIPCData();
        k6 k6Var = this.f285772b;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        customLoadingEnterFullscreenIPCData.f73128d = appBrandInitConfigWCA0;
        appBrandInitConfigWCA0.f28798p0 = true;
        customLoadingEnterFullscreenIPCData.f73129e = k6Var.H1();
        d0.d(z9.f182649a, customLoadingEnterFullscreenIPCData, k.class, new g$$a());
    }

    public void d() {
        CustomLoadingUpdateRecordIPCData customLoadingUpdateRecordIPCData = new CustomLoadingUpdateRecordIPCData();
        customLoadingUpdateRecordIPCData.f73131e = this.f285772b.f70470m;
        customLoadingUpdateRecordIPCData.f73132f = this.f285772b.f70472o.f72851g;
        customLoadingUpdateRecordIPCData.f73130d = this.f285773c.ordinal() >= 2;
        d0.d(a3.f181961b, customLoadingUpdateRecordIPCData, l.class, new g$$a());
    }
}
