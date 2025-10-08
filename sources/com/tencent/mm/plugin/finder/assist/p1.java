package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes.dex */
public final class p1 {
    public p1(kotlin.jvm.internal.i iVar) {
    }

    public final com.tencent.mm.ui.widget.dialog.i1 a(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        View viewInflate = View.inflate(context, R.layout.aeh, null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.f41398ft3);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        textView.setText(str2);
        TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            textView2.setText(str);
        }
        Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            button.setText(str3);
        }
        Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            button2.setText(str4);
        }
        roundedCornerFrameLayout.b(lk.a(context, 12), lk.a(context, 12), 0.0f, 0.0f);
        button.setOnClickListener(new l1(i1Var, onClickListener));
        button2.setOnClickListener(new m1(i1Var, onClickListener2));
        i1Var.f198453d = new n1(onDismissListener);
        i1Var.f198461i = new o1(i1Var, roundedCornerFrameLayout);
        i1Var.e(true);
        i1Var.u();
        return i1Var;
    }
}
