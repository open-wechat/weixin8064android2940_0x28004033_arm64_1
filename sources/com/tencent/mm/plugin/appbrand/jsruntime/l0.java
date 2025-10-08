package com.tencent.mm.plugin.appbrand.jsruntime;

import java.net.URL;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public interface l0 extends u {

    /* renamed from: v0, reason: collision with root package name */
    public static final int[] f79088v0 = {4, 0, 2, 1, 3, 5, 6};

    long B();

    long L();

    long Q();

    default void c0(ArrayList arrayList, String str, Runnable runnable) {
    }

    void p0(URL url, String str, String str2, int i16, String str3, fk.j1 j1Var);

    default void precompile(String str, String str2) {
    }

    void q0(ArrayList arrayList, String str, fk.j1 j1Var);

    default void saveEntryPagePathToCachePath() {
    }

    void w();
}
