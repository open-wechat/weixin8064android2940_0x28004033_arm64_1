package com.tencent.mm.plugin.clean;

import android.os.Parcel;
import android.os.Parcelable;
import ho1.y;
import ho1.z;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.r0;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"com/tencent/mm/plugin/clean/CleanService$SelectedItems", "Landroid/os/Parcelable;", "CREATOR", "ho1/y", "ho1/z", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CleanService$SelectedItems implements Parcelable {
    public static final y CREATOR = new y(null);

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f90260d = new HashMap();

    public final int a() {
        Collection collectionValues = this.f90260d.values();
        o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((z) it.next()).f263765b.size();
        }
        return size;
    }

    public final long b() {
        Collection collectionValues = this.f90260d.values();
        o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            j16 += ((z) it.next()).f263764a;
        }
        return j16;
    }

    public final Set c(String username) {
        HashSet hashSet;
        o.g(username, "username");
        z zVar = (z) this.f90260d.get(username);
        return (zVar == null || (hashSet = zVar.f263765b) == null) ? r0.f327433d : hashSet;
    }

    public final CleanService$SelectedItems d(CleanService$SelectedItems cleanService$SelectedItems) {
        if (cleanService$SelectedItems == null) {
            return this;
        }
        for (Map.Entry entry : cleanService$SelectedItems.f90260d.entrySet()) {
            String str = (String) entry.getKey();
            z zVar = (z) entry.getValue();
            HashMap map = this.f90260d;
            z zVar2 = (z) map.get(str);
            if (zVar2 == null) {
                map.put(str, zVar);
            } else {
                zVar2.f263764a += zVar.f263764a;
                zVar2.f263765b.addAll(zVar.f263765b);
            }
        }
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e(String username, long j16, long j17) {
        o.g(username, "username");
        HashMap map = this.f90260d;
        z zVar = (z) map.get(username);
        if (zVar == null) {
            zVar = new z();
            map.put(username, zVar);
        }
        if (zVar.f263765b.add(Long.valueOf(j16))) {
            zVar.f263764a += j17;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        HashMap map = this.f90260d;
        dest.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            z zVar = (z) entry.getValue();
            HashSet hashSet = zVar.f263765b;
            if (!hashSet.isEmpty()) {
                dest.writeString(str);
                dest.writeLong(zVar.f263764a);
                dest.writeInt(hashSet.size());
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l16 = (Long) it.next();
                    o.d(l16);
                    dest.writeLong(l16.longValue());
                }
            }
        }
    }
}
