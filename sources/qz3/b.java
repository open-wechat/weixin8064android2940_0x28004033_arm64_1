package qz3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.yk;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.e0;
import java.util.Locale;
import rg0.j1;
import vn.w0;

/* loaded from: classes4.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f341223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(0);
        this.f341223d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$autoPlay$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$autoPlay$2");
        SnsMethodCalculate.markStartTimeMs("access$refreshAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        d dVar = this.f341223d;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("refreshAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_video_autoplay, 0) == 1;
        String strM = w0.m();
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = strM.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_sns_video_autoplay_disable_device, "", true);
        if (!x8.K0(strFa)) {
            kotlin.jvm.internal.o.d(strFa);
            if (wk5.n0.y(strFa, lowerCase, false)) {
                m2.j("MicroMsg.Improve.AutoPlayUtil", "model %s is hit, expt:%s", lowerCase, strFa);
                z16 = false;
            }
        }
        if (z16) {
            yk ykVarB = dVar.b();
            ykVarB.getClass();
            SnsMethodCalculate.markStartTimeMs("is2GOr3G", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            int i16 = ykVarB.f161746b;
            boolean z17 = i16 == 2 || i16 == 3;
            SnsMethodCalculate.markEndTimeMs("is2GOr3G", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            if (z17) {
                m2.j("MicroMsg.Improve.AutoPlayUtil", "2G/3G autoplay false", null);
            } else {
                yk ykVarB2 = dVar.b();
                ykVarB2.getClass();
                SnsMethodCalculate.markStartTimeMs("isWifi", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                zBooleanValue = ykVarB2.f161746b == 5;
                SnsMethodCalculate.markEndTimeMs("isWifi", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                if (zBooleanValue) {
                    m2.j("MicroMsg.Improve.AutoPlayUtil", "wifi autoplay true", null);
                    zBooleanValue = true;
                } else {
                    Object objM = j1.u().d().m(y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, Boolean.TRUE);
                    kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                    zBooleanValue = ((Boolean) objM).booleanValue();
                }
            }
        } else {
            m2.j("MicroMsg.Improve.AutoPlayUtil", "autoPlay DynamicConfig false", null);
            zBooleanValue = z16;
        }
        m2.j("MicroMsg.Improve.AutoPlayUtil", "autoPlay:%s", Boolean.valueOf(zBooleanValue));
        SnsMethodCalculate.markEndTimeMs("refreshAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        SnsMethodCalculate.markEndTimeMs("access$refreshAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$autoPlay$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$autoPlay$2");
        return boolValueOf;
    }
}
