package sn;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class e extends AudioTrack {
    public e(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        int iHashCode = hashCode();
        f.f357570a++;
        m2.e("MicroMsg.MMAudioManager", "mm audio track init [%d] mmInitCount[%d] mmReleaseCount[%d]", Integer.valueOf(iHashCode), Integer.valueOf(f.f357570a), Integer.valueOf(f.f357571b));
        HashMap map = f.f357572c;
        Integer numValueOf = Integer.valueOf(iHashCode);
        boolean z16 = x8.f182599a;
        map.put(numValueOf, c4.b(true));
        f.a();
    }

    @Override // android.media.AudioTrack
    public void release() {
        super.release();
        int iHashCode = hashCode();
        f.f357571b++;
        m2.e("MicroMsg.MMAudioManager", "mm audio track release [%d] mmInitCount[%d] mmReleaseCount[%d]", Integer.valueOf(iHashCode), Integer.valueOf(f.f357570a), Integer.valueOf(f.f357571b));
        f.f357572c.remove(Integer.valueOf(iHashCode));
    }
}
