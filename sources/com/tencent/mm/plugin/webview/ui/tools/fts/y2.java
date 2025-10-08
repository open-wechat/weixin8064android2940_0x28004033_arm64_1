package com.tencent.mm.plugin.webview.ui.tools.fts;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class y2 {

    /* renamed from: d, reason: collision with root package name */
    public static final y2 f174667d;

    /* renamed from: e, reason: collision with root package name */
    public static final y2 f174668e;

    /* renamed from: f, reason: collision with root package name */
    public static final y2 f174669f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y2[] f174670g;

    static {
        y2 y2Var = new y2("MODE_INIT", 0);
        f174667d = y2Var;
        y2 y2Var2 = new y2("MODE_CANCEL", 1);
        f174668e = y2Var2;
        y2 y2Var3 = new y2("MODE_TRANS", 2);
        f174669f = y2Var3;
        y2[] y2VarArr = {y2Var, y2Var2, y2Var3};
        f174670g = y2VarArr;
        wh5.b.a(y2VarArr);
    }

    public y2(String str, int i16) {
    }

    public static y2 valueOf(String str) {
        return (y2) Enum.valueOf(y2.class, str);
    }

    public static y2[] values() {
        return (y2[]) f174670g.clone();
    }
}
