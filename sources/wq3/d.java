package wq3;

import android.animation.Animator;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import uq3.r;
import uq3.s;
import uq3.w;

/* loaded from: classes4.dex */
public final class d implements vq3.a {

    /* renamed from: a, reason: collision with root package name */
    public Context f394304a;

    /* renamed from: b, reason: collision with root package name */
    public MMPAGView f394305b;

    /* renamed from: c, reason: collision with root package name */
    public s f394306c;

    /* renamed from: d, reason: collision with root package name */
    public Animator.AnimatorListener f394307d;

    /* renamed from: e, reason: collision with root package name */
    public int f394308e;

    /* renamed from: h, reason: collision with root package name */
    public int f394311h;

    /* renamed from: i, reason: collision with root package name */
    public long f394312i;

    /* renamed from: f, reason: collision with root package name */
    public String f394309f = "";

    /* renamed from: g, reason: collision with root package name */
    public final a f394310g = new a(this);

    /* renamed from: j, reason: collision with root package name */
    public int f394313j = Integer.MAX_VALUE;

    /* renamed from: k, reason: collision with root package name */
    public final b f394314k = new b(this);

    public static final /* synthetic */ MMPAGView c(d dVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMPAGAnimView$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        MMPAGView mMPAGView = dVar.f394305b;
        SnsMethodCalculate.markEndTimeMs("access$getMPAGAnimView$p", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        return mMPAGView;
    }

    @Override // vq3.a
    public void a(Context context, w wVar, ViewGroup viewGroup, Animator.AnimatorListener animatorListener) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        o.g(context, "context");
        this.f394304a = context;
        s sVar = wVar != null ? wVar.pagThemeAnimInfo : null;
        this.f394306c = sVar;
        this.f394307d = animatorListener;
        if (viewGroup == null || sVar == null) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        MMPAGView mMPAGView = new MMPAGView(context);
        mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
        this.f394305b = mMPAGView;
        mMPAGView.setScaleMode(3);
        mMPAGView.a(this.f394310g);
        mMPAGView.b(this.f394314k);
        viewGroup.addView(mMPAGView, new ViewGroup.LayoutParams(-1, -1));
        SnsMethodCalculate.markEndTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023b  */
    @Override // vq3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq3.d.b():void");
    }

    public final String d(r rVar) {
        SnsMethodCalculate.markStartTimeMs("checkLocalPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkLocalPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            return "";
        }
        String strB = l0.b(rVar.pagUrl, rVar.f375013a);
        SnsMethodCalculate.markEndTimeMs("checkLocalPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        return strB;
    }

    public final void e(r rVar) {
        SnsMethodCalculate.markStartTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            return;
        }
        String str = rVar.pagUrl;
        if (str == null || str.length() == 0) {
            m2.j("PagAnimScene", "downloadPagFile, url is empty", null);
            SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
            return;
        }
        m2.j("PagAnimScene", "downloadPagFile, url=" + rVar.pagUrl, null);
        l0.a(rVar.pagUrl);
        SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
    }

    public final void f(int i16) {
        SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        g0.INSTANCE.y(2029, i16);
        SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
    }

    @Override // vq3.a
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
        m2.j("PagAnimScene", "onDestroy", null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.animproxy.scene.PagAnimScene");
    }
}
