package hn1;

import di5.p;
import java.io.BufferedReader;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes12.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f263420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f263420d = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f263420d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        BufferedReader bufferedReader = this.f263420d.f263423c;
        if (bufferedReader != null) {
            bufferedReader.close();
            return f0.f319900a;
        }
        o.o("reader");
        throw null;
    }
}
