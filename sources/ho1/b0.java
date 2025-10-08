package ho1;

import com.tencent.wcdb.support.CancellationSignal;
import java.util.List;
import nt0.g9;

/* loaded from: classes7.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f263622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f263623e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f263624f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f263625g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f263626h;

    public b0(List list, x xVar, long j16, long j17, CancellationSignal cancellationSignal) {
        this.f263622d = list;
        this.f263623e = xVar;
        this.f263624f = j16;
        this.f263625g = j17;
        this.f263626h = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Sync delete messages, talker count: " + this.f263622d.size(), null);
        g9.j(this.f263622d, this.f263623e, this.f263624f, this.f263625g, this.f263626h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Done sync delete messages", null);
    }
}
