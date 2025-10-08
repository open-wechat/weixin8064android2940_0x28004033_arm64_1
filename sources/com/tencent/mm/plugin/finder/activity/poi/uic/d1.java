package com.tencent.mm.plugin.finder.activity.poi.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.vl;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f96224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var) {
        super(0);
        this.f96224d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f96224d;
        AppCompatActivity activity = f1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        vl vlVar = new vl((MMActivity) activity, 2, f1Var.C3(), f1Var.D3());
        f1Var.E3();
        return vlVar;
    }
}
