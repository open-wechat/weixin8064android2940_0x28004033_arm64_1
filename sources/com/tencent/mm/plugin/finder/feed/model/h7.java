package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class h7 {

    /* renamed from: d, reason: collision with root package name */
    public static final h7 f102054d;

    /* renamed from: e, reason: collision with root package name */
    public static final h7 f102055e;

    /* renamed from: f, reason: collision with root package name */
    public static final h7 f102056f;

    /* renamed from: g, reason: collision with root package name */
    public static final h7 f102057g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ h7[] f102058h;

    static {
        h7 h7Var = new h7(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f102054d = h7Var;
        h7 h7Var2 = new h7("LOADING", 1);
        f102055e = h7Var2;
        h7 h7Var3 = new h7("LOADED", 2);
        f102056f = h7Var3;
        h7 h7Var4 = new h7("FAILURE", 3);
        f102057g = h7Var4;
        h7[] h7VarArr = {h7Var, h7Var2, h7Var3, h7Var4, new h7("PRIVATE_LOCK", 4)};
        f102058h = h7VarArr;
        wh5.b.a(h7VarArr);
    }

    public h7(String str, int i16) {
    }

    public static h7 valueOf(String str) {
        return (h7) Enum.valueOf(h7.class, str);
    }

    public static h7[] values() {
        return (h7[]) f102058h.clone();
    }
}
