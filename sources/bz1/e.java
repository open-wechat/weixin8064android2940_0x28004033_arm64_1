package bz1;

import com.tencent.mm.autogen.events.ExtNetSceneSendMsgEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.ext.key.AESUtil;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderMsg;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import dl.k8;
import dl.l8;
import nt0.b2;
import nt0.n8;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f18703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f18704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xo4.b f18705f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderMsg f18706g;

    public e(ExtControlProviderMsg extControlProviderMsg, d3 d3Var, String[] strArr, xo4.b bVar) {
        this.f18706g = extControlProviderMsg;
        this.f18703d = d3Var;
        this.f18704e = strArr;
        this.f18705f = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtNetSceneSendMsgEvent extNetSceneSendMsgEvent = new ExtNetSceneSendMsgEvent();
        d3 d3Var = this.f18703d;
        String strH1 = d3Var.h1();
        k8 k8Var = extNetSceneSendMsgEvent.f51548g;
        k8Var.f213386a = strH1;
        k8Var.f213387b = this.f18704e[1];
        k8Var.f213388c = b2.A(d3Var.h1());
        boolean zE = extNetSceneSendMsgEvent.e();
        xo4.b bVar = this.f18705f;
        ExtControlProviderMsg extControlProviderMsg = this.f18706g;
        if (!zE) {
            extControlProviderMsg.k(4);
            bVar.a();
            return;
        }
        l8 l8Var = extNetSceneSendMsgEvent.f51549h;
        n1 n1Var = l8Var.f213489b;
        try {
            n8.e().a(522, new d(this, AESUtil.b(l8Var.f213488a)));
            n8.e().g(n1Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.ExtControlProviderMsg", e16.getMessage(), null);
            m2.n("MicroMsg.ExtControlProviderMsg", e16, "", new Object[0]);
            extControlProviderMsg.k(4);
            bVar.a();
        }
    }
}
