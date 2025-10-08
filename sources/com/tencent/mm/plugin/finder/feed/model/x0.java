package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class x0 {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f102565d;

    /* renamed from: e, reason: collision with root package name */
    public static final x0 f102566e;

    /* renamed from: f, reason: collision with root package name */
    public static final x0 f102567f;

    /* renamed from: g, reason: collision with root package name */
    public static final x0 f102568g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x0[] f102569h;

    static {
        x0 x0Var = new x0(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f102565d = x0Var;
        x0 x0Var2 = new x0("LOADING", 1);
        f102566e = x0Var2;
        x0 x0Var3 = new x0("LOADED", 2);
        f102567f = x0Var3;
        x0 x0Var4 = new x0("FAILURE", 3);
        f102568g = x0Var4;
        x0[] x0VarArr = {x0Var, x0Var2, x0Var3, x0Var4};
        f102569h = x0VarArr;
        wh5.b.a(x0VarArr);
    }

    public x0(String str, int i16) {
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) f102569h.clone();
    }
}
