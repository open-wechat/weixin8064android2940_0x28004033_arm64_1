package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(n7 n7Var) {
        super(0);
        this.f180089d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180089d;
        View viewFindViewById = n7Var.i().findViewById(R.id.u3r);
        viewFindViewById.setOnClickListener(new k7(n7Var));
        return viewFindViewById;
    }
}
