package com.tencent.xweb;

import gg5.w3;

/* loaded from: classes6.dex */
public abstract class f2 {

    /* renamed from: a, reason: collision with root package name */
    public static gg5.v0 f204268a;

    public static void a(String str, c2 c2Var, gg5.v0 v0Var) {
        if (!c2Var.f204220j) {
            w3.f(str, "plugin onPreExecute, savePath:" + c2Var.f204215e);
        } else {
            f204268a = v0Var;
            w3.f(str, "runtime onPreExecute, savePath:" + c2Var.f204215e);
        }
    }

    public static void b(b2 b2Var, Integer[] numArr) {
        int iIntValue = numArr[1].intValue() > 0 ? (int) ((numArr[0].intValue() * 100.0d) / numArr[1].intValue()) : 0;
        if (b2Var != null) {
            b2Var.b(iIntValue);
        }
    }

    public static void c(c2 c2Var, b2 b2Var, String str, Integer num) {
        if (c2Var.f204220j) {
            f204268a = null;
            w3.f(str, "runtime onPostExecute result:" + num);
        } else {
            w3.f(str, "plugin onPostExecute result:" + num);
        }
        if (num.intValue() == 0) {
            if (b2Var != null) {
                b2Var.d(c2Var);
            }
        } else if (b2Var != null) {
            b2Var.c(c2Var);
        }
    }
}
