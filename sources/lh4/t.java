package lh4;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f298234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Continuation continuation) {
        super(1);
        this.f298234d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f298234d.resumeWith(Result.m311constructorimpl((String) obj));
        return f0.f319900a;
    }
}
