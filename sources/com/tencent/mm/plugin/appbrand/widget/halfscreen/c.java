package com.tencent.mm.plugin.appbrand.widget.halfscreen;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f85899d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f85900e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f85901f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f85902g;

    static {
        c cVar = new c("WINDOW_INSETS_CHANGE", 0);
        f85899d = cVar;
        c cVar2 = new c("INIT_CONFIG_UPDATED", 1);
        f85900e = cVar2;
        c cVar3 = new c("WXA_COLD_LAUNCH", 2);
        f85901f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f85902g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f85902g.clone();
    }
}
