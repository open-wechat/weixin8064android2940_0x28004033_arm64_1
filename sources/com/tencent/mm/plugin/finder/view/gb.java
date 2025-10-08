package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class gb {

    /* renamed from: d, reason: collision with root package name */
    public static final gb f124243d;

    /* renamed from: e, reason: collision with root package name */
    public static final gb f124244e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ gb[] f124245f;

    static {
        gb gbVar = new gb("Up", 0);
        f124243d = gbVar;
        gb gbVar2 = new gb("Down", 1);
        f124244e = gbVar2;
        gb[] gbVarArr = {gbVar, gbVar2};
        f124245f = gbVarArr;
        wh5.b.a(gbVarArr);
    }

    public gb(String str, int i16) {
    }

    public static gb valueOf(String str) {
        return (gb) Enum.valueOf(gb.class, str);
    }

    public static gb[] values() {
        return (gb[]) f124245f.clone();
    }
}
