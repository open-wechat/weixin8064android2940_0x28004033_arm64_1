package mr0;

import android.graphics.Bitmap;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.sdk.platformtools.x;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rq0.t8;
import rq0.y8;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f306306d;

    /* renamed from: e */
    public final /* synthetic */ m f306307e;

    /* renamed from: f */
    public final /* synthetic */ MJTime f306308f;

    /* renamed from: g */
    public final /* synthetic */ String f306309g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, MJTime mJTime, String str, Continuation continuation) {
        super(2, continuation);
        this.f306307e = mVar;
        this.f306308f = mJTime;
        this.f306309g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f306307e, this.f306308f, this.f306309g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306306d;
        m mVar = this.f306307e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8Var = mVar.f306310a;
            this.f306306d = 1;
            y8Var.getClass();
            obj = kotlinx.coroutines.l.g(y8Var.f348523y, new t8(y8Var, this.f306308f, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            return null;
        }
        float fMin = Math.min(640.0f / bitmap.getWidth(), 640.0f / bitmap.getHeight());
        Bitmap bitmapB0 = x.B0(bitmap, fMin, fMin, true);
        j jVar = new j();
        jVar.d();
        kotlin.jvm.internal.o.d(bitmapB0);
        String strC = jVar.c(bitmapB0);
        jVar.a();
        mVar.f306311b.put(this.f306309g, new lo0.l(mVar.f306310a.a4(), bitmapB0, strC));
        return f0.f319900a;
    }
}
