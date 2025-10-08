package com.tencent.kinda.framework.kindalite;

import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class KindaLiteUseCase$fsm$1 extends q implements a {
    final /* synthetic */ KindaLiteUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KindaLiteUseCase$fsm$1(KindaLiteUseCase kindaLiteUseCase) {
        super(0);
        this.this$0 = kindaLiteUseCase;
    }

    @Override // di5.a
    public final String invoke() {
        return this.this$0.sessionId;
    }
}
