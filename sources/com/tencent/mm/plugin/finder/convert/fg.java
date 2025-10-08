package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;

/* loaded from: classes2.dex */
public final class fg implements hl2.p {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f97783a;

    public fg(c75.s0 s0Var) {
        this.f97783a = s0Var;
    }

    @Override // hl2.p
    public void a() {
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        Context context = this.f97783a.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderMsgContract.a(context, 1);
    }
}
