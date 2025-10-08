package eo0;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.o34;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f222441d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Continuation continuation) {
        super(1);
        this.f222441d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f222441d.resumeWith(Result.m311constructorimpl((o34) obj));
        return f0.f319900a;
    }
}
