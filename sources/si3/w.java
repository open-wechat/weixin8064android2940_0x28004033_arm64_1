package si3;

import android.media.ImageReader;
import android.view.Surface;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f356644d;

    /* renamed from: e */
    public final /* synthetic */ n0 f356645e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356645e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f356645e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356644d;
        n0 n0Var = this.f356645e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n0Var.m();
            am0.j jVar = n0Var.f356601o.f356633b;
            int i17 = jVar.f4312a;
            int i18 = jVar.f4313b;
            this.f356644d = 1;
            if (n0Var.e(i17, i18, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        em0.h hVar = n0Var.f356599m;
        if (hVar != null) {
            ImageReader imageReader = n0Var.f356602p;
            kotlin.jvm.internal.o.d(imageReader);
            Surface surface = imageReader.getSurface();
            kotlin.jvm.internal.o.f(surface, "getSurface(...)");
            hVar.z(surface, new Integer(n0Var.f356601o.f356633b.f4312a), new Integer(n0Var.f356601o.f356633b.f4313b));
        }
        return oh5.f0.f319900a;
    }
}
