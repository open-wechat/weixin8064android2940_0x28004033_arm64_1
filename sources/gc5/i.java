package gc5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f237382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f237383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f237384f;

    public i(int i16, long j16, v vVar) {
        this.f237382d = i16;
        this.f237383e = j16;
        this.f237384f = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AffScanDecodeQueue", "doInitQBar callback2 ret: " + this.f237382d + ", init cost: " + (System.currentTimeMillis() - this.f237383e) + ", tryStartSessionWhenInited: " + this.f237384f.f237445f, null);
        v vVar = this.f237384f;
        boolean z16 = this.f237382d == 0;
        vVar.f237442c = z16;
        if (z16 && vVar.f237445f) {
            vVar.f237445f = false;
            b bVar = vVar.f237448i;
            if (bVar != null) {
                this.f237384f.b(bVar.f237280a, bVar.f237281b, bVar.f237282c, bVar.f237283d);
            }
        }
    }
}
