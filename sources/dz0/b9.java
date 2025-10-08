package dz0;

import com.tencent.pigeon.mm_foundation.AvatarInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f217084d;

    /* renamed from: e */
    public final /* synthetic */ h9 f217085e;

    /* renamed from: f */
    public final /* synthetic */ String f217086f;

    /* renamed from: g */
    public final /* synthetic */ boolean f217087g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f217088h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(h9 h9Var, String str, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f217085e = h9Var;
        this.f217086f = str;
        this.f217087g = z16;
        this.f217088h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b9(this.f217085e, this.f217086f, this.f217087g, this.f217088h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217084d;
        di5.l lVar = this.f217088h;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                h9 h9Var = this.f217085e;
                String str = this.f217086f;
                boolean z16 = this.f217087g;
                this.f217084d = 1;
                obj = h9.a(h9Var, str, z16, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl((AvatarInfo) obj)));
        } catch (Exception e16) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
        }
        return oh5.f0.f319900a;
    }
}
