package com.tencent.mm.ui.tipsbar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f196707d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f196708e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f196709f;

    static {
        c cVar = new c("MODE_FOLD", 0);
        f196707d = cVar;
        c cVar2 = new c("MODE_EXPAND", 1);
        f196708e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f196709f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f196709f.clone();
    }
}
