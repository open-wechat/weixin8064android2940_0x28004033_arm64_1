package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class w3 {
    public static final void a(Context context, di5.a onAccepted, di5.a onRejected) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onAccepted, "onAccepted");
        kotlin.jvm.internal.o.g(onRejected, "onRejected");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 0, 0, false);
        o3Var.i(R.layout.a4_);
        o3Var.f198538g.findViewById(R.id.lss).setOnClickListener(new u3(r2VarD, o3Var, onRejected));
        o3Var.f198538g.findViewById(R.id.f39077bq).setOnClickListener(new v3(r2VarD, o3Var, onAccepted));
        TextView textView = (TextView) o3Var.f198538g.findViewById(R.id.l5i);
        ArrayList arrayList = new ArrayList();
        if (kotlin.jvm.internal.o.b("zh_CN", com.tencent.mm.sdk.platformtools.k2.f(context))) {
            String string = context.getResources().getString(R.string.iob);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            arrayList.add(string);
        } else {
            String string2 = context.getResources().getString(R.string.ioa);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            arrayList.add(string2);
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).vb(context, arrayList, textView.getText().toString(), ph5.c0.k(textView.getText().toString()), textView);
        o3Var.A();
    }
}
