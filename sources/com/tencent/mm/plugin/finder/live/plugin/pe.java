package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;
import java.util.List;
import wq4.wb1;

/* loaded from: classes3.dex */
public final class pe implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107834d;

    public pe(vf vfVar) {
        this.f107834d = vfVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        wb1 wb1Var = (wb1) obj;
        he2.x0 x0Var = (he2.x0) ((oh5.n) this.f107834d.H).getValue();
        kotlin.jvm.internal.o.d(wb1Var);
        x0Var.getClass();
        if (wb1Var.getInteger(3) >= wb1Var.getInteger(4)) {
            com.tencent.mm.sdk.platformtools.m2.j(x0Var.f260913c, "[show] return. info = " + ah0.b0.g(wb1Var), null);
            return;
        }
        String string = wb1Var.getString(1);
        if (string == null) {
            string = "";
        }
        if (string.length() > 10) {
            String strSubstring = string.substring(0, 10);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            string = strSubstring.concat("...");
        }
        oh5.g gVar = x0Var.f260914d;
        if (!kotlin.jvm.internal.o.b(string, ((TextView) ((oh5.n) gVar).getValue()).getText())) {
            x0Var.d();
        }
        ((TextView) ((oh5.n) gVar).getValue()).setText(string);
        int integer = wb1Var.getInteger(3);
        if (ph5.z.E(x0Var.f260917g, Integer.valueOf(integer)) && integer - 1 < 1) {
            integer = 1;
        }
        List list = x0Var.f260922l;
        if (list.isEmpty()) {
            x0Var.c().setText("x" + integer);
            x0Var.b(wb1Var.getInteger(3) + 1, wb1Var.getInteger(4));
            x0Var.c().post(new he2.w0(x0Var));
            return;
        }
        Integer num = (Integer) ph5.n0.g0(list);
        int integer2 = wb1Var.getInteger(4);
        kotlin.jvm.internal.o.d(num);
        if (integer2 < num.intValue()) {
            return;
        }
        int integer3 = wb1Var.getInteger(3);
        int iIntValue = num.intValue() + 1;
        if (integer3 < iIntValue) {
            integer3 = iIntValue;
        }
        x0Var.b(integer3, wb1Var.getInteger(4));
    }
}
