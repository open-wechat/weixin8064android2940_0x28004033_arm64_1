package com.tencent.mm.plugin.finder.live.plugin;

import wq4.mo1;
import wq4.vo1;

/* loaded from: classes3.dex */
public final class qn extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final qn f108004d = new qn();

    public qn() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        String string2;
        wk0 it = (wk0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("randomCtx-animation_id:");
        String str = "";
        vo1 vo1Var = it.f108895a;
        if (vo1Var == null || (string = vo1Var.getString(0)) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(",attackCtx-animation_id:");
        mo1 mo1Var = it.f108896b;
        if (mo1Var != null && (string2 = mo1Var.getString(0)) != null) {
            str = string2;
        }
        sb6.append(str);
        sb6.append(',');
        return sb6.toString();
    }
}
