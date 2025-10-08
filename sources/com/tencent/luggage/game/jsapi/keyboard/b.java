package com.tencent.luggage.game.jsapi.keyboard;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final a f28733d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f28734e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f28735f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f28736g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f28737h;

    static {
        b bVar = new b("TEXT", 0);
        f28734e = bVar;
        b bVar2 = new b("EMOJI", 1);
        f28735f = bVar2;
        b bVar3 = new b("NUMBER", 2);
        f28736g = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f28737h = bVarArr;
        wh5.b.a(bVarArr);
        f28733d = new a(null);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f28737h.clone();
    }
}
