package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public enum ef {
    None("", 0),
    Gradient("heat", 2),
    Aggregation("honey", 3),
    ArcLine("arcline", 4),
    GLModel("model", 5),
    Trail("trail", 6),
    Scatter("scatter", 7);


    /* renamed from: h, reason: collision with root package name */
    public final String f30683h;

    /* renamed from: i, reason: collision with root package name */
    private final int f30684i;

    ef(String str, int i16) {
        this.f30683h = str;
        this.f30684i = i16;
    }

    public static ef a(int i16) {
        for (ef efVar : values()) {
            if (efVar.f30684i == i16) {
                return efVar;
            }
        }
        return None;
    }

    private static ef b(String str) {
        for (ef efVar : values()) {
            if (efVar.a(str)) {
                return efVar;
            }
        }
        return None;
    }

    private boolean b(int i16) {
        return this.f30684i == i16;
    }

    public final boolean a(String str) {
        return this.f30683h.equals(str);
    }

    private String a() {
        return this.f30683h;
    }
}
