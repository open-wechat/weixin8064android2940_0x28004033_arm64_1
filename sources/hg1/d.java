package hg1;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f261340d;

    public d(f fVar) {
        this.f261340d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap = i.f261351g;
        synchronized (concurrentHashMap) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i16 = 0;
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (entry != null) {
                    try {
                        PByteArray pByteArray = ((i) entry.getValue()).f261363e;
                        if (pByteArray != null) {
                            e eVar = i.f261354m;
                            if (eVar != null) {
                                eVar.b(((Integer) entry.getKey()).intValue(), pByteArray.value, ((i) entry.getValue()).getType());
                                m2.j("MicroMsg.BackupBaseScene", "resendSceneMap sceneSeq[%d], type[%d], sceneBuf[%d]", entry.getKey(), Integer.valueOf(((i) entry.getValue()).getType()), Integer.valueOf(pByteArray.value.length));
                            } else {
                                m2.e("MicroMsg.BackupBaseScene", "resendSceneMap engineSender null, sceneSeq[%d], type[%d], sceneBuf[%d]", entry.getKey(), Integer.valueOf(((i) entry.getValue()).getType()), Integer.valueOf(pByteArray.value.length));
                            }
                        } else {
                            m2.e("MicroMsg.BackupBaseScene", "resendSceneMap sceneBuf null, sceneSeq[%d]", entry.getKey());
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.BackupBaseScene", e16, "req to buf fail: " + e16.toString(), new Object[0]);
                    }
                    i16++;
                }
                if (i16 > 0 && i16 % 5 == 0) {
                    ((fg1.w) this.f261340d).a(false);
                }
            }
            ((fg1.w) this.f261340d).a(true);
            m2.j("MicroMsg.BackupBaseScene", "resendSceneMap finish, sceneMap[%d], time[%d]", Integer.valueOf(i.f261351g.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
