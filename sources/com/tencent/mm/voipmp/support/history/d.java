package com.tencent.mm.voipmp.support.history;

import di5.p;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes3.dex */
public final /* synthetic */ class d extends m implements p {
    public d(Object obj) {
        super(2, obj, g.class, "onClickTalker", "onClickTalker(ILcom/tencent/mm/voipmp/support/history/IVoIPHistoryConvertData;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        a p16 = (a) obj2;
        o.g(p16, "p1");
        ((g) this.receiver).B3(iIntValue, p16);
        return f0.f319900a;
    }
}
