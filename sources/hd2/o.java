package hd2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f260663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f260664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ImageView imageView, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f260663d = imageView;
        this.f260664e = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f260663d, this.f260664e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f260663d.setImageBitmap(this.f260664e);
        return f0.f319900a;
    }
}
