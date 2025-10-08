package com.tencent.mm.plugin.finder.feed.model;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final z f102620d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f102621e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f102622f;

    /* renamed from: g, reason: collision with root package name */
    public static final z f102623g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z[] f102624h;

    static {
        z zVar = new z(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f102620d = zVar;
        z zVar2 = new z("HORIZONTAL_VIDEO", 1);
        f102621e = zVar2;
        z zVar3 = new z("START_PLAY", 2);
        f102622f = zVar3;
        z zVar4 = new z("LIKE", 3);
        f102623g = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        f102624h = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f102624h.clone();
    }
}
