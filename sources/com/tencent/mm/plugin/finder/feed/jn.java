package com.tencent.mm.plugin.finder.feed;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class jn {

    /* renamed from: d, reason: collision with root package name */
    public static final jn f101250d;

    /* renamed from: e, reason: collision with root package name */
    public static final jn f101251e;

    /* renamed from: f, reason: collision with root package name */
    public static final jn f101252f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ jn[] f101253g;

    static {
        jn jnVar = new jn(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f101250d = jnVar;
        jn jnVar2 = new jn("NO_CACHE", 1);
        f101251e = jnVar2;
        jn jnVar3 = new jn("WITH_CACHED", 2);
        f101252f = jnVar3;
        jn[] jnVarArr = {jnVar, jnVar2, jnVar3};
        f101253g = jnVarArr;
        wh5.b.a(jnVarArr);
    }

    public jn(String str, int i16) {
    }

    public static jn valueOf(String str) {
        return (jn) Enum.valueOf(jn.class, str);
    }

    public static jn[] values() {
        return (jn[]) f101253g.clone();
    }
}
