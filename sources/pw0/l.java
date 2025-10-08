package pw0;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes13.dex */
public final class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f331193d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f331194e;

    /* renamed from: f */
    public final /* synthetic */ Context f331195f;

    /* renamed from: g */
    public final /* synthetic */ SubscribeMsgRequestResult f331196g;

    public l(r rVar, di5.a aVar, Context context, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        this.f331193d = rVar;
        this.f331194e = aVar;
        this.f331195f = context;
        this.f331196g = subscribeMsgRequestResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        r rVar = this.f331193d;
        g0 g0Var = rVar.f331212k;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        this.f331194e.invoke();
        mw0.i iVarA = mw0.l.f307374a.a("name_biz");
        if (iVarA != null) {
            String bizUsername = rVar.f331204c;
            String nickname = this.f331196g.f67663f;
            Context context = this.f331195f;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
            kotlin.jvm.internal.o.g(nickname, "nickname");
            iVarA.c(context, 3, bizUsername, nickname, null);
        }
    }
}
