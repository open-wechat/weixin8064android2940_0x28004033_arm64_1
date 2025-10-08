package gd0;

import di5.l;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import oh5.f0;
import wq4.mj6;

/* loaded from: classes9.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f237501d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(kotlinx.coroutines.q qVar) {
        super(1);
        this.f237501d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mj6 resp = (mj6) obj;
        o.g(resp, "resp");
        ((r) this.f237501d).resumeWith(Result.m311constructorimpl(resp));
        return f0.f319900a;
    }
}
