package com.tencent.mm.ui.mmfb.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public final class AccessToken implements Parcelable {
    public static final Parcelable.Creator<AccessToken> CREATOR;

    /* renamed from: d */
    public final Date f196013d;

    /* renamed from: e */
    public final Set f196014e;

    /* renamed from: f */
    public final Set f196015f;

    /* renamed from: g */
    public final Set f196016g;

    /* renamed from: h */
    public final String f196017h;

    /* renamed from: i */
    public final Date f196018i;

    /* renamed from: m */
    public final String f196019m;

    /* renamed from: n */
    public final String f196020n;

    /* renamed from: o */
    public final Date f196021o;

    /* renamed from: p */
    public final String f196022p;

    static {
        new Date(Database.DictDefaultMatchValue);
        new Date();
        CREATOR = new a();
    }

    public AccessToken(Parcel parcel) {
        this.f196013d = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        this.f196014e = Collections.unmodifiableSet(new HashSet(arrayList));
        arrayList.clear();
        parcel.readStringList(arrayList);
        this.f196015f = Collections.unmodifiableSet(new HashSet(arrayList));
        arrayList.clear();
        parcel.readStringList(arrayList);
        this.f196016g = Collections.unmodifiableSet(new HashSet(arrayList));
        this.f196017h = parcel.readString();
        this.f196018i = new Date(parcel.readLong());
        this.f196019m = parcel.readString();
        this.f196020n = parcel.readString();
        this.f196021o = new Date(parcel.readLong());
        this.f196022p = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        if (this.f196013d.equals(accessToken.f196013d) && this.f196014e.equals(accessToken.f196014e) && this.f196015f.equals(accessToken.f196015f) && this.f196016g.equals(accessToken.f196016g) && this.f196017h.equals(accessToken.f196017h) && this.f196018i.equals(accessToken.f196018i)) {
            String str = accessToken.f196019m;
            String str2 = this.f196019m;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.f196020n.equals(accessToken.f196020n) && this.f196021o.equals(accessToken.f196021o)) {
                    String str3 = accessToken.f196022p;
                    String str4 = this.f196022p;
                    if (str4 == null) {
                        if (str3 == null) {
                            return true;
                        }
                    } else if (str4.equals(str3)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((u5.CTRL_INDEX + this.f196013d.hashCode()) * 31) + this.f196014e.hashCode()) * 31) + this.f196015f.hashCode()) * 31) + this.f196016g.hashCode()) * 31) + this.f196017h.hashCode()) * 31) + this.f196018i.hashCode()) * 31;
        String str = this.f196019m;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f196020n.hashCode()) * 31) + this.f196021o.hashCode()) * 31;
        String str2 = this.f196022p;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("{AccessToken token:null permissions:");
        Set set = this.f196014e;
        if (set == null) {
            sb6.append("null");
        } else {
            sb6.append("[");
            sb6.append(TextUtils.join(", ", set));
            sb6.append("]");
        }
        sb6.append("}");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f196013d.getTime());
        parcel.writeStringList(new ArrayList(this.f196014e));
        parcel.writeStringList(new ArrayList(this.f196015f));
        parcel.writeStringList(new ArrayList(this.f196016g));
        parcel.writeString(this.f196017h);
        parcel.writeLong(this.f196018i.getTime());
        parcel.writeString(this.f196019m);
        parcel.writeString(this.f196020n);
        parcel.writeLong(this.f196021o.getTime());
        parcel.writeString(this.f196022p);
    }
}
