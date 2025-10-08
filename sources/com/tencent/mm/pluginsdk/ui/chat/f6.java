package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(n7 n7Var) {
        super(0);
        this.f180000d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180000d;
        View viewFindViewById = n7Var.i().findViewById(R.id.f40190b04);
        viewFindViewById.setOnClickListener(new e6(n7Var));
        return viewFindViewById;
    }
}
