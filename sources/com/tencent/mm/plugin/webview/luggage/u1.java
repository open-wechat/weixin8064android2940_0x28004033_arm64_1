package com.tencent.mm.plugin.webview.luggage;

import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public abstract class u1 {

    /* renamed from: b */
    public static boolean f172595b;

    /* renamed from: a */
    public static final Object f172594a = new Object();

    /* renamed from: c */
    public static final LinkedList f172596c = new LinkedList();

    /* renamed from: d */
    public static final HashMap f172597d = new HashMap();

    public static String a(zc.u0 u0Var) {
        return "luggage_page_" + u0Var.hashCode();
    }

    public static LinkedList b() {
        LinkedList linkedList;
        synchronized (f172594a) {
            linkedList = new LinkedList(f172596c);
        }
        return linkedList;
    }
}
