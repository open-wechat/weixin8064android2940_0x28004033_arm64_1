package gd0;

import di5.l;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f237502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kotlinx.coroutines.q qVar) {
        super(1);
        this.f237502d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Result.Companion companion = Result.INSTANCE;
        ((r) this.f237502d).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Failed to get finders: error code is " + iIntValue))));
        return f0.f319900a;
    }
}
