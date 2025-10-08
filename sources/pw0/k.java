package pw0;

import android.content.Context;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import uw0.y1;

/* loaded from: classes13.dex */
public final class k implements mw0.j {

    /* renamed from: a */
    public final /* synthetic */ r f331192a;

    public k(r rVar) {
        this.f331192a = rVar;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult result) {
        Context context;
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(result, "result");
        ArrayList arrayList = result.f67665h;
        m2.j("MicroMsg.BrandSubscribeMsgRequestController", "getSubscribeMsgTemplateList onSuccess bizUsername: %s, size: %d", bizUsername, Integer.valueOf(arrayList.size()));
        r rVar = this.f331192a;
        int i16 = rVar.f331203b;
        rVar.getClass();
        if (result.f67677w == 0 && arrayList.isEmpty()) {
            rVar.f331210i = arrayList;
            rVar.f331217p = result.f67672r;
            rVar.f331203b = 2;
            s.f331221a.c(rVar);
            return;
        }
        WeakReference weakReference = rVar.f331202a;
        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
            return;
        }
        rVar.a(context, i16, result);
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.e("MicroMsg.BrandSubscribeMsgRequestController", "getSubscribeMsgTemplateList onError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        r rVar = this.f331192a;
        a aVar = rVar.f331209h;
        if (aVar != null) {
            int i18 = rVar.f331203b;
            if (!(errMsg.length() > 0)) {
                errMsg = "get subscribe msg list failed";
            }
            ((y1) aVar).a(i18, 10002, errMsg);
        }
    }
}
