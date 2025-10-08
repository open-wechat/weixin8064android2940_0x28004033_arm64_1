package cc2;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22368d;

    /* renamed from: e */
    public Object f22369e;

    /* renamed from: f */
    public int f22370f;

    /* renamed from: g */
    public /* synthetic */ boolean f22371g;

    /* renamed from: h */
    public final /* synthetic */ p8 f22372h;

    /* renamed from: i */
    public final /* synthetic */ m f22373i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p8 p8Var, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f22372h = p8Var;
        this.f22373i = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f22372h, this.f22373i, continuation);
        kVar.f22371g = ((Boolean) obj).booleanValue();
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22370f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22371g;
            p8 p8Var = this.f22372h;
            com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "check: " + z16, null);
            this.f22368d = p8Var;
            m mVar = this.f22373i;
            this.f22369e = mVar;
            this.f22371g = z16;
            this.f22370f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(TPMediaCodecProfileLevel.HEVCHighTierLevel62, z16, mVar.k(), new j(p8Var, z16, new us4.n(rVar)));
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
