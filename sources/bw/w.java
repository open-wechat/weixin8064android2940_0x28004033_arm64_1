package bw;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f18546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f18548f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, int i16, DialogInterface.OnCancelListener onCancelListener, Continuation continuation) {
        super(2, continuation);
        this.f18546d = context;
        this.f18547e = i16;
        this.f18548f = onCancelListener;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f18546d, this.f18547e, this.f18548f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = c4.f198366n;
        b4 b4Var = new b4(this.f18546d);
        b4Var.f198357g = 2;
        b4Var.f198355e = true;
        b4Var.d(this.f18547e);
        b4Var.f198358h = this.f18548f;
        return b4Var.c();
    }
}
