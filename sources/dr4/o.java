package dr4;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import hr4.u;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public class o implements fr4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f215688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f4.a f215689b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f215690c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f215691d;

    public o(AtomicInteger atomicInteger, f4.a aVar, Context context, boolean z16) {
        this.f215688a = atomicInteger;
        this.f215689b = aVar;
        this.f215690c = context;
        this.f215691d = z16;
    }

    public void a(int i16, TinkerSyncResponse tinkerSyncResponse) throws InterruptedException {
        u.b("MicroMsg.recovery.operator", "onCheckEnd, error = " + i16 + ", response = " + tinkerSyncResponse, new Object[0]);
        f4.a aVar = this.f215689b;
        AtomicInteger atomicInteger = this.f215688a;
        if (i16 != 0 && i16 != -5) {
            u.d("MicroMsg.recovery.operator", "fetchTinkerPatch cgi rsp error, abort", new Object[0]);
            atomicInteger.set(Math.abs(i16) + 20);
            aVar.accept(Integer.valueOf(atomicInteger.get()));
            return;
        }
        u.b("MicroMsg.recovery.operator", "fetchTinkerPatch cgi rsp successful", new Object[0]);
        if (i16 == -5 || tinkerSyncResponse == null || TextUtils.isEmpty(tinkerSyncResponse.f133942h)) {
            atomicInteger.set(1);
            aVar.accept(Integer.valueOf(atomicInteger.get()));
        } else if (tinkerSyncResponse.f133940f.intValue() != 2) {
            u.d("MicroMsg.recovery.operator", "[!] Unsupported patch type: %s", tinkerSyncResponse.f133940f);
            atomicInteger.set(32);
            aVar.accept(Integer.valueOf(atomicInteger.get()));
        } else {
            l.b(this.f215690c, tinkerSyncResponse.f133942h, Math.max(tinkerSyncResponse.f133945n, 0), tinkerSyncResponse.f133943i, this.f215689b, this.f215691d);
        }
    }
}
