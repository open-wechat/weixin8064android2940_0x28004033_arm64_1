package com.tencent.mm.plugin.finder.presenter.contract;

import gl.dd;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.j3;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "errType", "errCode", "", "errMsg", "Loh5/f0;", "invoke", "(IILjava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgOperateVM$onReply$1 extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgOperateVM f116062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f116063e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgOperateVM$onReply$1(FinderMsgOperateVM finderMsgOperateVM, j3 j3Var) {
        super(3);
        this.f116062d = finderMsgOperateVM;
        this.f116063e = j3Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        dd ddVar = this.f116063e.f355358d;
        FinderMsgOperateVM.a(this.f116062d, ((Number) obj).intValue(), ((Number) obj2).intValue(), (String) obj3, ddVar);
        return f0.f319900a;
    }
}
