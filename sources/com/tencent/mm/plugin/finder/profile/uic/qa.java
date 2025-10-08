package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes2.dex */
public final class qa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(lb lbVar) {
        super(0);
        this.f117254d = lbVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = (View) this.f117254d.P.getValue();
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundCornerRelativeLayout");
        return (RoundCornerRelativeLayout) view;
    }
}
