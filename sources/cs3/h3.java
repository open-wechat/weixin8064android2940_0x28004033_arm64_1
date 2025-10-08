package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h3 implements fr3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f205777a;

    public h3(di5.l lVar) {
        this.f205777a = lVar;
    }

    @Override // fr3.b
    public final void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice$subscribeLivingNotice$1");
        this.f205777a.invoke(Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice$subscribeLivingNotice$1");
    }
}
