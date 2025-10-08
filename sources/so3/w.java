package so3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes6.dex */
public final class w implements wo3.g {

    /* renamed from: a */
    public final /* synthetic */ y f357764a;

    public w(y yVar) {
        this.f357764a = yVar;
    }

    public void a() {
        m2.j("MicroMsg.SecRecoveryDataService", "timerNotifierDetachListener onTimerFinish", null);
        y yVar = this.f357764a;
        boolean zIsEmpty = yVar.f357767d.isEmpty();
        wo3.f fVar = yVar.f357768e;
        if (zIsEmpty) {
            fVar.f394121b.removeCallbacks(fVar.f394122c);
            return;
        }
        for (Map.Entry entry : yVar.f357767d.entrySet()) {
            yVar.ga((String) entry.getKey(), ((t) entry.getValue()).f357760b, ((t) entry.getValue()).f357761c.a());
        }
        fVar.a();
    }
}
