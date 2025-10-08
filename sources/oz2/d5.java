package oz2;

import com.tencent.mm.storage.h7;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f323293d;

    /* renamed from: e */
    public final /* synthetic */ i5 f323294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(i5 i5Var, Continuation continuation) {
        super(2, continuation);
        this.f323294e = i5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d5(this.f323294e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f323293d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            lz2.b bVarA = lz2.a.a();
            i5 i5Var = this.f323294e;
            i5Var.f323337u.append((CharSequence) com.tencent.mm.smiley.w1.ga().sa(((kz2.b) bVarA).g(i5Var.f323335s), true));
            List listJ = ((kz2.b) lz2.a.a()).j(i5Var.f323335s);
            if (listJ != null) {
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    i5Var.A.add(((com.tencent.mm.storage.o3) ((h7) ((oh5.n) i5Var.f323342z).getValue())).n((String) it.next(), true));
                }
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            c5 c5Var = new c5(i5Var, null);
            this.f323293d = 1;
            if (kotlinx.coroutines.l.g(f3Var, c5Var, this) == aVar) {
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
