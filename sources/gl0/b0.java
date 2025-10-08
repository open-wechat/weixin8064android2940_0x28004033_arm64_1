package gl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public final class b0 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public long f254083a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f254084b;

    public b0(t0 t0Var) {
        this.f254084b = t0Var;
    }

    @Override // gl0.i1
    public void a(boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "onMainProcStandByChanged: " + z16, null);
        t0 t0Var = this.f254084b;
        if (z16) {
            this.f254083a = jCurrentTimeMillis;
        } else {
            long j16 = this.f254083a;
            if (1 <= j16 && j16 < jCurrentTimeMillis) {
                long j17 = jCurrentTimeMillis - j16;
                t0Var.i().collectMainStandBy(j17);
                t0Var.f254218f.collectMainStandBy(j17);
                if (nl.o.h(false, 1, null) && j17 >= 600000) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long accMainProcStandbyMs = t0Var.f254218f.getAccMainProcStandbyMs();
                    long j18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
                    linkedHashMap.put("standby-minute", Long.valueOf(accMainProcStandbyMs / j18));
                    linkedHashMap.put("standby-dataPushCount", Long.valueOf(t0Var.f254218f.getAccMainProcStandByMsgCount()));
                    linkedHashMap.put("all-voipCount", Long.valueOf(t0Var.f254218f.getAccAllVoipCount()));
                    linkedHashMap.put("standby-voipCount", Long.valueOf(t0Var.f254218f.getAccMainProcStandByVoipCount()));
                    long size = 0;
                    while (t0Var.f254218f.getAccMainProcStandByAddNsgGroup().values().iterator().hasNext()) {
                        size += r5.next().size();
                    }
                    linkedHashMap.put("standby-addMsgGroupCount", Integer.valueOf(t0Var.f254218f.getAccMainProcStandByAddNsgGroup().keySet().size()));
                    linkedHashMap.put("standby-addMsgCount", Long.valueOf(size));
                    zn.a.a(1, "accProcStandBy", null, linkedHashMap, String.valueOf(t0Var.f254218f.getAccMainProcStandByMsgCount()), String.valueOf(j17 / j18));
                }
            }
            this.f254083a = 0L;
        }
        t0Var.f254218f.clear();
    }
}
