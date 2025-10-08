package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d6 {

    /* renamed from: d, reason: collision with root package name */
    public static final d6 f101913d;

    /* renamed from: e, reason: collision with root package name */
    public static final d6 f101914e;

    /* renamed from: f, reason: collision with root package name */
    public static final d6 f101915f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d6[] f101916g;

    static {
        d6 d6Var = new d6(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f101913d = d6Var;
        d6 d6Var2 = new d6("NO_CACHE", 1);
        f101914e = d6Var2;
        d6 d6Var3 = new d6("WITH_CACHED", 2);
        f101915f = d6Var3;
        d6[] d6VarArr = {d6Var, d6Var2, d6Var3};
        f101916g = d6VarArr;
        wh5.b.a(d6VarArr);
    }

    public d6(String str, int i16) {
    }

    public static d6 valueOf(String str) {
        return (d6) Enum.valueOf(d6.class, str);
    }

    public static d6[] values() {
        return (d6[]) f101916g.clone();
    }
}
