package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class v6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(n7 n7Var) {
        super(0);
        this.f180279d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180279d;
        View viewInflate = ad.b(n7Var.f()).inflate(R.layout.f44487rv, (ViewGroup) null);
        View decorView = n7Var.e().f315264l.getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        return viewInflate;
    }
}
