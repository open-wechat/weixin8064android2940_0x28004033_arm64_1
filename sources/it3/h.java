package it3;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import b43.z;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import j23.o0;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import jt3.r;
import jt3.s;
import jt3.t;
import jt3.u;
import jt3.w;
import jt3.x;
import jt3.y;
import org.json.JSONException;
import ph5.c0;
import ph5.p1;
import pk0.f0;
import pk0.j0;

/* loaded from: classes8.dex */
public final class h extends j0 {
    public f0 A;

    /* renamed from: x, reason: collision with root package name */
    public b43.q f272395x;

    /* renamed from: y, reason: collision with root package name */
    public FrameLayout f272396y;

    /* renamed from: z, reason: collision with root package name */
    public final Reference f272397z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Activity activity) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f272397z = new WeakReference(activity);
    }

    @Override // l23.e
    public Activity B() {
        SnsMethodCalculate.markStartTimeMs("provideActivity", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        Activity activity = (Activity) this.f272397z.get();
        SnsMethodCalculate.markEndTimeMs("provideActivity", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        return activity;
    }

    @Override // l23.s
    public j23.i E(String containerTag) {
        SnsMethodCalculate.markStartTimeMs("findContainerDelegate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        bk0.l lVar = new bk0.l();
        SnsMethodCalculate.markEndTimeMs("findContainerDelegate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        return lVar;
    }

    @Override // pk0.j0
    public void I() {
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        v.V(new f(this));
        super.I();
        f0 f0Var = this.A;
        if (f0Var != null) {
            f0Var.c();
        }
        g0.INSTANCE.y(1997, 2);
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public String L() {
        SnsMethodCalculate.markStartTimeMs("getBizName", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        SnsMethodCalculate.markEndTimeMs("getBizName", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        return "MagicAdLandPage";
    }

    @Override // pk0.j0
    public void P() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        super.P();
        SnsMethodCalculate.markStartTimeMs("provideSnsAdJsApis", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdJsApiFactory");
        HashSet hashSetB = p1.b(new jt3.a(), new jt3.b(), new jt3.c(), new jt3.n(), new jt3.d(), new jt3.e(), new jt3.f(), new jt3.g(), new jt3.h(), new jt3.i(), new jt3.j(), new jt3.k(), new jt3.l(), new jt3.m(), new jt3.o(), new jt3.p(), new jt3.q(), new r(), new s(), new t(), new u(), new jt3.v(), new w(), new x(), new y());
        hashSetB.addAll(((k5) ((w3) n0.c(w3.class))).ma("MagicAdLandPage"));
        HashSet hashSet = new HashSet();
        SnsMethodCalculate.markEndTimeMs("provideSnsAdJsApis", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdJsApiFactory");
        o0 o0VarAa = ((com.tencent.mm.advertise.impl.jsapi.v) ((ej.j) n0.c(ej.j.class))).aa("MagicAdLandPage");
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        SnsMethodCalculate.markStartTimeMs("getMbJsApiSet", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdJsApiGroup");
        SnsMethodCalculate.markEndTimeMs("getMbJsApiSet", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdJsApiGroup");
        mBBuildConfig.a(ph5.n0.r0(ph5.n0.r0(hashSetB, o0VarAa.f276239a), c0.i(new sk0.g(), new sk0.d(), new sk0.e())));
        HashSet hashSet2 = new HashSet();
        SnsMethodCalculate.markStartTimeMs("getAppBrandJsApi", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdJsApiGroup");
        SnsMethodCalculate.markEndTimeMs("getAppBrandJsApi", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdJsApiGroup");
        hashSet2.addAll(hashSet);
        hashSet2.addAll(o0VarAa.f276240b);
        n4.a(mBBuildConfig, hashSet2);
        b43.q qVar = this.f272395x;
        if (qVar != null) {
            mBBuildConfig.f139139s = qVar;
        }
        f0(mBBuildConfig);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void T(f0 root, nk0.x frameSet, String info) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(info, "info");
        h0(frameSet);
        super.T(root, frameSet, info);
        m2.j("SnsAdMB", "onBind:: info is ".concat(info), null);
        SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void U(nk0.r appContext) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(appContext, "appContext");
        super.U(appContext);
        m2.j("SnsAdMB", "the magic brush scl app context created", null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void V(f0 root) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(root, "root");
        super.V(root);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void W(f0 root) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(root, "root");
        super.W(root);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void X(f0 root, nk0.x frameSet) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onInit", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        h0(frameSet);
        super.X(root, frameSet);
        frameSet.f312501h = new g(frameSet);
        SnsMethodCalculate.markEndTimeMs("onInit", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void Y(f0 root) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(root, "root");
        super.Y(root);
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0
    public void Z(f0 root) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        kotlin.jvm.internal.o.g(root, "root");
        super.Z(root);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0, j23.q
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onMainScriptInjected", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        super.b();
        if (this.f272396y != null) {
            SnsMethodCalculate.markStartTimeMs("evaluate$plugin_sns_release", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
            e0 e0Var = this.f327887g;
            if (e0Var != null) {
                e0.j(e0Var, "mb.switchVConsole(true);", null, 2, null);
            }
            SnsMethodCalculate.markEndTimeMs("evaluate$plugin_sns_release", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        }
        SnsMethodCalculate.markEndTimeMs("onMainScriptInjected", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    public final void h0(nk0.x xVar) {
        SnsMethodCalculate.markStartTimeMs("addCustomViewToMgr", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        MagicSclViewContainer magicSclViewContainer = xVar.f312505l;
        if (magicSclViewContainer == null) {
            m2.e("SnsAdMB", "sclView empty, addCustomView error", null);
            SnsMethodCalculate.markEndTimeMs("addCustomViewToMgr", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
            return;
        }
        if (xVar.f312509p == 0) {
            kotlin.jvm.internal.o.d(magicSclViewContainer);
            int iC = C(magicSclViewContainer);
            xVar.f312509p = iC;
            m2.j("SnsAdMB", "viewId is assigned:" + iC, null);
        } else {
            m2.j("SnsAdMB", "viewId is already assigned:" + xVar.f312509p, null);
        }
        SnsMethodCalculate.markEndTimeMs("addCustomViewToMgr", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    public final void i0(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("launch", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        if (frameLayout != null) {
            this.f272396y = frameLayout;
            r3 r3Var = (r3) n0.c(r3.class);
            Context context = frameLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((r4) r3Var).getClass();
            z zVar = new z(context);
            zVar.a(frameLayout);
            this.f272395x = zVar;
        }
        P();
        g0();
        g0.INSTANCE.y(1997, 1);
        SnsMethodCalculate.markEndTimeMs("launch", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0, j23.q
    public void onCreated() {
        SnsMethodCalculate.markStartTimeMs("onCreated", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        super.onCreated();
        SnsMethodCalculate.markEndTimeMs("onCreated", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        super.onDestroy(i16);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0, j23.q
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        super.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }

    @Override // pk0.j0, j23.q
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
    }
}
