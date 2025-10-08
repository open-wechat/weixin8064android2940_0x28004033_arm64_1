package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final e f176050e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f176051f;

    /* renamed from: d, reason: collision with root package name */
    public final int f176052d;

    static {
        f[] fVarArr = {new f("TEXT", 0, 0), new f("EMOJI", 1, 1), new f("APPMSG", 2, 2)};
        f176051f = fVarArr;
        wh5.b.a(fVarArr);
        f176050e = new e(null);
    }

    public f(String str, int i16, int i17) {
        this.f176052d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f176051f.clone();
    }
}
