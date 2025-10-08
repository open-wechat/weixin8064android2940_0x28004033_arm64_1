package ix4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.Map;

/* loaded from: classes6.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f274981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f274982e;

    public a0(i8 i8Var, int i16) {
        this.f274981d = i8Var;
        this.f274982e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("[rptLowAsyncPreload] msgId: ");
        i8 i8Var = this.f274981d;
        sb6.append(i8Var.getMsgId());
        sb6.append(" cost: ");
        int i16 = this.f274982e;
        sb6.append(i16);
        m2.j("MicroMsg.ChattingMonitorComponent", sb6.toString(), null);
        Map mapA = e0.a(i8Var);
        mapA.put("cost", Integer.valueOf(i16));
        ml.a.a("chatting_low_async_preload", mapA);
    }
}
