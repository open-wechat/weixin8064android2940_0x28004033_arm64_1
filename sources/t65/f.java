package t65;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.l2;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361835d;

    /* renamed from: e */
    public final /* synthetic */ g f361836e;

    /* renamed from: f */
    public final /* synthetic */ String f361837f;

    /* renamed from: g */
    public final /* synthetic */ String f361838g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f361836e = gVar;
        this.f361837f = str;
        this.f361838g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f361836e, this.f361837f, this.f361838g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361835d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.f361836e;
            ((z65.d) ((oh5.n) gVar.f361855g).getValue()).getClass();
            String imagePath = this.f361837f;
            kotlin.jvm.internal.o.g(imagePath, "imagePath");
            String keyword = this.f361838g;
            kotlin.jvm.internal.o.g(keyword, "keyword");
            l2 l2Var = new l2(new z65.c(imagePath, keyword, null));
            e eVar = new e(imagePath, keyword, gVar);
            this.f361835d = 1;
            if (l2Var.a(eVar, this) == aVar) {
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
