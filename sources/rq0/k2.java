package rq0;

import kotlin.Result;

/* loaded from: classes6.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f348080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(kotlinx.coroutines.q qVar) {
        super(1);
        this.f348080d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((kotlinx.coroutines.r) this.f348080d).resumeWith(Result.m311constructorimpl((String) obj));
        return oh5.f0.f319900a;
    }
}
