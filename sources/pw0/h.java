package pw0;

import android.content.DialogInterface;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import uw0.y1;

/* loaded from: classes13.dex */
public final class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f331185d;

    /* renamed from: e */
    public final /* synthetic */ r f331186e;

    /* renamed from: f */
    public final /* synthetic */ int f331187f;

    public h(SubscribeMsgRequestResult subscribeMsgRequestResult, r rVar, int i16) {
        this.f331185d = subscribeMsgRequestResult;
        this.f331186e = rVar;
        this.f331187f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f331185d;
        int i17 = subscribeMsgRequestResult.f67677w;
        r rVar = this.f331186e;
        if (i17 == 0) {
            a aVar = rVar.f331209h;
            if (aVar != null) {
                ((y1) aVar).c(subscribeMsgRequestResult);
                return;
            }
            return;
        }
        a aVar2 = rVar.f331209h;
        if (aVar2 != null) {
            ((y1) aVar2).a(this.f331187f, i17, subscribeMsgRequestResult.f67678x);
        }
    }
}
