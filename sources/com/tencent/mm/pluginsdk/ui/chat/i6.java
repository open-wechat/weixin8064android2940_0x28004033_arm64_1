package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageButton;

/* loaded from: classes3.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(n7 n7Var) {
        super(0);
        this.f180056d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180056d;
        WeImageButton weImageButton = (WeImageButton) n7Var.i().findViewById(R.id.b1f);
        weImageButton.setOnClickListener(new h6(n7Var));
        return weImageButton;
    }
}
