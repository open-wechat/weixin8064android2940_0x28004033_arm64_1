package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d7 {

    /* renamed from: d, reason: collision with root package name */
    public static final d7 f101917d;

    /* renamed from: e, reason: collision with root package name */
    public static final d7 f101918e;

    /* renamed from: f, reason: collision with root package name */
    public static final d7 f101919f;

    /* renamed from: g, reason: collision with root package name */
    public static final d7 f101920g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d7[] f101921h;

    static {
        d7 d7Var = new d7(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f101917d = d7Var;
        d7 d7Var2 = new d7("LOADING", 1);
        f101918e = d7Var2;
        d7 d7Var3 = new d7("LOADED", 2);
        f101919f = d7Var3;
        d7 d7Var4 = new d7("FAILURE", 3);
        f101920g = d7Var4;
        d7[] d7VarArr = {d7Var, d7Var2, d7Var3, d7Var4, new d7("PRIVATE_LOCK", 4)};
        f101921h = d7VarArr;
        wh5.b.a(d7VarArr);
    }

    public d7(String str, int i16) {
    }

    public static d7 valueOf(String str) {
        return (d7) Enum.valueOf(d7.class, str);
    }

    public static d7[] values() {
        return (d7[]) f101921h.clone();
    }
}
