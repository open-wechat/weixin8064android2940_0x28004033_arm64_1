package pw0;

import android.content.DialogInterface;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import uw0.y1;

/* loaded from: classes13.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f331167d;

    /* renamed from: e */
    public final /* synthetic */ r f331168e;

    /* renamed from: f */
    public final /* synthetic */ int f331169f;

    public b(SubscribeMsgRequestResult subscribeMsgRequestResult, r rVar, int i16) {
        this.f331167d = subscribeMsgRequestResult;
        this.f331168e = rVar;
        this.f331169f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f331167d;
        int i17 = subscribeMsgRequestResult.f67677w;
        r rVar = this.f331168e;
        if (i17 == 0) {
            a aVar = rVar.f331209h;
            if (aVar != null) {
                ((y1) aVar).b(false, subscribeMsgRequestResult);
                return;
            }
            return;
        }
        a aVar2 = rVar.f331209h;
        if (aVar2 != null) {
            ((y1) aVar2).a(this.f331169f, i17, subscribeMsgRequestResult.f67678x);
        }
    }
}
