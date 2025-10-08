package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f177304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f177305e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f177306f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(View view, com.tencent.mm.ui.widget.dialog.i1 i1Var, Context context) {
        super(1);
        this.f177304d = view;
        this.f177305e = i1Var;
        this.f177306f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f177305e;
            View view = this.f177304d;
            if (view != null) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), 0);
                kotlin.jvm.internal.o.d(i1Var);
                if (i1Var.M.size() > 0 && i1Var.f198478u1 == null) {
                    i1Var.g();
                    i1Var.b(0);
                }
            } else {
                kotlin.jvm.internal.o.d(i1Var);
                int iB = is4.a.b(this.f177306f, 4);
                TextView textView = i1Var.H1;
                if (textView != null) {
                    textView.setPadding(textView.getPaddingLeft(), i1Var.H1.getPaddingTop(), i1Var.H1.getPaddingRight(), iB);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
