package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class vz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f113486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b00 f113487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz(String str, b00 b00Var) {
        super(0);
        this.f113486d = str;
        this.f113487e = b00Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("showConsumeFailDialog ");
        String string = this.f113486d;
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveVisitorGameTeamPaymentBottomPage", sb6.toString(), null);
        View view = this.f113487e.f111286e;
        Context context = view != null ? view.getContext() : null;
        if (context != null) {
            if (string == null || string.length() == 0) {
                string = context.getResources().getString(R.string.f47451dh5);
            }
            kotlin.jvm.internal.o.d(string);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(string);
            r1Var.n(context.getResources().getString(R.string.dhn));
            r1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
