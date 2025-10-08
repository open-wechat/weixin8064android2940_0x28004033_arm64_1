package com.tencent.mm.plugin.finder.presenter.contract;

import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.j3;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgOperateVM$onLike$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgOperateVM f116059d;

    /* renamed from: e */
    public final /* synthetic */ boolean f116060e;

    /* renamed from: f */
    public final /* synthetic */ j3 f116061f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgOperateVM$onLike$1(FinderMsgOperateVM finderMsgOperateVM, boolean z16, j3 j3Var) {
        super(0);
        this.f116059d = finderMsgOperateVM;
        this.f116060e = z16;
        this.f116061f = j3Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f116059d.f(this.f116060e, this.f116061f);
        return f0.f319900a;
    }
}
