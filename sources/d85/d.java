package d85;

import di5.p;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;

/* loaded from: classes8.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d */
    public Object f209084d;

    /* renamed from: e */
    public int f209085e;

    /* renamed from: f */
    public final /* synthetic */ k f209086f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f209086f = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f209086f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object obj2;
        Object obj3 = uh5.a.f373049d;
        int i16 = this.f209085e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            it = n0.D0(this.f209086f.f209095d, new c()).iterator();
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f209084d;
            ResultKt.throwOnFailure(obj);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj2 = f0.f319900a;
            if (!zHasNext) {
                return obj2;
            }
            b bVar = (b) it.next();
            this.f209084d = it;
            this.f209085e = 1;
            th5.l lVar = bVar.f209082b;
            if (lVar != null) {
                Object objG = kotlinx.coroutines.l.g(lVar, new a(bVar, null), this);
                if (objG == uh5.a.f373049d) {
                    obj2 = objG;
                }
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    bVar.f209081a.close();
                    Result.m311constructorimpl(obj2);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
            }
        } while (obj2 != obj3);
        return obj3;
    }
}
