package pw0;

import android.content.Context;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.lang.ref.WeakReference;
import uw0.y1;

/* loaded from: classes13.dex */
public final class j implements mw0.j {

    /* renamed from: a */
    public final /* synthetic */ r f331191a;

    public j(r rVar) {
        this.f331191a = rVar;
    }

    @Override // mw0.j
    public void a(String bizUsername, SubscribeMsgRequestResult result) {
        Context context;
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.BrandSubscribeMsgRequestController", "doSubscribeMsg success bizUsername: %s, template size: %d", bizUsername, Integer.valueOf(result.f67665h.size()));
        r rVar = this.f331191a;
        WeakReference weakReference = rVar.f331202a;
        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
            return;
        }
        rVar.a(context, rVar.f331203b, result);
    }

    @Override // mw0.j
    public void j(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.e("MicroMsg.BrandSubscribeMsgRequestController", "doSubscribeMsg onError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        r rVar = this.f331191a;
        a aVar = rVar.f331209h;
        if (aVar != null) {
            int i18 = rVar.f331203b;
            if (!(errMsg.length() > 0)) {
                errMsg = "subscribe failed";
            }
            ((y1) aVar).a(i18, CodecError.CONFIG_SURFACE_NULL, errMsg);
        }
    }
}
