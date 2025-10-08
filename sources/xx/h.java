package xx;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428147d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI, Continuation continuation) {
        super(2, continuation);
        this.f428147d = ecsGiftSendThanksLogicUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f428147d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Context context = a3.f181960a;
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.d(R.string.ncm);
        b4Var.c();
        this.f428147d.finish();
        return f0.f319900a;
    }
}
