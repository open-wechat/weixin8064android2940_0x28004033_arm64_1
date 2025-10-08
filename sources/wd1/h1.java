package wd1;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f390661a;

    /* renamed from: b, reason: collision with root package name */
    public String f390662b;

    /* renamed from: c, reason: collision with root package name */
    public String f390663c;

    /* renamed from: d, reason: collision with root package name */
    public final String f390664d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f390665e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f390666f;

    /* renamed from: g, reason: collision with root package name */
    public String f390667g;

    /* renamed from: h, reason: collision with root package name */
    public final int f390668h;

    public h1(int i16, String str, String str2, String str3, Bitmap bitmap, boolean z16, String iconUrl, int i17) {
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        this.f390661a = i16;
        this.f390662b = str;
        this.f390663c = str2;
        this.f390664d = str3;
        this.f390665e = bitmap;
        this.f390666f = z16;
        this.f390667g = iconUrl;
        this.f390668h = i17;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h1(int i16, String str, String str2, String str3, boolean z16, String iconUrl, int i17) {
        this(i16, str, str2, str3, null, z16, iconUrl, i17);
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
    }

    public h1(int i16, String str, String str2, String str3, boolean z16, Bitmap bitmap, int i17) {
        this(i16, str, str2, str3, bitmap, z16, "", i17);
    }

    public h1(int i16, String str, String str2, boolean z16) {
        this(i16, str, "", str2, null, z16, "", 0);
    }
}
