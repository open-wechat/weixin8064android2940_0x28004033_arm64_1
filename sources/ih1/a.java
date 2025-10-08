package ih1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.wechat.aff.affroam.j;
import com.tencent.wechat.aff.affroam.k;
import com.tencent.wechat.aff.affroam.m;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.n0;

/* loaded from: classes7.dex */
public final class a implements Parcelable.Creator {
    public a(i iVar) {
    }

    public final BackupRangeInfo a(com.tencent.wechat.aff.affroam.i affRange) {
        l lVar;
        o.g(affRange, "affRange");
        m mVar = (m) affRange.f202453d.get(0);
        if (mVar.f202496f.size() > 0) {
            LinkedList linkedList = mVar.f202496f;
            lVar = new l(Long.valueOf(((com.tencent.wechat.aff.affroam.l) linkedList.get(0)).f202489d), Long.valueOf(((com.tencent.wechat.aff.affroam.l) linkedList.get(0)).f202490e));
        } else {
            lVar = new l(0L, 0L);
        }
        long jLongValue = ((Number) lVar.f319907d).longValue();
        long jLongValue2 = ((Number) lVar.f319908e).longValue();
        if (mVar.f202494d.f202467e.contains(j.kAll)) {
            k kVar = mVar.f202495e;
            return (kVar == null || !kVar.f202467e.contains(j.kFoldChatRoom)) ? new BackupRangeInfo(b.f270015d, null, null, jLongValue, jLongValue2, 6, null) : new BackupRangeInfo(b.f270017f, null, null, jLongValue, jLongValue2, 6, null);
        }
        b bVar = b.f270016e;
        LinkedList linkedList2 = mVar.f202494d.f202468f;
        o.f(linkedList2, "getInSpecialLabel(...)");
        List listT0 = n0.T0(linkedList2);
        LinkedList linkedList3 = mVar.f202494d.f202466d;
        o.f(linkedList3, "getIsExactUsername(...)");
        return new BackupRangeInfo(bVar, listT0, n0.T0(linkedList3), jLongValue, jLongValue2);
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        if (i16 < 0 || i16 >= ((ph5.b) b.f270019h).d()) {
            b bVar = b.f270015d;
            i16 = 0;
        }
        b bVar2 = (b) ((wh5.c) b.f270019h).get(i16);
        ArrayList arrayList = new ArrayList();
        String string = parcel.readString();
        if (string != null) {
            for (String str : wk5.n0.a0(string, new char[]{','}, false, 0, 6, null)) {
                Integer numValueOf = str.length() > 0 ? Integer.valueOf(Integer.parseInt(str)) : null;
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        parcel.readStringList(arrayList2);
        return new BackupRangeInfo(bVar2, arrayList, arrayList2, parcel.readLong(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BackupRangeInfo[i16];
    }
}
