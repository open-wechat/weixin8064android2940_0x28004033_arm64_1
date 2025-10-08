package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w90 f107536d;

    /* renamed from: e */
    public final /* synthetic */ boolean f107537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n90(w90 w90Var, boolean z16) {
        super(0);
        this.f107536d = w90Var;
        this.f107537e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        w90 w90Var = this.f107536d;
        ViewGroup viewGroup = w90Var.f108834i;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.r3d);
        ViewGroup viewGroup2 = w90Var.f108834i;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup2.findViewById(R.id.r3e);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        Context context = w90Var.f108829d;
        ImageView imageView = w90Var.f108840r;
        if (this.f107537e) {
            if (imageView == null) {
                kotlin.jvm.internal.o.o("btnIconView");
                throw null;
            }
            imageView.setVisibility(0);
            textView.setText(context.getString(R.string.m5o));
            String str = w90Var.f108838p;
            if (str == null) {
                str = w90Var.f108837o;
            }
            textView2.setText(str);
        } else {
            if (imageView == null) {
                kotlin.jvm.internal.o.o("btnIconView");
                throw null;
            }
            imageView.setVisibility(8);
            textView.setText(context.getString(R.string.m5n));
            textView2.setText(w90Var.f108837o);
        }
        return oh5.f0.f319900a;
    }
}
