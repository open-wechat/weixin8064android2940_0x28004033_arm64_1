package com.tencent.unit_rc.ur;

import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "languageType", "errorType", "", "msg", "Loh5/f0;", "invoke", "(IILjava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
/* loaded from: classes14.dex */
public final class FuncDeclareKt$Companion$Void_Uint32Uint32String_FromObj$1 extends q implements di5.q {
    final /* synthetic */ FuncDeclare $funcDeclare;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FuncDeclareKt$Companion$Void_Uint32Uint32String_FromObj$1(FuncDeclare funcDeclare) {
        super(3);
        this.$funcDeclare = funcDeclare;
    }

    @Override // di5.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), (String) obj3);
        return f0.f319900a;
    }

    public final void invoke(int i16, int i17, String msg) {
        o.g(msg, "msg");
        this.$funcDeclare.Void_Uint32Uint32String(i16, i17, msg);
    }
}
