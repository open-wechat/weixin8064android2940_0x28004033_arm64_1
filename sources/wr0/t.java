package wr0;

import kotlin.Result;
import oh5.f0;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f416774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(kotlinx.coroutines.q qVar) {
        super(1);
        this.f416774d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y result = (y) obj;
        kotlin.jvm.internal.o.g(result, "result");
        ((kotlinx.coroutines.r) this.f416774d).resumeWith(Result.m311constructorimpl(result));
        return f0.f319900a;
    }
}
