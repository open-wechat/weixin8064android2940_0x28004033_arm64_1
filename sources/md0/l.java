package md0;

import bd0.p1;
import bd0.r0;
import com.tencent.mm.flutter.ui.FlutterViewEngine;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f303907d;

    /* renamed from: e */
    public final /* synthetic */ FlutterViewEngine f303908e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FlutterViewEngine flutterViewEngine, Continuation continuation) {
        super(2, continuation);
        this.f303908e = flutterViewEngine;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f303908e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303907d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FlutterViewEngine flutterViewEngine = this.f303908e;
            p1 p1Var = flutterViewEngine.f64135g;
            r0 r0Var = flutterViewEngine.f64132d;
            this.f303907d = 1;
            if (p1Var.h(r0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
