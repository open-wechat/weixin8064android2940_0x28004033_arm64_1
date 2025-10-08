package mj5;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b f305641a;

    /* renamed from: b, reason: collision with root package name */
    public final rj5.g f305642b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f305643c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f305644d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f305645e;

    /* renamed from: f, reason: collision with root package name */
    public final String f305646f;

    /* renamed from: g, reason: collision with root package name */
    public final int f305647g;

    public c(b kind, rj5.g metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i16, String str2, byte[] bArr) {
        o.g(kind, "kind");
        o.g(metadataVersion, "metadataVersion");
        this.f305641a = kind;
        this.f305642b = metadataVersion;
        this.f305643c = strArr;
        this.f305644d = strArr2;
        this.f305645e = strArr3;
        this.f305646f = str;
        this.f305647g = i16;
    }

    public String toString() {
        return this.f305641a + " version=" + this.f305642b;
    }
}
