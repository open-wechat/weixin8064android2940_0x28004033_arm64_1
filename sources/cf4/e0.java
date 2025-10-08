package cf4;

import android.app.Activity;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.request.APMidasGoodsRequest;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import ef4.h4;
import ef4.i4;
import rg0.j1;
import wq4.b05;
import wq4.gy6;
import wq4.ra4;

/* loaded from: classes10.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final ge4.m f23416a;

    /* renamed from: b, reason: collision with root package name */
    public r3 f23417b;

    public e0(ge4.m parameter) {
        kotlin.jvm.internal.o.g(parameter, "parameter");
        this.f23416a = parameter;
    }

    public static final void a(e0 e0Var, b05 b05Var) {
        e0Var.getClass();
        APMidasGoodsRequest aPMidasGoodsRequest = new APMidasGoodsRequest();
        ra4 ra4Var = b05Var.f395205d;
        aPMidasGoodsRequest.offerId = ra4Var.f408919d;
        aPMidasGoodsRequest.openId = ra4Var.f408920e;
        aPMidasGoodsRequest.openKey = ra4Var.f408921f;
        aPMidasGoodsRequest.sessionId = ra4Var.f408922g;
        aPMidasGoodsRequest.sessionType = ra4Var.f408923h;
        aPMidasGoodsRequest.f34553pf = ra4Var.f408924i;
        aPMidasGoodsRequest.pfKey = ra4Var.f408925m;
        aPMidasGoodsRequest.goodsTokenUrl = b05Var.f395207f;
        ge4.m mVar = e0Var.f23416a;
        Activity activity = mVar.f237869a;
        e0Var.f23417b = r3.g(activity, activity.getString(R.string.ggc), false, 3, null);
        APMidasPayAPI.launchPaySign(mVar.f237869a, aPMidasGoodsRequest, new z(e0Var));
    }

    public final void b() {
        ge4.m mVar = this.f23416a;
        b05 b05Var = new b05();
        try {
            b05Var.parseFrom(mVar.f237870b);
            if (b05Var.f395209h == null) {
                c(b05Var);
                return;
            }
            m2.j("WeCoinSubscribeLogic", "intercept", null);
            ff4.h.f(mVar.f237869a, b05Var.f395209h, new y(this, b05Var));
        } catch (Exception e16) {
            m2.e("WeCoinSubscribeLogic", "parse failed, exception: " + e16.getMessage(), null);
            mVar.f237871c.invoke(new ge4.n(ge4.p.f237874d));
        }
    }

    public final void c(b05 b05Var) {
        m2.j("WeCoinSubscribeLogic", "showAgreement", null);
        gy6 agreement_half_page = b05Var.f395208g;
        ge4.m mVar = this.f23416a;
        if (agreement_half_page == null) {
            mVar.f237871c.invoke(new ge4.n(ge4.p.f237874d));
            return;
        }
        Activity activity = mVar.f237869a;
        kotlin.jvm.internal.o.f(agreement_half_page, "agreement_half_page");
        new h4(activity, new i4(agreement_half_page, new a0(this, b05Var), new b0(this))).f220989c.q();
    }

    public final void d() {
        if (((df4.y) ((af4.i) j1.s(af4.i.class))).c()) {
            m2.j("WeCoinSubscribeLogic", "already auth", null);
            b();
        } else {
            m2.j("WeCoinSubscribeLogic", "start auth", null);
            ((df4.y) ((af4.i) j1.s(af4.i.class))).f(this.f23416a.f237869a, new c0(this));
        }
    }
}
