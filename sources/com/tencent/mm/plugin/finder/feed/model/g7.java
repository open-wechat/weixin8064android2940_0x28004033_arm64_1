package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class g7 {

    /* renamed from: d, reason: collision with root package name */
    public static final g7 f102019d;

    /* renamed from: e, reason: collision with root package name */
    public static final g7 f102020e;

    /* renamed from: f, reason: collision with root package name */
    public static final g7 f102021f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g7[] f102022g;

    static {
        g7 g7Var = new g7(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f102019d = g7Var;
        g7 g7Var2 = new g7("NO_CACHE", 1);
        f102020e = g7Var2;
        g7 g7Var3 = new g7("WITH_CACHED", 2);
        f102021f = g7Var3;
        g7[] g7VarArr = {g7Var, g7Var2, g7Var3};
        f102022g = g7VarArr;
        wh5.b.a(g7VarArr);
    }

    public g7(String str, int i16) {
    }

    public static g7 valueOf(String str) {
        return (g7) Enum.valueOf(g7.class, str);
    }

    public static g7[] values() {
        return (g7[]) f102022g.clone();
    }
}
