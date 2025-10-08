package c72;

import android.graphics.Bitmap;
import java.io.File;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ux3;

/* loaded from: classes13.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f20127e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f20127e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f20127e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20126d;
        x xVar = this.f20127e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((h62.g) xVar.business(h62.g.class)).getClass();
            ux3 ux3Var = xVar.f20179r;
            if (ux3Var == null || (string = ux3Var.getString(0)) == null) {
                string = "";
            }
            File fileD3 = ((h62.g) xVar.business(h62.g.class)).D3(string);
            if (fileD3 == null || !fileD3.exists()) {
                xVar.f20183v = true;
            } else {
                this.f20126d = 2;
                if (x.N3(xVar, "setTextBitmap", this) == aVar) {
                    return aVar;
                }
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                zs4.b.g(new o(xVar, bitmap));
            }
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
