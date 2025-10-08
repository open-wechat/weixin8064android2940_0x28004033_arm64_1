package p62;

import android.graphics.Bitmap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f324774e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(gb gbVar, Continuation continuation) {
        super(2, continuation);
        this.f324774e = gbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g9(this.f324774e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324773d;
        gb gbVar = this.f324774e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324773d = 1;
            obj = gb.B3(gbVar, this);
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
        b32.s1 s1Var = gbVar.H;
        ((dz0.w6) f5Var).Yf(strKa, s1Var != null ? s1Var.O0() : "", gbVar.getContext());
        return oh5.f0.f319900a;
    }
}
