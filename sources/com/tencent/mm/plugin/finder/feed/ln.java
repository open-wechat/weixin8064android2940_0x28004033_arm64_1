package com.tencent.mm.plugin.finder.feed;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ln {

    /* renamed from: d, reason: collision with root package name */
    public static final ln f101444d;

    /* renamed from: e, reason: collision with root package name */
    public static final ln f101445e;

    /* renamed from: f, reason: collision with root package name */
    public static final ln f101446f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ln[] f101447g;

    static {
        ln lnVar = new ln(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f101444d = lnVar;
        ln lnVar2 = new ln("LOADING", 1);
        ln lnVar3 = new ln("LOADED", 2);
        f101445e = lnVar3;
        ln lnVar4 = new ln("FAILURE", 3);
        f101446f = lnVar4;
        ln[] lnVarArr = {lnVar, lnVar2, lnVar3, lnVar4, new ln("PRIVATE_LOCK", 4)};
        f101447g = lnVarArr;
        wh5.b.a(lnVarArr);
    }

    public ln(String str, int i16) {
    }

    public static ln valueOf(String str) {
        return (ln) Enum.valueOf(ln.class, str);
    }

    public static ln[] values() {
        return (ln[]) f101447g.clone();
    }
}
