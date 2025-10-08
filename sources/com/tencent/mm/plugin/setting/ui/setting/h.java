package com.tencent.mm.plugin.setting.ui.setting;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f151619d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ h[] f151620e;

    static {
        h hVar = new h("White", 0);
        h hVar2 = new h("Normal", 1);
        f151619d = hVar2;
        h[] hVarArr = {hVar, hVar2};
        f151620e = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f151620e.clone();
    }
}
