package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes.dex */
public final class hf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f111975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f111976e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf(jf jfVar, int i16) {
        super(0);
        this.f111975d = jfVar;
        this.f111976e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        jf jfVar = this.f111975d;
        Context context = jfVar.f112188n.getContext();
        StringBuilder sb6 = new StringBuilder("showWecoinNotEnoughDialog needCoin:");
        int i16 = this.f111976e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", sb6.toString(), null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        View viewInflate = View.inflate(context, R.layout.f45023aw1, null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        roundedCornerFrameLayout.b(com.tencent.mm.ui.lk.a(context, 12), com.tencent.mm.ui.lk.a(context, 12), 0.0f, 0.0f);
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
        TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.f41018eb4);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        if (i16 <= 0) {
            textView2.setVisibility(8);
            textView.setText(context.getString(R.string.dib));
        } else {
            textView.setText(context.getString(R.string.dia));
            textView2.setVisibility(0);
            textView2.setText(String.valueOf(i16));
        }
        Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
        Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
        button.setOnClickListener(new ef(jfVar, i1Var));
        button2.setOnClickListener(new ff(i1Var));
        i1Var.f198461i = new gf(i1Var, roundedCornerFrameLayout);
        i1Var.e(true);
        i1Var.u();
        return oh5.f0.f319900a;
    }
}
