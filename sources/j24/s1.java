package j24;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class s1 implements dm.k {

    /* renamed from: d, reason: collision with root package name */
    public final long f276410d;

    public s1(long j16) {
        this.f276410d = j16;
    }

    @Override // dm.k
    public void y(String str, dm.g gVar) {
        z14.h hVar;
        m2.j("MicroMsg.StoryVideoPreloadMgr", hashCode() + " onPreloadCompleted, mediaId:" + str + ", sceneResult:" + gVar, null);
        boolean z16 = false;
        if (gVar != null && gVar.field_retCode == -21112) {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.StoryVideoPreloadMgr", hashCode() + " onPreloadCompleted, mediaId:" + str + ", video source change!", null);
            u1.a(u1.f276415a, str);
            return;
        }
        if (str == null || gVar == null) {
            return;
        }
        Map map = u1.f276420f;
        if (!map.containsKey(str) || (hVar = (z14.h) map.get(str)) == null) {
            return;
        }
        if (gVar.field_recvedBytes <= 0 || gVar.field_fileLength <= 0) {
            m2.e("MicroMsg.StoryVideoPreloadMgr", hashCode() + " onPreloadCompleted error, recvedBytes:" + gVar.field_recvedBytes + ", fileLength:" + gVar.field_fileLength, null);
            return;
        }
        e24.o oVarB = v14.k0.f377867a.b(hVar);
        oVarB.field_cacheSize = (int) gVar.field_recvedBytes;
        oVarB.field_totalSize = (int) gVar.field_fileLength;
        v14.w.f377876t.k().O0(oVarB);
        u1.f276422h.add(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onPreloadCompleted update cacheSize:");
        sb6.append(oVarB.field_cacheSize);
        sb6.append(", totalSize:");
        sb6.append(oVarB.field_totalSize);
        sb6.append(", preloadCost:");
        boolean z17 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f276410d);
        m2.j("MicroMsg.StoryVideoPreloadMgr", sb6.toString(), null);
        ah0.v.V(new r1(str));
    }
}
