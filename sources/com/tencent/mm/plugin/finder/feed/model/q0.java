package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f102405d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f102406e;

    /* renamed from: f, reason: collision with root package name */
    public static final q0 f102407f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q0[] f102408g;

    static {
        q0 q0Var = new q0(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f102405d = q0Var;
        q0 q0Var2 = new q0("NO_CACHE", 1);
        f102406e = q0Var2;
        q0 q0Var3 = new q0("WITH_CACHED", 2);
        f102407f = q0Var3;
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3};
        f102408g = q0VarArr;
        wh5.b.a(q0VarArr);
    }

    public q0(String str, int i16) {
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f102408g.clone();
    }
}
