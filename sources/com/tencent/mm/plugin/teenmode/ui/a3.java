package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class a3 extends l44.b0 {
    @Override // l44.c
    public String b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = context.getString(R.string.jqm);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        String strL2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null) {
            return;
        }
        aVar.f295742i.setVisibility(8);
        if (!aVar.a()) {
            aVar.f295746m.setVisibility(8);
            int iOrdinal = state.ordinal();
            if (iOrdinal == 0) {
                aVar.f295741h.setText(context.getString(R.string.jqo));
                return;
            }
            if (iOrdinal == 1) {
                aVar.f295741h.setText(context.getString(R.string.jqp));
                return;
            }
            if (iOrdinal == 2) {
                aVar.f295746m.setVisibility(0);
                aVar.f295741h.setText(context.getString(R.string.jqn));
                return;
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                aVar.f295741h.setText(context.getString(R.string.jqp));
                return;
            }
        }
        int iOrdinal2 = state.ordinal();
        if (iOrdinal2 == 0) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(aVar.f295739f, true);
            TextView textView = aVar.f295741h;
            Object[] objArr = new Object[1];
            strL2 = d3VarN != null ? d3VarN.l2() : null;
            objArr[0] = strL2 != null ? strL2 : "";
            textView.setText(context.getString(R.string.jqk, objArr));
            return;
        }
        if (iOrdinal2 == 1) {
            aVar.f295741h.setText(context.getString(R.string.jql));
            return;
        }
        if (iOrdinal2 != 2) {
            if (iOrdinal2 != 3) {
                return;
            }
            aVar.f295741h.setText(context.getString(R.string.jql));
        } else {
            com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(aVar.f295739f, true);
            TextView textView2 = aVar.f295741h;
            Object[] objArr2 = new Object[1];
            strL2 = d3VarN2 != null ? d3VarN2.l2() : null;
            objArr2[0] = strL2 != null ? strL2 : "";
            textView2.setText(context.getString(R.string.jqj, objArr2));
        }
    }
}
