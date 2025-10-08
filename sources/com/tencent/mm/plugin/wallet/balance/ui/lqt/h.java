package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final g f168170d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ h[] f168171e;

    static {
        h[] hVarArr = {new h("None", 0, 0), new h("PlainText", 1, 1), new h("RecommendedAmount", 2, 2)};
        f168171e = hVarArr;
        wh5.b.a(hVarArr);
        f168170d = new g(null);
    }

    public h(String str, int i16, int i17) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f168171e.clone();
    }
}
