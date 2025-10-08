package com.tencent.mm.plugin.appbrand.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import j11.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/api/WeAppOpenDeclarePromptBundle;", "Landroid/os/Parcelable;", "protocol-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class WeAppOpenDeclarePromptBundle implements Parcelable {
    public static final Parcelable.Creator<WeAppOpenDeclarePromptBundle> CREATOR = new x0();

    /* renamed from: d, reason: collision with root package name */
    public int f70640d;

    /* renamed from: e, reason: collision with root package name */
    public String f70641e;

    /* renamed from: f, reason: collision with root package name */
    public String f70642f;

    /* renamed from: g, reason: collision with root package name */
    public String f70643g;

    /* renamed from: h, reason: collision with root package name */
    public String f70644h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f70645i;

    public WeAppOpenDeclarePromptBundle() {
        this(0, null, null, null, null, false, 63, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeAppOpenDeclarePromptBundle)) {
            return false;
        }
        WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = (WeAppOpenDeclarePromptBundle) obj;
        return this.f70640d == weAppOpenDeclarePromptBundle.f70640d && o.b(this.f70641e, weAppOpenDeclarePromptBundle.f70641e) && o.b(this.f70642f, weAppOpenDeclarePromptBundle.f70642f) && o.b(this.f70643g, weAppOpenDeclarePromptBundle.f70643g) && o.b(this.f70644h, weAppOpenDeclarePromptBundle.f70644h) && this.f70645i == weAppOpenDeclarePromptBundle.f70645i;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f70640d) * 31;
        String str = this.f70641e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70642f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70643g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f70644h;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.f70645i);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WeAppOpenDeclarePromptBundle(bizType=");
        sb6.append(this.f70640d);
        sb6.append(", funcI=");
        sb6.append(this.f70641e);
        sb6.append(", promptTitle=");
        String str = this.f70642f;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", promptMessage=");
        String str2 = this.f70643g;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(", promptOkBtnText=");
        String str3 = this.f70644h;
        sb6.append(str3 != null ? str3 : "");
        sb6.append(", cancelabl=");
        sb6.append(x8.m1(Boolean.valueOf(this.f70645i), false));
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f70640d);
        out.writeString(this.f70641e);
        out.writeString(this.f70642f);
        out.writeString(this.f70643g);
        out.writeString(this.f70644h);
        out.writeInt(this.f70645i ? 1 : 0);
    }

    public WeAppOpenDeclarePromptBundle(int i16, String str, String str2, String str3, String str4, boolean z16) {
        this.f70640d = i16;
        this.f70641e = str;
        this.f70642f = str2;
        this.f70643g = str3;
        this.f70644h = str4;
        this.f70645i = z16;
    }

    public /* synthetic */ WeAppOpenDeclarePromptBundle(int i16, String str, String str2, String str3, String str4, boolean z16, int i17, i iVar) {
        this((i17 & 1) != 0 ? 0 : i16, (i17 & 2) != 0 ? null : str, (i17 & 4) != 0 ? null : str2, (i17 & 8) != 0 ? null : str3, (i17 & 16) == 0 ? str4 : null, (i17 & 32) != 0 ? false : z16);
    }
}
