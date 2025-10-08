package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;

/* loaded from: classes2.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFinderSysMsgUI f121188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(FinderFinderSysMsgUI finderFinderSysMsgUI) {
        super(0);
        this.f121188d = finderFinderSysMsgUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new FinderMsgContract.MsgPresenter(this.f121188d.getIntent().getIntExtra("key_sys_msg_scene", 1), 2, new int[]{4});
    }
}
