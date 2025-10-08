package bz1;

import com.tencent.mm.autogen.events.ExtStartSnsServerAndCallbackOnFpSetSizeEvent;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderSNS;
import com.tencent.mm.storage.d3;
import dl.u8;

/* loaded from: classes14.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f18711d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xo4.b f18712e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderSNS f18713f;

    public l(ExtControlProviderSNS extControlProviderSNS, d3 d3Var, xo4.b bVar) {
        this.f18713f = extControlProviderSNS;
        this.f18711d = d3Var;
        this.f18712e = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtStartSnsServerAndCallbackOnFpSetSizeEvent extStartSnsServerAndCallbackOnFpSetSizeEvent = new ExtStartSnsServerAndCallbackOnFpSetSizeEvent();
        u8 u8Var = extStartSnsServerAndCallbackOnFpSetSizeEvent.f51558g;
        u8Var.f214213a = 1;
        u8Var.f214214b = this.f18711d.h1();
        ExtControlProviderSNS extControlProviderSNS = this.f18713f;
        u8Var.f214215c = extControlProviderSNS.f94374o;
        u8Var.f214216d = extControlProviderSNS.f94375p;
        u8Var.f214217e = new k(this);
        extStartSnsServerAndCallbackOnFpSetSizeEvent.e();
    }
}
