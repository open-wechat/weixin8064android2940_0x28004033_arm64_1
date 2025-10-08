package nx;

import android.content.Context;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f314947d;

    /* renamed from: e */
    public final /* synthetic */ l f314948e;

    /* renamed from: f */
    public final /* synthetic */ Context f314949f;

    /* renamed from: g */
    public final /* synthetic */ String f314950g;

    /* renamed from: h */
    public final /* synthetic */ i8 f314951h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Context context, String str, i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f314948e = lVar;
        this.f314949f = context;
        this.f314950g = str;
        this.f314951h = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f314948e, this.f314949f, this.f314950g, this.f314951h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f314947d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f314947d = 1;
            if (this.f314948e.Ma(this.f314949f, this.f314950g, this.f314951h, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
