package com.tencent.mm.plugin.mv.ui.shake;

import android.app.Activity;
import wq4.i72;

/* loaded from: classes9.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final i72 f142142a = new i72();

    /* renamed from: b, reason: collision with root package name */
    public iv0.r f142143b;

    public static String b(iv0.r rVar) {
        String str = rVar.f272614n;
        if (str != null && !str.isEmpty()) {
            return rVar.f272614n;
        }
        String str2 = rVar.f272615o;
        return (str2 == null || str2.isEmpty()) ? "" : rVar.f272615o;
    }

    public i72 a(Activity activity) {
        iv0.r rVar = this.f142143b;
        String str = rVar.f272610g;
        i72 i72Var = this.f142142a;
        i72Var.set(0, str);
        i72Var.set(1, rVar.f272611h);
        i72Var.set(4, b(this.f142143b));
        i72Var.set(3, "wx5aa333606550dfd5");
        i72Var.set(2, rVar.Q);
        i72Var.set(8, rVar.f272613m);
        i72Var.set(7, rVar.f272612i);
        i72Var.set(5, rVar.f272608e);
        i72Var.set(18, rVar.P);
        return i72Var;
    }
}
