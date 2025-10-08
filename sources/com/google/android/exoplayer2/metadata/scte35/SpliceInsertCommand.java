package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s8.c;
import s8.d;

/* loaded from: classes15.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new c();

    /* renamed from: d, reason: collision with root package name */
    public final long f25773d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f25774e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25775f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f25776g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f25777h;

    /* renamed from: i, reason: collision with root package name */
    public final long f25778i;

    /* renamed from: m, reason: collision with root package name */
    public final long f25779m;

    /* renamed from: n, reason: collision with root package name */
    public final List f25780n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f25781o;

    /* renamed from: p, reason: collision with root package name */
    public final long f25782p;

    /* renamed from: q, reason: collision with root package name */
    public final int f25783q;

    /* renamed from: r, reason: collision with root package name */
    public final int f25784r;

    /* renamed from: s, reason: collision with root package name */
    public final int f25785s;

    public SpliceInsertCommand(long j16, boolean z16, boolean z17, boolean z18, boolean z19, long j17, long j18, List list, boolean z26, long j19, int i16, int i17, int i18) {
        this.f25773d = j16;
        this.f25774e = z16;
        this.f25775f = z17;
        this.f25776g = z18;
        this.f25777h = z19;
        this.f25778i = j17;
        this.f25779m = j18;
        this.f25780n = Collections.unmodifiableList(list);
        this.f25781o = z26;
        this.f25782p = j19;
        this.f25783q = i16;
        this.f25784r = i17;
        this.f25785s = i18;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f25773d);
        parcel.writeByte(this.f25774e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25775f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25776g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25777h ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25778i);
        parcel.writeLong(this.f25779m);
        List list = this.f25780n;
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            d dVar = (d) list.get(i17);
            parcel.writeInt(dVar.f353726a);
            parcel.writeLong(dVar.f353727b);
            parcel.writeLong(dVar.f353728c);
        }
        parcel.writeByte(this.f25781o ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25782p);
        parcel.writeInt(this.f25783q);
        parcel.writeInt(this.f25784r);
        parcel.writeInt(this.f25785s);
    }

    public SpliceInsertCommand(Parcel parcel, c cVar) {
        this.f25773d = parcel.readLong();
        this.f25774e = parcel.readByte() == 1;
        this.f25775f = parcel.readByte() == 1;
        this.f25776g = parcel.readByte() == 1;
        this.f25777h = parcel.readByte() == 1;
        this.f25778i = parcel.readLong();
        this.f25779m = parcel.readLong();
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new d(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f25780n = Collections.unmodifiableList(arrayList);
        this.f25781o = parcel.readByte() == 1;
        this.f25782p = parcel.readLong();
        this.f25783q = parcel.readInt();
        this.f25784r = parcel.readInt();
        this.f25785s = parcel.readInt();
    }
}
