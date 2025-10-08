package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f196459d;

    static {
        c[] cVarArr = {new c("SOURCE_SEND_SELF", 0, 1), new c("SOURCE_SEND_OTHER", 1, 2)};
        f196459d = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f196459d.clone();
    }
}
