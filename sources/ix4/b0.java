package ix4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.Map;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i8 f274983d;

    /* renamed from: e */
    public final /* synthetic */ int f274984e;

    public b0(i8 i8Var, int i16) {
        this.f274983d = i8Var;
        this.f274984e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("[rptLowPreProcess] msgId: ");
        i8 i8Var = this.f274983d;
        sb6.append(i8Var.getMsgId());
        sb6.append(" cost: ");
        int i16 = this.f274984e;
        sb6.append(i16);
        m2.j("MicroMsg.ChattingMonitorComponent", sb6.toString(), null);
        Map mapA = e0.a(i8Var);
        mapA.put("cost", Integer.valueOf(i16));
        ml.a.a("chatting_low_pre_process", mapA);
    }
}
