package com.tencent.mm.plugin.appbrand;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m9 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m9[] f80801d;

    static {
        m9[] m9VarArr = {new m9("AD_WORKER_ID", 0), new m9("FIRST_USER_WORKER_ID", 1)};
        f80801d = m9VarArr;
        wh5.b.a(m9VarArr);
    }

    public m9(String str, int i16) {
    }

    public static m9 valueOf(String str) {
        return (m9) Enum.valueOf(m9.class, str);
    }

    public static m9[] values() {
        return (m9[]) f80801d.clone();
    }
}
