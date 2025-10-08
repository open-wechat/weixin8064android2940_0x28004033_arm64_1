package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/network/ReqInfo;", "Landroid/os/Parcelable;", "mmkernel_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final /* data */ class ReqInfo implements Parcelable {
    public static final Parcelable.Creator<ReqInfo> CREATOR = new a3();

    /* renamed from: d */
    public final int f67812d;

    /* renamed from: e */
    public final String f67813e;

    /* renamed from: f */
    public final int f67814f;

    /* renamed from: g */
    public final int f67815g;

    /* renamed from: h */
    public final int f67816h;

    /* renamed from: i */
    public final int f67817i;

    /* renamed from: m */
    public final int f67818m;

    /* renamed from: n */
    public final int f67819n;

    /* renamed from: o */
    public final int f67820o;

    /* renamed from: p */
    public final int f67821p;

    /* renamed from: q */
    public final int f67822q;

    /* renamed from: r */
    public final int f67823r;

    /* renamed from: s */
    public final int f67824s;

    /* renamed from: t */
    public final int f67825t;

    /* renamed from: u */
    public final int f67826u;

    /* renamed from: v */
    public final boolean f67827v;

    public ReqInfo(int i16, String str, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47, boolean z16) {
        this.f67812d = i16;
        this.f67813e = str;
        this.f67814f = i17;
        this.f67815g = i18;
        this.f67816h = i19;
        this.f67817i = i26;
        this.f67818m = i27;
        this.f67819n = i28;
        this.f67820o = i29;
        this.f67821p = i36;
        this.f67822q = i37;
        this.f67823r = i38;
        this.f67824s = i39;
        this.f67825t = i46;
        this.f67826u = i47;
        this.f67827v = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReqInfo)) {
            return false;
        }
        ReqInfo reqInfo = (ReqInfo) obj;
        return this.f67812d == reqInfo.f67812d && kotlin.jvm.internal.o.b(this.f67813e, reqInfo.f67813e) && this.f67814f == reqInfo.f67814f && this.f67815g == reqInfo.f67815g && this.f67816h == reqInfo.f67816h && this.f67817i == reqInfo.f67817i && this.f67818m == reqInfo.f67818m && this.f67819n == reqInfo.f67819n && this.f67820o == reqInfo.f67820o && this.f67821p == reqInfo.f67821p && this.f67822q == reqInfo.f67822q && this.f67823r == reqInfo.f67823r && this.f67824s == reqInfo.f67824s && this.f67825t == reqInfo.f67825t && this.f67826u == reqInfo.f67826u && this.f67827v == reqInfo.f67827v;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f67812d) * 31;
        String str = this.f67813e;
        return ((((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f67814f)) * 31) + Integer.hashCode(this.f67815g)) * 31) + Integer.hashCode(this.f67816h)) * 31) + Integer.hashCode(this.f67817i)) * 31) + Integer.hashCode(this.f67818m)) * 31) + Integer.hashCode(this.f67819n)) * 31) + Integer.hashCode(this.f67820o)) * 31) + Integer.hashCode(this.f67821p)) * 31) + Integer.hashCode(this.f67822q)) * 31) + Integer.hashCode(this.f67823r)) * 31) + Integer.hashCode(this.f67824s)) * 31) + Integer.hashCode(this.f67825t)) * 31) + Integer.hashCode(this.f67826u)) * 31) + Boolean.hashCode(this.f67827v);
    }

    public String toString() {
        return "ReqInfo(type=" + this.f67812d + ", uri=" + this.f67813e + ", isKeepAlive=" + this.f67814f + ", cmdID=" + this.f67815g + ", options=" + this.f67816h + ", shortSupport=" + this.f67817i + ", isLongPolling=" + this.f67818m + ", newDNSBusinessType=" + this.f67819n + ", timeout=" + this.f67820o + ", longPollingTimeout=" + this.f67821p + ", isUserCmd=" + this.f67822q + ", mmReqRespHash=" + this.f67823r + ", newExtFlags=" + this.f67824s + ", isSingleSession=" + this.f67825t + ", useEcdh=" + this.f67826u + ", isBindCellular=" + this.f67827v + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f67812d);
        out.writeString(this.f67813e);
        out.writeInt(this.f67814f);
        out.writeInt(this.f67815g);
        out.writeInt(this.f67816h);
        out.writeInt(this.f67817i);
        out.writeInt(this.f67818m);
        out.writeInt(this.f67819n);
        out.writeInt(this.f67820o);
        out.writeInt(this.f67821p);
        out.writeInt(this.f67822q);
        out.writeInt(this.f67823r);
        out.writeInt(this.f67824s);
        out.writeInt(this.f67825t);
        out.writeInt(this.f67826u);
        out.writeInt(this.f67827v ? 1 : 0);
    }
}
