package df4;

import android.app.Activity;
import android.content.Context;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.request.APMidasGameRequest;
import com.tencent.midas.api.request.APMidasGoodsRequest;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.model.MidasPayLogCallbackImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.UUID;
import rd5.t0;
import wq4.a05;
import wq4.ra4;
import wq4.zz4;

/* loaded from: classes10.dex */
public final class i0 {

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f210986e = b0.f210945a;

    /* renamed from: a, reason: collision with root package name */
    public ra4 f210987a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f210988b;

    /* renamed from: c, reason: collision with root package name */
    public r3 f210989c;

    /* renamed from: d, reason: collision with root package name */
    public bf4.h f210990d;

    public i0(kotlin.jvm.internal.i iVar) {
        APMidasPayAPI.setLogCallback(MidasPayLogCallbackImpl.class);
    }

    public final void a(Context context, ra4 ra4Var) {
        m2.j("MicroMsg.WeCoinMidasInitializer", "is midas sdk already initialized: " + this.f210988b, null);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wecoin_init_midas_sdk_once, 1);
        m2.j("MicroMsg.WeCoinUtils", "isMidasInitOnceABTest, %s", Integer.valueOf(iSa));
        if ((iSa != 0) && this.f210988b) {
            return;
        }
        APMidasGameRequest aPMidasGameRequest = new APMidasGameRequest();
        aPMidasGameRequest.offerId = ra4Var.f408919d;
        aPMidasGameRequest.openId = ra4Var.f408920e;
        aPMidasGameRequest.openKey = ra4Var.f408921f;
        aPMidasGameRequest.sessionId = ra4Var.f408922g;
        aPMidasGameRequest.sessionType = ra4Var.f408923h;
        aPMidasGameRequest.f34553pf = ra4Var.f408924i;
        aPMidasGameRequest.pfKey = ra4Var.f408925m;
        aPMidasGameRequest.reserv = "enableX5=0";
        APMidasPayAPI.setEnv("release");
        APMidasPayAPI.setLogEnable(false);
        APMidasPayAPI.setLogCallback(MidasPayLogCallbackImpl.class);
        APMidasPayAPI.init(context, aPMidasGameRequest);
        this.f210988b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Context activity, af4.o oVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("MicroMsg.WeCoinMidasInitializer", "initSDK.", null);
        ra4 ra4Var = this.f210987a;
        if (ra4Var == null) {
            ma5.g gVarS = new bf4.d().j().s(new e0(oVar, this, activity));
            if (activity instanceof MMActivity) {
                gVarS.m((c65.b) activity);
                return;
            }
            return;
        }
        m2.j("MicroMsg.WeCoinMidasInitializer", "initSDK already initialized.", null);
        a(activity, ra4Var);
        ((t0) t0.f344539d).B(new d0(oVar));
    }

    public final void c(Activity context, af4.n info) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String str = info.f2918c;
        String str2 = str == null ? string : str;
        f(context, true);
        int iD = ff4.h.d(info.f2916a);
        e(iD, str2, string, 3, 1, 0, "");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 20);
        zz4 zz4Var = new zz4();
        zz4Var.f416518h = info.f2917b;
        zz4Var.f416514d = string;
        zz4Var.f416515e = info.f2921f;
        zz4Var.f416516f = info.f2920e;
        zz4Var.f416521n = info.f2916a;
        zz4Var.f416522o = str2;
        zz4Var.f416517g = info.f2923h;
        zz4Var.f416519i = info.f2926k;
        zz4Var.f416520m = info.f2927l;
        bf4.h hVar = new bf4.h(zz4Var);
        this.f210990d = hVar;
        ma5.g gVarJ = hVar.j();
        if (gVarJ != null) {
            gVarJ.s(new f0(this, context, info, iD, str2, string, zz4Var));
        }
    }

    public final void d(Activity activity, a05 response, String env, af4.n info, String uniqueId) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(uniqueId, "uniqueId");
        if (response.f394340d != null) {
            String str = response.f394342f;
            if (!(str == null || str.length() == 0)) {
                APMidasGoodsRequest aPMidasGoodsRequest = new APMidasGoodsRequest();
                ra4 ra4Var = response.f394340d;
                aPMidasGoodsRequest.offerId = ra4Var.f408919d;
                aPMidasGoodsRequest.openId = ra4Var.f408920e;
                aPMidasGoodsRequest.openKey = ra4Var.f408921f;
                aPMidasGoodsRequest.sessionId = ra4Var.f408922g;
                aPMidasGoodsRequest.sessionType = ra4Var.f408923h;
                aPMidasGoodsRequest.f34553pf = ra4Var.f408924i;
                aPMidasGoodsRequest.pfKey = ra4Var.f408925m;
                aPMidasGoodsRequest.zoneId = "1";
                aPMidasGoodsRequest.goodsTokenUrl = response.f394342f;
                aPMidasGoodsRequest.mpInfo.payChannel = "wechat";
                APMidasPayAPI.setLogEnable(false);
                APMidasPayAPI.setEnv(env);
                aPMidasGoodsRequest.tokenType = 1;
                aPMidasGoodsRequest.prodcutId = info.f2921f;
                aPMidasGoodsRequest.saveValue = response.f394343g;
                int iD = ff4.h.d(info.f2916a);
                String sceneSessionID = info.f2918c;
                kotlin.jvm.internal.o.f(sceneSessionID, "sceneSessionID");
                e(iD, sceneSessionID, uniqueId, 4, 1, 0, "");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 23);
                APMidasPayAPI.launchPay(activity, aPMidasGoodsRequest, new a0(response.f394341e, info, uniqueId));
                return;
            }
        }
        m2.e("MicroMsg.WeCoinMidasInitializer", "rechargeByMidasSDK param error.", null);
    }

    public final void e(int i16, String str, String str2, int i17, int i18, int i19, String str3) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22129, Integer.valueOf(i16), str, str2, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), str3);
    }

    public final void f(Activity activity, boolean z16) {
        r3 r3VarG;
        if (z16) {
            r3VarG = r3.g(activity, activity.getString(R.string.ggc), true, 3, new h0(activity, this));
        } else {
            r3 r3Var = this.f210989c;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            r3VarG = null;
        }
        this.f210989c = r3VarG;
    }
}
