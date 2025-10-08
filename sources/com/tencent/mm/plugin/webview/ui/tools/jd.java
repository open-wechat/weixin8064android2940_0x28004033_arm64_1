package com.tencent.mm.plugin.webview.ui.tools;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class jd {

    /* renamed from: d, reason: collision with root package name */
    public static final jd f174825d;

    /* renamed from: e, reason: collision with root package name */
    public static final jd f174826e;

    /* renamed from: f, reason: collision with root package name */
    public static final jd f174827f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ jd[] f174828g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f174829h;

    static {
        jd jdVar = new jd("InitialConfig", 0);
        f174825d = jdVar;
        jd jdVar2 = new jd("JsApi", 1);
        f174826e = jdVar2;
        jd jdVar3 = new jd("MiniProgramJsApi", 2);
        f174827f = jdVar3;
        jd[] jdVarArr = {jdVar, jdVar2, jdVar3};
        f174828g = jdVarArr;
        f174829h = wh5.b.a(jdVarArr);
    }

    public jd(String str, int i16) {
    }

    public static jd valueOf(String str) {
        return (jd) Enum.valueOf(jd.class, str);
    }

    public static jd[] values() {
        return (jd[]) f174828g.clone();
    }
}
