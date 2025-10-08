package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f101896d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f101897e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f101898f;

    /* renamed from: g, reason: collision with root package name */
    public static final d1 f101899g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d1[] f101900h;

    static {
        d1 d1Var = new d1(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f101896d = d1Var;
        d1 d1Var2 = new d1("LOADING", 1);
        f101897e = d1Var2;
        d1 d1Var3 = new d1("LOADED", 2);
        f101898f = d1Var3;
        d1 d1Var4 = new d1("FAILURE", 3);
        f101899g = d1Var4;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3, d1Var4};
        f101900h = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f101900h.clone();
    }
}
