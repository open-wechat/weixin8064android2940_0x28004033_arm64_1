package com.tencent.mm.plugin.webview.ui.tools.fts;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class z2 {

    /* renamed from: d, reason: collision with root package name */
    public static final z2 f174676d;

    /* renamed from: e, reason: collision with root package name */
    public static final z2 f174677e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z2[] f174678f;

    static {
        z2 z2Var = new z2("ReadyToSearch", 0);
        f174676d = z2Var;
        z2 z2Var2 = new z2("StopRecord", 1);
        z2 z2Var3 = new z2("Reset", 2);
        z2 z2Var4 = new z2("Cancel", 3);
        f174677e = z2Var4;
        z2[] z2VarArr = {z2Var, z2Var2, z2Var3, z2Var4, new z2("Pause", 4), new z2("Error", 5)};
        f174678f = z2VarArr;
        wh5.b.a(z2VarArr);
    }

    public z2(String str, int i16) {
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) f174678f.clone();
    }
}
