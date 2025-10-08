package com.tencent.mm.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.InvalidClassException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lw0.d;
import oh5.l;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/msgsubscription/SubscribeMsgTmpItem;", "Landroid/os/Parcelable;", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SubscribeMsgTmpItem implements Parcelable {
    public static final Parcelable.Creator<SubscribeMsgTmpItem> CREATOR = new d();

    /* renamed from: d */
    public final String f67681d;

    /* renamed from: e */
    public final String f67682e;

    /* renamed from: f */
    public final String f67683f;

    /* renamed from: g */
    public final int f67684g;

    /* renamed from: h */
    public int f67685h;

    /* renamed from: i */
    public final ArrayList f67686i;

    /* renamed from: m */
    public int f67687m;

    /* renamed from: n */
    public boolean f67688n;

    /* renamed from: o */
    public long f67689o;

    /* renamed from: p */
    public boolean f67690p;

    /* renamed from: q */
    public final String f67691q;

    /* renamed from: r */
    public final boolean f67692r;

    /* renamed from: s */
    public final int f67693s;

    /* renamed from: t */
    public boolean f67694t;

    /* renamed from: u */
    public boolean f67695u;

    /* renamed from: v */
    public final String f67696v;

    /* renamed from: w */
    public boolean f67697w;

    /* renamed from: x */
    public boolean f67698x;

    /* renamed from: y */
    public int f67699y;

    /* renamed from: z */
    public final int f67700z;

    public SubscribeMsgTmpItem(String str, String str2, int i16, int i17, ArrayList arrayList, int i18, boolean z16, String str3, String str4, boolean z17, int i19, boolean z18, boolean z19, String str5, boolean z26, boolean z27, int i26, int i27) {
        this.f67682e = str;
        this.f67683f = str2;
        this.f67684g = i16;
        this.f67685h = i17;
        this.f67686i = arrayList;
        this.f67687m = i18;
        this.f67688n = z16;
        this.f67689o = 0L;
        this.f67681d = str3;
        this.f67690p = false;
        this.f67691q = str4;
        this.f67693s = i19;
        this.f67692r = z17;
        this.f67694t = z18;
        this.f67695u = z19;
        this.f67696v = str5;
        this.f67697w = z26;
        this.f67698x = z27;
        this.f67699y = i26;
        this.f67700z = i27;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SubscribeMsgTmpItem(title='" + this.f67682e + "', templateId='" + this.f67683f + "', templateType=" + this.f67684g + ", chooseStatus=" + this.f67685h + ", settingStatus=" + this.f67687m + ", settingStatus=" + this.f67687m + ", CREATOR=" + CREATOR + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeString(this.f67682e);
        dest.writeString(this.f67683f);
        dest.writeInt(this.f67684g);
        dest.writeInt(this.f67685h);
        ArrayList arrayList = this.f67686i;
        dest.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dest.writeSerializable((l) it.next());
        }
        dest.writeInt(this.f67687m);
        dest.writeByte(this.f67688n ? (byte) 1 : (byte) 0);
        dest.writeLong(this.f67689o);
        dest.writeString(this.f67681d);
        dest.writeByte(this.f67690p ? (byte) 1 : (byte) 0);
        dest.writeString(this.f67691q);
        dest.writeInt(this.f67693s);
        dest.writeInt(this.f67692r ? 1 : 0);
        dest.writeInt(this.f67694t ? 1 : 0);
        dest.writeInt(this.f67695u ? 1 : 0);
        dest.writeString(this.f67696v);
        dest.writeInt(this.f67697w ? 1 : 0);
        dest.writeInt(this.f67698x ? 1 : 0);
        dest.writeInt(this.f67699y);
        dest.writeInt(this.f67700z);
    }

    public SubscribeMsgTmpItem(String templateId, int i16, int i17, boolean z16) {
        o.g(templateId, "templateId");
        this.f67682e = "";
        this.f67683f = templateId;
        this.f67684g = i16;
        this.f67685h = -1;
        this.f67687m = i17;
        this.f67686i = new ArrayList();
        this.f67688n = z16;
        this.f67689o = 0L;
        this.f67681d = "";
        this.f67690p = false;
        this.f67691q = "";
        this.f67693s = -1;
        this.f67692r = false;
        this.f67694t = false;
        this.f67695u = false;
        this.f67696v = "";
        this.f67697w = false;
        this.f67698x = false;
    }

    public SubscribeMsgTmpItem(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        this.f67682e = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f67683f = string2 == null ? "" : string2;
        this.f67684g = parcel.readInt();
        this.f67685h = parcel.readInt();
        int i16 = parcel.readInt();
        this.f67686i = new ArrayList(Math.min(i16, 1024));
        while (i16 != 0) {
            try {
                ArrayList arrayList = this.f67686i;
                Serializable serializable = parcel.readSerializable();
                o.e(serializable, "null cannot be cast to non-null type kotlin.Pair<kotlin.String, kotlin.String>");
                arrayList.add((l) serializable);
                i16--;
            } catch (InvalidClassException unused) {
            }
        }
        this.f67687m = parcel.readInt();
        this.f67688n = parcel.readByte() != 0;
        this.f67689o = parcel.readLong();
        String string3 = parcel.readString();
        this.f67681d = string3 == null ? "" : string3;
        this.f67690p = parcel.readByte() != 0;
        String string4 = parcel.readString();
        this.f67691q = string4 == null ? "" : string4;
        this.f67693s = parcel.readInt();
        this.f67692r = parcel.readInt() == 1;
        this.f67694t = parcel.readInt() == 1;
        this.f67695u = parcel.readInt() == 1;
        String string5 = parcel.readString();
        this.f67696v = string5 != null ? string5 : "";
        this.f67697w = parcel.readInt() == 1;
        this.f67698x = parcel.readInt() == 1;
        this.f67699y = parcel.readInt();
        if (parcel.dataAvail() > 0) {
            this.f67700z = parcel.readInt();
        }
    }
}
