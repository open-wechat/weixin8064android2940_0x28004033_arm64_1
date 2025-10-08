package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderMsgOperateVM$initCommentFooter$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgOperateVM f116057d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgOperateVM$initCommentFooter$1(FinderMsgOperateVM finderMsgOperateVM) {
        super(0);
        this.f116057d = finderMsgOperateVM;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentEditText editText;
        FinderMsgOperateVM finderMsgOperateVM = this.f116057d;
        FinderCommentFooter finderCommentFooter = finderMsgOperateVM.f116053c;
        finderMsgOperateVM.c((finderCommentFooter == null || (editText = finderCommentFooter.getEditText()) == null) ? null : Long.valueOf(editText.getFeedId()));
        return f0.f319900a;
    }
}
