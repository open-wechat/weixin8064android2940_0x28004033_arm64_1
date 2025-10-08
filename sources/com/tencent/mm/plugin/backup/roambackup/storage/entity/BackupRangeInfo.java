package com.tencent.mm.plugin.backup.roambackup.storage.entity;

import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.wechat.aff.affroam.k;
import com.tencent.wechat.aff.affroam.l;
import com.tencent.wechat.aff.affroam.m;
import hh1.i;
import ih1.a;
import ih1.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kz2.r;
import oh5.j;
import ph5.h0;
import ph5.n0;
import r53.i3;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/storage/entity/BackupRangeInfo;", "Landroid/os/Parcelable;", "CREATOR", "ih1/a", "ih1/b", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class BackupRangeInfo implements Parcelable {
    public static final a CREATOR = new a(null);

    /* renamed from: d */
    public b f87303d;

    /* renamed from: e */
    public final List f87304e;

    /* renamed from: f */
    public final List f87305f;

    /* renamed from: g */
    public long f87306g;

    /* renamed from: h */
    public long f87307h;

    public BackupRangeInfo(b category, List labelIds, List talkers, long j16, long j17) {
        o.g(category, "category");
        o.g(labelIds, "labelIds");
        o.g(talkers, "talkers");
        this.f87303d = category;
        this.f87304e = labelIds;
        this.f87305f = talkers;
        this.f87306g = j16;
        this.f87307h = j17;
    }

    public final Collection a() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int iOrdinal = this.f87303d.ordinal();
        i iVar = i.f261624a;
        if (iOrdinal == 0) {
            return iVar.b();
        }
        if (iOrdinal == 1) {
            List ids = this.f87304e;
            o.g(ids, "ids");
            HashSet hashSet = new HashSet();
            Iterator it = ids.iterator();
            while (it.hasNext()) {
                ArrayList arrayListO2 = r.aa().o2(String.valueOf(((Number) it.next()).intValue()));
                if (arrayListO2 != null) {
                    h0.u(hashSet, arrayListO2);
                }
            }
            return n0.r0(hashSet, this.f87305f);
        }
        if (iOrdinal != 2) {
            throw new j();
        }
        List listB = iVar.b();
        HashSet hashSet2 = new HashSet();
        Cursor cursorX = ((u1) ((i3) j1.s(i3.class))).fa().x("@convInBox", null, null);
        while (cursorX.moveToNext()) {
            try {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorX);
                hashSet2.add(d3Var.h1());
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorX, th6);
                    throw th7;
                }
            }
        }
        ai5.b.a(cursorX, null);
        return n0.o0(listB, hashSet2);
    }

    public final com.tencent.wechat.aff.affroam.i b() {
        k kVar = new k();
        k kVar2 = new k();
        l lVar = new l();
        lVar.f202489d = this.f87306g;
        lVar.f202490e = this.f87307h;
        b bVar = this.f87303d;
        if (bVar == b.f270015d || bVar == b.f270017f) {
            kVar.f202467e.add(com.tencent.wechat.aff.affroam.j.kAll);
        }
        if (this.f87303d == b.f270017f) {
            kVar2.f202467e.add(com.tencent.wechat.aff.affroam.j.kFoldChatRoom);
        }
        if (this.f87303d == b.f270016e) {
            kVar.f202468f.addAll(this.f87304e);
            kVar.f202466d.addAll(this.f87305f);
        }
        m mVar = new m();
        mVar.f202494d = kVar;
        mVar.f202495e = kVar2;
        mVar.f202496f.add(lVar);
        com.tencent.wechat.aff.affroam.i iVar = new com.tencent.wechat.aff.affroam.i();
        iVar.f202453d.add(mVar);
        return iVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        boolean z16;
        boolean z17;
        if (!(obj instanceof BackupRangeInfo)) {
            return false;
        }
        BackupRangeInfo backupRangeInfo = (BackupRangeInfo) obj;
        if (this.f87303d != backupRangeInfo.f87303d) {
            return false;
        }
        List list = this.f87304e;
        if (list.size() != backupRangeInfo.f87304e.size()) {
            return false;
        }
        List list2 = this.f87305f;
        if (list2.size() != backupRangeInfo.f87305f.size() || this.f87306g != backupRangeInfo.f87306g || this.f87307h != backupRangeInfo.f87307h) {
            return false;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!backupRangeInfo.f87304e.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (!z16) {
            return false;
        }
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z17 = true;
        } else {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                if (!backupRangeInfo.f87305f.contains((String) it5.next())) {
                    z17 = false;
                    break;
                }
            }
            z17 = true;
        }
        return z17;
    }

    public int hashCode() {
        return (((((((this.f87303d.hashCode() * 31) + this.f87304e.hashCode()) * 31) + this.f87305f.hashCode()) * 31) + Long.hashCode(this.f87306g)) * 31) + Long.hashCode(this.f87307h);
    }

    public String toString() {
        return "BackupRangeInfo(category=" + this.f87303d + ", labelIds=" + this.f87304e + ", talkers=" + this.f87305f + ", startTime=" + this.f87306g + ", endTime=" + this.f87307h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f87303d.ordinal());
        parcel.writeString(n0.e0(this.f87304e, ",", null, null, 0, null, null, 62, null));
        parcel.writeStringList(this.f87305f);
        parcel.writeLong(this.f87306g);
        parcel.writeLong(this.f87307h);
    }

    public /* synthetic */ BackupRangeInfo(b bVar, List list, List list2, long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? b.f270015d : bVar, (i16 & 2) != 0 ? new ArrayList() : list, (i16 & 4) != 0 ? new ArrayList() : list2, (i16 & 8) != 0 ? 0L : j16, (i16 & 16) == 0 ? j17 : 0L);
    }
}
