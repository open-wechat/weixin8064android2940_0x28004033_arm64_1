package sn;

import android.media.AudioRecord;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class d extends AudioRecord {
    public d(int i16, int i17, int i18, int i19, int i26) {
        super(i16, i17, i18, i19, i26);
        int iHashCode = hashCode();
        f.f357573d++;
        m2.o("MicroMsg.MMAudioManager", "mm audio record init [%d] mmInitCount[%d] mmReleaseCount[%d]", Integer.valueOf(iHashCode), Integer.valueOf(f.f357573d), Integer.valueOf(f.f357574e));
        HashMap map = f.f357575f;
        Integer numValueOf = Integer.valueOf(iHashCode);
        boolean z16 = x8.f182599a;
        map.put(numValueOf, c4.b(true));
        f.a();
    }

    @Override // android.media.AudioRecord
    public void release() {
        super.release();
        int iHashCode = hashCode();
        HashMap map = f.f357575f;
        if (map.containsKey(Integer.valueOf(iHashCode))) {
            f.f357574e++;
            m2.o("MicroMsg.MMAudioManager", "mm audio record release [%d] mmInitCount[%d] mmReleaseCount[%d]", Integer.valueOf(iHashCode), Integer.valueOf(f.f357573d), Integer.valueOf(f.f357574e));
            map.remove(Integer.valueOf(iHashCode));
        }
    }
}
