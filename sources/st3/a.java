package st3;

import com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import or4.k;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a */
    public tt3.a f358958a;

    /* renamed from: b */
    public tt3.b f358959b;

    /* renamed from: c */
    public k f358960c;

    public ut3.a a() {
        SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        try {
            ut3.a aVarB = b();
            SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
            return aVarB;
        } catch (Throwable unused) {
            m2.e("SnsAd.IPCRequestBuilder", "there is something invalid in build!", null);
            SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
            return null;
        }
    }

    public final ut3.a b() {
        tt3.b bVar;
        SnsMethodCalculate.markStartTimeMs("buildInner", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        if (this.f358960c == null) {
            k remoteServiceProxy = AdLandingPagesProxy.getInstance().getRemoteServiceProxy();
            this.f358960c = remoteServiceProxy;
            if (remoteServiceProxy == null) {
                m2.s("SnsAd.IPCRequestBuilder", "the remote service proxy is null", null);
                SnsMethodCalculate.markEndTimeMs("buildInner", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
                return null;
            }
        }
        tt3.a aVar = this.f358958a;
        if (aVar == null || this.f358959b != null) {
            if (aVar == null && (bVar = this.f358959b) != null && (bVar instanceof tt3.a)) {
                this.f358958a = (tt3.a) bVar;
            }
        } else if (aVar instanceof tt3.b) {
            this.f358959b = (tt3.b) aVar;
        }
        vt3.b bVar2 = new vt3.b();
        tt3.a aVar2 = this.f358958a;
        SnsMethodCalculate.markStartTimeMs("setClientCall", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        bVar2.f386131b = aVar2;
        SnsMethodCalculate.markEndTimeMs("setClientCall", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        tt3.b bVar3 = this.f358959b;
        SnsMethodCalculate.markStartTimeMs("setServerCall", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        bVar2.f386130a = bVar3;
        SnsMethodCalculate.markEndTimeMs("setServerCall", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        IPCRemoteProxy iPCRemoteProxy = new IPCRemoteProxy(this.f358960c, bVar2);
        SnsMethodCalculate.markStartTimeMs("setRemoteProxy", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        bVar2.f386132c = iPCRemoteProxy;
        SnsMethodCalculate.markEndTimeMs("setRemoteProxy", "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl");
        SnsMethodCalculate.markEndTimeMs("buildInner", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        return bVar2;
    }

    public a c(tt3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("clientCall", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        this.f358958a = aVar;
        SnsMethodCalculate.markEndTimeMs("clientCall", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        return this;
    }

    public a d(tt3.b bVar) {
        SnsMethodCalculate.markStartTimeMs("serverCall", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        this.f358959b = bVar;
        SnsMethodCalculate.markEndTimeMs("serverCall", "com.tencent.mm.plugin.sns.ad.remote.IPCRequestBuilder");
        return this;
    }
}
