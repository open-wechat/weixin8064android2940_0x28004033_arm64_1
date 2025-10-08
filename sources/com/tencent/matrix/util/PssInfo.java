package com.tencent.matrix.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import vi.j;
import vi.w;
import vi.y;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/matrix/util/PssInfo;", "Landroid/os/Parcelable;", "vi/y", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class PssInfo implements Parcelable {

    /* renamed from: d */
    public int f34527d;

    /* renamed from: e */
    public int f34528e;

    /* renamed from: f */
    public int f34529f;

    /* renamed from: g */
    public int f34530g;

    /* renamed from: h */
    public int f34531h;

    /* renamed from: i */
    public int f34532i;

    /* renamed from: m */
    public int f34533m;

    /* renamed from: n */
    public int f34534n;

    /* renamed from: o */
    public int f34535o;

    /* renamed from: p */
    public int f34536p;

    /* renamed from: q */
    public int f34537q;

    /* renamed from: r */
    public int f34538r;

    /* renamed from: s */
    public static final y f34526s = new y(null);
    public static final Parcelable.Creator<PssInfo> CREATOR = new w();

    public PssInfo(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39) {
        this.f34527d = i16;
        this.f34528e = i17;
        this.f34529f = i18;
        this.f34530g = i19;
        this.f34531h = i26;
        this.f34532i = i27;
        this.f34533m = i28;
        this.f34534n = i29;
        this.f34535o = i36;
        this.f34536p = i37;
        this.f34537q = i38;
        this.f34538r = i39;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("total", this.f34527d);
            jSONObject2.put("java", this.f34528e);
            jSONObject2.put("native", this.f34529f);
            jSONObject2.put("graphic", this.f34530g);
            jSONObject2.put("system", this.f34531h);
            jSONObject2.put("swap", this.f34532i);
            jSONObject2.put("code", this.f34533m);
            jSONObject2.put("stack", this.f34534n);
            jSONObject2.put("other", this.f34535o);
            jSONObject2.put("javaIncludingSwap", this.f34536p);
            jSONObject2.put("nativeIncludingSwap", this.f34537q);
            jSONObject2.put("otherIncludingSwap", this.f34538r);
            return jSONObject2;
        } catch (Throwable th6) {
            j.d("Matrix.MemoryInfoFactory", th6, "", new Object[0]);
            return jSONObject;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PssInfo)) {
            return false;
        }
        PssInfo pssInfo = (PssInfo) obj;
        return this.f34527d == pssInfo.f34527d && this.f34528e == pssInfo.f34528e && this.f34529f == pssInfo.f34529f && this.f34530g == pssInfo.f34530g && this.f34531h == pssInfo.f34531h && this.f34532i == pssInfo.f34532i && this.f34533m == pssInfo.f34533m && this.f34534n == pssInfo.f34534n && this.f34535o == pssInfo.f34535o && this.f34536p == pssInfo.f34536p && this.f34537q == pssInfo.f34537q && this.f34538r == pssInfo.f34538r;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.f34527d * 31) + this.f34528e) * 31) + this.f34529f) * 31) + this.f34530g) * 31) + this.f34531h) * 31) + this.f34532i) * 31) + this.f34533m) * 31) + this.f34534n) * 31) + this.f34535o) * 31) + this.f34536p) * 31) + this.f34537q) * 31) + this.f34538r;
    }

    public String toString() {
        String str = String.format("%-21s %-21s %-21s %-21s %-21s %-21s %-21s %-21s %-21s %-21s %-21s %-21s", Arrays.copyOf(new Object[]{"totalPss=" + this.f34527d + " K", "Java=" + this.f34528e + " K", "Native=" + this.f34529f + " K", "Graphic=" + this.f34530g + " K", "System=" + this.f34531h + " K", "Swap=" + this.f34532i + " K", "Code=" + this.f34533m + " K", "Stack=" + this.f34534n + " K", "PrivateOther=" + this.f34535o + " K", "JavaIncludingSwap=" + this.f34536p + " K", "NativeIncludingSwap=" + this.f34537q + " K", "OtherIncludingSwap=" + this.f34538r + " K"}, 12));
        o.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f34527d);
        parcel.writeInt(this.f34528e);
        parcel.writeInt(this.f34529f);
        parcel.writeInt(this.f34530g);
        parcel.writeInt(this.f34531h);
        parcel.writeInt(this.f34532i);
        parcel.writeInt(this.f34533m);
        parcel.writeInt(this.f34534n);
        parcel.writeInt(this.f34535o);
        parcel.writeInt(this.f34536p);
        parcel.writeInt(this.f34537q);
        parcel.writeInt(this.f34538r);
    }

    public /* synthetic */ PssInfo(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, i iVar) {
        this((i46 & 1) != 0 ? -1 : i16, (i46 & 2) != 0 ? -1 : i17, (i46 & 4) != 0 ? -1 : i18, (i46 & 8) != 0 ? -1 : i19, (i46 & 16) != 0 ? -1 : i26, (i46 & 32) != 0 ? -1 : i27, (i46 & 64) != 0 ? -1 : i28, (i46 & 128) != 0 ? -1 : i29, (i46 & 256) != 0 ? -1 : i36, (i46 & 512) != 0 ? -1 : i37, (i46 & 1024) != 0 ? -1 : i38, (i46 & 2048) == 0 ? i39 : -1);
    }
}
