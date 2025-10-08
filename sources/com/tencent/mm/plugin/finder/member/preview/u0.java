package com.tencent.mm.plugin.finder.member.preview;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f114365d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(y0 y0Var) {
        super(0);
        this.f114365d = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y0 y0Var = this.f114365d;
        AppCompatActivity activity = y0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return new FinderPreviewFeedListLoader(((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), y0Var.f114383h, y0Var.f114382g, y0Var.f114385m, y0Var.f114387o);
    }
}
