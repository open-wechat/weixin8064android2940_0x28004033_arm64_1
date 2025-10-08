package com.tencent.mm.plugin.finder.member.preview;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f114372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(y0 y0Var) {
        super(0);
        this.f114372d = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y0 y0Var = this.f114372d;
        AppCompatActivity activity = y0Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        int i16 = y0Var.f114385m;
        return new h0(mMActivity, 0, i16 != 0 ? i16 != 1 ? 0 : 208 : 207, (FinderPreviewFeedListLoader) ((oh5.n) y0Var.f114392t).getValue());
    }
}
