package com.tencent.mm.plugin.wallet_core.utils;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class u {

    /* renamed from: e, reason: collision with root package name */
    public static final u f170951e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f170952f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ u[] f170953g;

    /* renamed from: d, reason: collision with root package name */
    public final int f170954d;

    static {
        u uVar = new u(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        u uVar2 = new u("SENDER", 1, 1);
        f170951e = uVar2;
        u uVar3 = new u("RECEIVER", 2, 2);
        f170952f = uVar3;
        u[] uVarArr = {uVar, uVar2, uVar3};
        f170953g = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16, int i17) {
        this.f170954d = i17;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f170953g.clone();
    }
}
