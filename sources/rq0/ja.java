package rq0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f348074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(Continuation continuation) {
        super(0);
        this.f348074d = continuation;
    }

    @Override // di5.a
    public Object invoke() {
        Result.Companion companion = Result.INSTANCE;
        this.f348074d.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        return oh5.f0.f319900a;
    }
}
