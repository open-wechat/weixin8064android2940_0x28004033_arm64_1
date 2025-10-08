package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class zq {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ zq[] f125444d;

    static {
        zq[] zqVarArr = {new zq("TOP_LEFT_TO_BOTTOM_RIGHT", 0), new zq("LEFT_TO_RIGHT", 1)};
        f125444d = zqVarArr;
        wh5.b.a(zqVarArr);
    }

    public zq(String str, int i16) {
    }

    public static zq valueOf(String str) {
        return (zq) Enum.valueOf(zq.class, str);
    }

    public static zq[] values() {
        return (zq[]) f125444d.clone();
    }
}
