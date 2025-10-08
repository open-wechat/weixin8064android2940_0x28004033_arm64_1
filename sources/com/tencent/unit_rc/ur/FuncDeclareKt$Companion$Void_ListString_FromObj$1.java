package com.tencent.unit_rc.ur;

import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "reportList", "Loh5/f0;", "invoke", "([Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
/* loaded from: classes14.dex */
public final class FuncDeclareKt$Companion$Void_ListString_FromObj$1 extends q implements l {
    final /* synthetic */ FuncDeclare $funcDeclare;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FuncDeclareKt$Companion$Void_ListString_FromObj$1(FuncDeclare funcDeclare) {
        super(1);
        this.$funcDeclare = funcDeclare;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String[]) obj);
        return f0.f319900a;
    }

    public final void invoke(String[] reportList) {
        o.g(reportList, "reportList");
        this.$funcDeclare.Void_ListString(reportList);
    }
}
