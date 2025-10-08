package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.j3;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgOperateVM$onReply$2 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgOperateVM f116064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f116065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f116066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgOperateVM$onReply$2(FinderMsgOperateVM finderMsgOperateVM, j3 j3Var, String str) {
        super(0);
        this.f116064d = finderMsgOperateVM;
        this.f116065e = j3Var;
        this.f116066f = str;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMsgOperateVM.Companion companion = FinderMsgOperateVM.f116050f;
        this.f116064d.g(this.f116065e, this.f116066f);
        return f0.f319900a;
    }
}
