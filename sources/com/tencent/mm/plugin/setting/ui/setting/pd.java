package com.tencent.mm.plugin.setting.ui.setting;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class pd {

    /* renamed from: d, reason: collision with root package name */
    public static final pd f151905d;

    /* renamed from: e, reason: collision with root package name */
    public static final pd f151906e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ pd[] f151907f;

    static {
        pd pdVar = new pd("TestDisable", 0);
        f151905d = pdVar;
        pd pdVar2 = new pd("TestMode", 1);
        f151906e = pdVar2;
        pd[] pdVarArr = {pdVar, pdVar2};
        f151907f = pdVarArr;
        wh5.b.a(pdVarArr);
    }

    public pd(String str, int i16) {
    }

    public static pd valueOf(String str) {
        return (pd) Enum.valueOf(pd.class, str);
    }

    public static pd[] values() {
        return (pd[]) f151907f.clone();
    }
}
