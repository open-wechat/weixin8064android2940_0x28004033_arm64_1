package com.tencent.mm.plugin.finder.feed;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class zx {

    /* renamed from: d, reason: collision with root package name */
    public static final zx f105470d;

    /* renamed from: e, reason: collision with root package name */
    public static final zx f105471e;

    /* renamed from: f, reason: collision with root package name */
    public static final zx f105472f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ zx[] f105473g;

    static {
        zx zxVar = new zx("Valid", 0);
        f105470d = zxVar;
        zx zxVar2 = new zx("TeenMode", 1);
        f105471e = zxVar2;
        zx zxVar3 = new zx("ConfigForbidden", 2);
        f105472f = zxVar3;
        zx[] zxVarArr = {zxVar, zxVar2, zxVar3};
        f105473g = zxVarArr;
        wh5.b.a(zxVarArr);
    }

    public zx(String str, int i16) {
    }

    public static zx valueOf(String str) {
        return (zx) Enum.valueOf(zx.class, str);
    }

    public static zx[] values() {
        return (zx[]) f105473g.clone();
    }

    public final boolean h() {
        return this == f105471e || this == f105472f;
    }

    public final sf2.h5 i() {
        return this == f105471e ? sf2.h5.f355390f : sf2.h5.f355391g;
    }
}
