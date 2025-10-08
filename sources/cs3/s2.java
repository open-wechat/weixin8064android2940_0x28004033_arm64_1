package cs3;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import h21.f5;

/* loaded from: classes4.dex */
public final class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f205837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f205839f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f205840g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f205841h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f205842i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f205843m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f205844n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f205845o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f205846p;

    public s2(Context context, String str, String str2, String str3, int i16, String str4, String str5, String str6, String str7, String str8) {
        this.f205837d = context;
        this.f205838e = str;
        this.f205839f = str2;
        this.f205840g = str3;
        this.f205841h = i16;
        this.f205842i = str4;
        this.f205843m = str5;
        this.f205844n = str6;
        this.f205845o = str7;
        this.f205846p = str8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$doEnterChattingOnMainThread$1");
        Context context = this.f205837d;
        String str = this.f205840g;
        int i16 = this.f205841h;
        String str2 = this.f205842i;
        String str3 = this.f205843m;
        String str4 = this.f205844n;
        String str5 = this.f205845o;
        SnsMethodCalculate.markStartTimeMs("access$doEnterChatting", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
        SnsMethodCalculate.markStartTimeMs("doEnterChatting", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
        f5 f5Var = new f5();
        f5Var.f258179a = this.f205839f;
        String str6 = this.f205838e;
        f5Var.f258182d = str6;
        f5Var.f258183e = "";
        f5Var.f258184f = "";
        f5Var.f258186h = 0;
        f5Var.f258185g = 0;
        f5Var.f258187i = "";
        f5Var.f258188j = 14;
        f5Var.f258189k = "";
        f5Var.f258190l = "";
        WxaExposedParams wxaExposedParamsA = f5Var.a();
        AdLandingPageChattingTask adLandingPageChattingTask = new AdLandingPageChattingTask();
        String str7 = this.f205846p;
        if (wk5.n0.K(str7)) {
            str7 = str6;
        }
        adLandingPageChattingTask.f155263g = str7;
        adLandingPageChattingTask.f155264h = "";
        adLandingPageChattingTask.f155262f = str;
        adLandingPageChattingTask.f155265i = new r2(adLandingPageChattingTask, wxaExposedParamsA, str, context, str5, i16, str2, str4, str3);
        adLandingPageChattingTask.d();
        SnsMethodCalculate.markEndTimeMs("doEnterChatting", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
        SnsMethodCalculate.markEndTimeMs("access$doEnterChatting", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$doEnterChattingOnMainThread$1");
    }
}
