package com.tencent.mm.plugin.finder.activity.uic;

import android.widget.ImageView;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f96382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(h1 h1Var) {
        super(0);
        this.f96382d = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h1 h1Var = this.f96382d;
        r3 r3Var = h1Var.f96389d;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        ImageView imageView = h1Var.f96394i;
        if (imageView != null) {
            imageView.setVisibility(0);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("coverImageView");
        throw null;
    }
}
