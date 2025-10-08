package is3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f272354a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f272355b = new ConcurrentHashMap();

    public final String a(g gVar) {
        SnsMethodCalculate.markStartTimeMs("makeCoverUrlKey", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler");
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getReceiveUri", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        SnsMethodCalculate.markEndTimeMs("getReceiveUri", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        String str = gVar.f272356a;
        if (str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("makeCoverUrlKey", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler");
            return "";
        }
        SnsMethodCalculate.markStartTimeMs("getReqScene", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        SnsMethodCalculate.markEndTimeMs("getReqScene", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        SnsMethodCalculate.markStartTimeMs("getTwistCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        long j16 = gVar.f272359d;
        SnsMethodCalculate.markEndTimeMs("getTwistCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlRequestParam");
        String strA = z2.a(str + gVar.f272357b + j16 + gVar.f272358c);
        o.f(strA, "getMD5String(...)");
        SnsMethodCalculate.markEndTimeMs("makeCoverUrlKey", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler");
        return strA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(is3.g r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: is3.f.b(is3.g, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
