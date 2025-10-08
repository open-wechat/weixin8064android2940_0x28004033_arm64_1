package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c7 {

    /* renamed from: d, reason: collision with root package name */
    public static final c7 f101886d;

    /* renamed from: e, reason: collision with root package name */
    public static final c7 f101887e;

    /* renamed from: f, reason: collision with root package name */
    public static final c7 f101888f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c7[] f101889g;

    static {
        c7 c7Var = new c7(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f101886d = c7Var;
        c7 c7Var2 = new c7("NO_CACHE", 1);
        f101887e = c7Var2;
        c7 c7Var3 = new c7("WITH_CACHED", 2);
        f101888f = c7Var3;
        c7[] c7VarArr = {c7Var, c7Var2, c7Var3};
        f101889g = c7VarArr;
        wh5.b.a(c7VarArr);
    }

    public c7(String str, int i16) {
    }

    public static c7 valueOf(String str) {
        return (c7) Enum.valueOf(c7.class, str);
    }

    public static c7[] values() {
        return (c7[]) f101889g.clone();
    }
}
