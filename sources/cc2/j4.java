package cc2;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22352d;

    /* renamed from: e, reason: collision with root package name */
    public int f22353e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f22354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p8 f22355g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22355g = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j4 j4Var = new j4(this.f22355g, continuation);
        j4Var.f22354f = ((Boolean) obj).booleanValue();
        return j4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j4) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22353e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22354f;
            p8 p8Var = this.f22355g;
            com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "check: " + z16, null);
            this.f22352d = p8Var;
            this.f22354f = z16;
            this.f22353e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(TPMediaCodecProfileLevel.HEVCHighTierLevel62, z16, true, new i4(p8Var, z16, new us4.n(rVar)));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
