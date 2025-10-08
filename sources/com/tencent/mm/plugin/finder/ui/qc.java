package com.tencent.mm.plugin.finder.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class qc {

    /* renamed from: d, reason: collision with root package name */
    public static final qc f122006d;

    /* renamed from: e, reason: collision with root package name */
    public static final qc f122007e;

    /* renamed from: f, reason: collision with root package name */
    public static final qc f122008f;

    /* renamed from: g, reason: collision with root package name */
    public static final qc f122009g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ qc[] f122010h;

    static {
        qc qcVar = new qc("COVER_SCENE_NORMAL", 0);
        f122006d = qcVar;
        qc qcVar2 = new qc("COVER_SCENE_VERTICAL_VIDEO", 1);
        f122007e = qcVar2;
        qc qcVar3 = new qc("COVER_SCENE_PROFILE", 2);
        f122008f = qcVar3;
        qc qcVar4 = new qc("COVER_SCENE_SHARE", 3);
        f122009g = qcVar4;
        qc[] qcVarArr = {qcVar, qcVar2, qcVar3, qcVar4};
        f122010h = qcVarArr;
        wh5.b.a(qcVarArr);
    }

    public qc(String str, int i16) {
    }

    public static qc valueOf(String str) {
        return (qc) Enum.valueOf(qc.class, str);
    }

    public static qc[] values() {
        return (qc[]) f122010h.clone();
    }
}
