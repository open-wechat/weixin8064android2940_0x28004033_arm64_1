package nx;

import android.content.Context;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f314953d;

    /* renamed from: e */
    public final /* synthetic */ l f314954e;

    /* renamed from: f */
    public final /* synthetic */ Context f314955f;

    /* renamed from: g */
    public final /* synthetic */ String f314956g;

    /* renamed from: h */
    public final /* synthetic */ i8 f314957h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Context context, String str, i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f314954e = lVar;
        this.f314955f = context;
        this.f314956g = str;
        this.f314957h = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f314954e, this.f314955f, this.f314956g, this.f314957h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f314953d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f314953d = 1;
            if (this.f314954e.Na(this.f314955f, this.f314956g, this.f314957h, this) == aVar) {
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
