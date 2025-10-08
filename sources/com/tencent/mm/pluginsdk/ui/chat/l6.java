package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(n7 n7Var) {
        super(0);
        this.f180088d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180088d;
        View viewC = n7Var.e().c(R.id.b0i);
        viewC.setOnClickListener(new k6(n7Var));
        return viewC;
    }
}
