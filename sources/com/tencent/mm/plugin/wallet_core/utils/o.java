package com.tencent.mm.plugin.wallet_core.utils;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static final o f170919e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f170920f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f170921g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o[] f170922h;

    /* renamed from: d, reason: collision with root package name */
    public final int f170923d;

    static {
        o oVar = new o(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        o oVar2 = new o("ADD", 1, 1);
        f170919e = oVar2;
        o oVar3 = new o("DELETE", 2, 2);
        f170920f = oVar3;
        o oVar4 = new o("MODIFY", 3, 3);
        f170921g = oVar4;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, new o("PARSE_XML_ERROR", 4, 4), new o("PARSE_CONTENT_ERROR", 5, 5)};
        f170922h = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16, int i17) {
        this.f170923d = i17;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f170922h.clone();
    }
}
