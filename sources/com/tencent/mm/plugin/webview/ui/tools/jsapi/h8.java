package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.util.SparseArray;

/* loaded from: classes9.dex */
public abstract class h8 {

    /* renamed from: a */
    public static final SparseArray f175054a = new SparseArray();

    /* renamed from: b */
    public static volatile y0 f175055b = null;

    public static y0 a(int i16) {
        y0 y0Var;
        synchronized (h8.class) {
            SparseArray sparseArray = f175054a;
            if (sparseArray.get(i16) == null) {
                sparseArray.put(i16, new y0(i16));
            }
            y0Var = (y0) sparseArray.get(i16);
            f175055b = y0Var;
        }
        return y0Var;
    }

    public static y0 b() {
        if (f175055b == null) {
            f175055b = new y0(0);
        }
        return f175055b;
    }
}
