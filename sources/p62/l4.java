package p62;

import android.graphics.Bitmap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324913e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324913e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l4(this.f324913e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324912d;
        l8 l8Var = this.f324913e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324912d = 1;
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
        l8Var.getClass();
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(l8Var.getActivity(), strKa, new b5(l8Var));
        return oh5.f0.f319900a;
    }
}
