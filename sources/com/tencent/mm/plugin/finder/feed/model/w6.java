package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w6 {

    /* renamed from: d, reason: collision with root package name */
    public static final w6 f102552d;

    /* renamed from: e, reason: collision with root package name */
    public static final w6 f102553e;

    /* renamed from: f, reason: collision with root package name */
    public static final w6 f102554f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ w6[] f102555g;

    static {
        w6 w6Var = new w6(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f102552d = w6Var;
        w6 w6Var2 = new w6("NO_CACHE", 1);
        f102553e = w6Var2;
        w6 w6Var3 = new w6("WITH_CACHED", 2);
        f102554f = w6Var3;
        w6[] w6VarArr = {w6Var, w6Var2, w6Var3};
        f102555g = w6VarArr;
        wh5.b.a(w6VarArr);
    }

    public w6(String str, int i16) {
    }

    public static w6 valueOf(String str) {
        return (w6) Enum.valueOf(w6.class, str);
    }

    public static w6[] values() {
        return (w6[]) f102555g.clone();
    }
}
