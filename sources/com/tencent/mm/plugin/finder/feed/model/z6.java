package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class z6 {

    /* renamed from: d, reason: collision with root package name */
    public static final z6 f102632d;

    /* renamed from: e, reason: collision with root package name */
    public static final z6 f102633e;

    /* renamed from: f, reason: collision with root package name */
    public static final z6 f102634f;

    /* renamed from: g, reason: collision with root package name */
    public static final z6 f102635g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z6[] f102636h;

    static {
        z6 z6Var = new z6(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f102632d = z6Var;
        z6 z6Var2 = new z6("LOADING", 1);
        f102633e = z6Var2;
        z6 z6Var3 = new z6("LOADED", 2);
        f102634f = z6Var3;
        z6 z6Var4 = new z6("FAILURE", 3);
        f102635g = z6Var4;
        z6[] z6VarArr = {z6Var, z6Var2, z6Var3, z6Var4, new z6("PRIVATE_LOCK", 4)};
        f102636h = z6VarArr;
        wh5.b.a(z6VarArr);
    }

    public z6(String str, int i16) {
    }

    public static z6 valueOf(String str) {
        return (z6) Enum.valueOf(z6.class, str);
    }

    public static z6[] values() {
        return (z6[]) f102636h.clone();
    }
}
