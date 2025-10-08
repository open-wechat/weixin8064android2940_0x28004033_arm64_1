package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d5 f179892d;

    /* renamed from: e */
    public final /* synthetic */ ChatFooter f179893e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(d5 d5Var, ChatFooter chatFooter) {
        super(0);
        this.f179892d = d5Var;
        this.f179893e = chatFooter;
    }

    @Override // di5.a
    public Object invoke() {
        d5 d5Var = this.f179892d;
        View viewFindViewById = d5Var.f().findViewById(R.id.b0i);
        viewFindViewById.setOnClickListener(new a5(d5Var, this.f179893e));
        return viewFindViewById;
    }
}
