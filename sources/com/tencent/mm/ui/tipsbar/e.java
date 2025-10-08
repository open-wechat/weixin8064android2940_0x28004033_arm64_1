package com.tencent.mm.ui.tipsbar;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f196714d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f196715e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f196716f;

    static {
        e eVar = new e(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f196714d = eVar;
        e eVar2 = new e("ON_RESUME", 1);
        f196715e = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f196716f = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f196716f.clone();
    }
}
