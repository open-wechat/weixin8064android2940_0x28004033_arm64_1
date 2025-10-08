package is3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.df5;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f272341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df5 f272343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar, int i16, df5 df5Var) {
        super(1);
        this.f272341d = lVar;
        this.f272342e = i16;
        this.f272343f = df5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1$2");
        try {
            this.f272341d.hashCode();
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        m2.j("IPCCgiRequestHelper", "requestCgiAsync canceled " + this.f272342e + ' ' + this.f272343f, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.handler.RedPacketCoverUrlHandler$suspendGetRedPacketCoverUrl$$inlined$requestCgiAsync$1$2");
        return f0Var;
    }
}
