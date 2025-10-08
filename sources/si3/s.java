package si3;

import android.media.ImageReader;
import android.view.Surface;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f356625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f356626e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356626e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f356626e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356625d;
        n0 n0Var = this.f356626e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            am0.j jVar = n0Var.f356601o.f356633b;
            int i17 = jVar.f4312a;
            int i18 = jVar.f4313b;
            this.f356625d = 1;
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
