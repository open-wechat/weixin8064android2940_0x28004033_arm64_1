package b25;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import yo.s0;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f11358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f11359e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s0 s0Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f11358d = s0Var;
        this.f11359e = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f11358d, this.f11359e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f11358d.f438063a;
        Context context = this.f11359e;
        if (z16) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.nan);
            b4Var.b(R.raw.icons_filled_done);
            b4Var.c();
        } else {
            int i17 = c4.f198366n;
            b4 b4Var2 = new b4(context);
            b4Var2.f198353c = context.getString(R.string.o66);
            b4Var2.c();
        }
        return oh5.f0.f319900a;
    }
}
