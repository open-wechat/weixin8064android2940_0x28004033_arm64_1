package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileDraftLoader;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAreaUI;

/* loaded from: classes2.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h3 f117271d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(h3 h3Var) {
        super(0);
        this.f117271d = h3Var;
    }

    @Override // di5.a
    public Object invoke() {
        h3 h3Var = this.f117271d;
        return new FinderProfileDraftLoader(h3Var.getUsername(), h3Var.getContextObj(), h3Var.getActivity() instanceof FinderMemberAreaUI);
    }
}
