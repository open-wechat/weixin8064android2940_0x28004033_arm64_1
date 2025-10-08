package com.tencent.mm.plugin.backup.roambackup;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f87233d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f87234e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f87235f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f87236g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n[] f87237h;

    static {
        n nVar = new n("UNKNOWN", 0);
        f87233d = nVar;
        n nVar2 = new n("WIFI", 1);
        f87234e = nVar2;
        n nVar3 = new n("USB", 2);
        f87235f = nVar3;
        n nVar4 = new n("UDISK", 3);
        f87236g = nVar4;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4};
        f87237h = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f87237h.clone();
    }
}
