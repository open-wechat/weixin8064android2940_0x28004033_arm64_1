package sf2;

import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w5 f355541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355542f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(w5 w5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f355541e = w5Var;
        this.f355542f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q5(this.f355541e, this.f355542f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355540d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f355540d = 1;
            this.f355541e.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            String str = this.f355542f;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SetProfileCoverViewModel", "cover file length %d KB", new Long(w6.l(str) / 1024));
            rVar.l(new u5(rVar));
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            im2.e0 e0Var = im2.e0.f270956a;
            kotlin.jvm.internal.o.d(str);
            im2.e0.f270957b.b(new im2.g0(str), new v5(rVar));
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
