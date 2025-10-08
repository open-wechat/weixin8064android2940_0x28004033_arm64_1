package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m[] f196549d;

    static {
        m[] mVarArr = {new m("SOURCE_UPLOAD", 0, 1), new m("SOURCE_DOWNLOAD", 1, 2)};
        f196549d = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f196549d.clone();
    }
}
