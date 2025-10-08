package com.tencent.mm.feature.exdevice;

import android.os.Parcel;
import android.os.Parcelable;
import c75.c;
import iz.e;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class NetworkDeviceInfo implements c, Parcelable {
    public static final Parcelable.Creator<NetworkDeviceInfo> CREATOR = new e();

    /* renamed from: d */
    public String f62743d;

    /* renamed from: e */
    public String f62744e;

    /* renamed from: f */
    public String f62745f;

    /* renamed from: g */
    public String f62746g;

    /* renamed from: h */
    public String f62747h;

    /* renamed from: i */
    public String f62748i;

    /* renamed from: m */
    public String f62749m;

    /* renamed from: n */
    public final int f62750n;

    /* renamed from: o */
    public boolean f62751o;

    /* renamed from: p */
    public int f62752p;

    /* renamed from: q */
    public LinkedList f62753q;

    public NetworkDeviceInfo() {
        this.f62751o = false;
        this.f62752p = 0;
        this.f62753q = null;
    }

    public boolean a(int i16) {
        LinkedList linkedList = this.f62753q;
        if (linkedList != null && !linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()).intValue() == i16) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f62743d);
        parcel.writeString(this.f62744e);
        parcel.writeString(this.f62745f);
        parcel.writeString(this.f62746g);
        parcel.writeString(this.f62747h);
        parcel.writeString(this.f62748i);
        parcel.writeString(this.f62749m);
        parcel.writeInt(this.f62750n);
        parcel.writeByte(this.f62751o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f62752p);
        parcel.writeList(this.f62753q);
    }

    public NetworkDeviceInfo(Parcel parcel) {
        this.f62751o = false;
        this.f62752p = 0;
        this.f62753q = null;
        this.f62743d = parcel.readString();
        this.f62744e = parcel.readString();
        this.f62745f = parcel.readString();
        this.f62746g = parcel.readString();
        this.f62747h = parcel.readString();
        this.f62748i = parcel.readString();
        this.f62749m = parcel.readString();
        this.f62750n = parcel.readInt();
        this.f62751o = parcel.readByte() != 0;
        this.f62752p = parcel.readInt();
        LinkedList linkedList = new LinkedList();
        this.f62753q = linkedList;
        parcel.readList(linkedList, Integer.class.getClassLoader());
    }
}
