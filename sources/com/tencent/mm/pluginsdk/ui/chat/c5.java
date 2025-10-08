package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d5 f179920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(d5 d5Var) {
        super(0);
        this.f179920d = d5Var;
    }

    @Override // di5.a
    public Object invoke() {
        d5 d5Var = this.f179920d;
        View viewInflate = ad.b(d5Var.f()).inflate(R.layout.rv, (ViewGroup) null);
        View decorView = d5Var.f().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        return viewInflate;
    }
}
