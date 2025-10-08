package com.tencent.mm.plugin.backup.roambackup;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f87138d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f87139e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f87140f;

    static {
        a aVar = new a("DeviceMetaCorrupted", 0);
        f87138d = aVar;
        a aVar2 = new a("Deleting", 1);
        f87139e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f87140f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f87140f.clone();
    }
}
