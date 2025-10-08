package com.tencent.mm.minigame;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s implements ue.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f65079a;

    public s(Continuation continuation) {
        this.f65079a = continuation;
    }

    @Override // ue.o
    public final void b(String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(iArr);
        int length = iArr.length;
        int i16 = 0;
        while (true) {
            Continuation continuation = this.f65079a;
            if (i16 >= length) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                return;
            } else {
                if (iArr[i16] != 0) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                    return;
                }
                i16++;
            }
        }
    }
}
