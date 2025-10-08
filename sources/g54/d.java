package g54;

import b64.f;
import com.tencent.mm.plugin.textstatus.convert.topic.error.TopicErrorLayout;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f236159d;

    /* renamed from: e */
    public final /* synthetic */ TopicErrorLayout f236160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TopicErrorLayout topicErrorLayout, Continuation continuation) {
        super(2, continuation);
        this.f236160e = topicErrorLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f236160e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f236159d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (f fVar : r44.f0.f341985a.H().n(tf1.a.a())) {
                int i17 = fVar.field_state;
                if (i17 == 5 || i17 == 6) {
                    m2.j("MicroMsg.TopicErrorLayout", "index:" + arrayList.size() + " info:" + fVar, null);
                    arrayList.add(fVar);
                }
            }
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            c cVar = new c(this.f236160e, arrayList, null);
            this.f236159d = 1;
            if (kotlinx.coroutines.l.g(f3Var, cVar, this) == aVar) {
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
