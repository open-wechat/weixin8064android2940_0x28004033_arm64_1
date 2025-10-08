package p62;

import android.graphics.Bitmap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324887e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324887e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k4(this.f324887e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324886d;
        l8 l8Var = this.f324887e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324886d = 1;
            obj = l8.C3(l8Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strKa = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Ka();
        com.tencent.mm.sdk.platformtools.x.z0((Bitmap) obj, 80, Bitmap.CompressFormat.JPEG, strKa, true);
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        b32.s1 s1Var = l8Var.f324934r1;
        ((dz0.w6) f5Var).Yf(strKa, s1Var != null ? s1Var.O0() : "", l8Var.getContext());
        return oh5.f0.f319900a;
    }
}
