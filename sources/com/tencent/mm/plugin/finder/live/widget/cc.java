package com.tencent.mm.plugin.finder.live.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class cc {

    /* renamed from: d, reason: collision with root package name */
    public static final cc f111427d;

    /* renamed from: e, reason: collision with root package name */
    public static final cc f111428e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ cc[] f111429f;

    static {
        cc ccVar = new cc("TOP", 0);
        f111427d = ccVar;
        cc ccVar2 = new cc("BOTTOM", 1);
        f111428e = ccVar2;
        cc[] ccVarArr = {ccVar, ccVar2};
        f111429f = ccVarArr;
        wh5.b.a(ccVarArr);
    }

    public cc(String str, int i16) {
    }

    public static cc valueOf(String str) {
        return (cc) Enum.valueOf(cc.class, str);
    }

    public static cc[] values() {
        return (cc[]) f111429f.clone();
    }
}
