package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final i f196509e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f196510f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f196511g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f196512h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i[] f196513i;

    /* renamed from: d, reason: collision with root package name */
    public final int f196514d;

    static {
        i iVar = new i("FILE_EXPIRED", 0, 1);
        f196509e = iVar;
        i iVar2 = new i("FILE_DOWNLOADING", 1, 2);
        f196510f = iVar2;
        i iVar3 = new i("FILE_CAN_DOWNLOAD_OR_PREVIEW", 2, 3);
        f196511g = iVar3;
        i iVar4 = new i("FILE_OTHER", 3, 0);
        f196512h = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f196513i = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, int i17) {
        this.f196514d = i17;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f196513i.clone();
    }
}
