package lu4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f300756d;

    /* renamed from: e */
    public final /* synthetic */ String f300757e;

    /* renamed from: f */
    public final /* synthetic */ u2 f300758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f300757e = str;
        this.f300758f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f300757e, this.f300758f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300756d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f300756d = 1;
            m2.j("PlatformOp", "getAvatarBitmap() called with: userName = " + this.f300757e, null);
            if (aVar == null) {
                return aVar;
            }
            obj = null;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.f300758f.setValue(new d2.a(a2.e.b(bitmap), 0L, 0L, 6, null));
        }
        return f0.f319900a;
    }
}
