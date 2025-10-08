package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s8.f;
import s8.g;
import s8.h;

/* loaded from: classes15.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new f();

    /* renamed from: d, reason: collision with root package name */
    public final List f25786d;

    public SpliceScheduleCommand(List list) {
        this.f25786d = Collections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        List list = this.f25786d;
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            h hVar = (h) list.get(i17);
            parcel.writeLong(hVar.f353731a);
            parcel.writeByte(hVar.f353732b ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f353733c ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f353734d ? (byte) 1 : (byte) 0);
            List list2 = hVar.f353736f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i18 = 0; i18 < size2; i18++) {
                g gVar = (g) list2.get(i18);
                parcel.writeInt(gVar.f353729a);
                parcel.writeLong(gVar.f353730b);
            }
            parcel.writeLong(hVar.f353735e);
            parcel.writeByte(hVar.f353737g ? (byte) 1 : (byte) 0);
            parcel.writeLong(hVar.f353738h);
            parcel.writeInt(hVar.f353739i);
            parcel.writeInt(hVar.f353740j);
            parcel.writeInt(hVar.f353741k);
        }
    }

    public SpliceScheduleCommand(Parcel parcel, f fVar) {
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new h(parcel));
        }
        this.f25786d = Collections.unmodifiableList(arrayList);
    }
}
