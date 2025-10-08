package wk;

import android.media.AudioRecord;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class y extends f0 {

    /* renamed from: d, reason: collision with root package name */
    public AudioRecord f392703d;

    /* renamed from: f, reason: collision with root package name */
    public final c f392705f;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f392707h;

    /* renamed from: i, reason: collision with root package name */
    public final int f392708i;

    /* renamed from: j, reason: collision with root package name */
    public final int f392709j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f392710k;

    /* renamed from: e, reason: collision with root package name */
    public HandlerThread f392704e = null;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f392706g = null;

    /* renamed from: l, reason: collision with root package name */
    public final AudioRecord.OnRecordPositionUpdateListener f392711l = new x(this);

    public y(AudioRecord audioRecord, c cVar, boolean z16, int i16, int i17) {
        this.f392703d = audioRecord;
        this.f392705f = cVar;
        this.f392707h = z16;
        this.f392708i = i16;
        this.f392709j = i17;
    }

    @Override // wk.f0
    public boolean a() {
        if (this.f392704e != null) {
            m2.e("MicroMsg.RecordModeAsyncCallback", "alreay started record", null);
            return false;
        }
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("RecordModeAsyncCallback_handlerThread", 10);
        this.f392704e = handlerThreadA;
        handlerThreadA.start();
        this.f392703d.setRecordPositionUpdateListener(this.f392711l, q3.createFreeHandler(this.f392704e.getLooper()));
        this.f392703d.setPositionNotificationPeriod(this.f392708i);
        boolean z16 = this.f392707h;
        int i17 = this.f392709j;
        if (z16 || this.f392706g == null) {
            this.f392706g = new byte[i17];
        }
        int i18 = this.f392703d.read(this.f392706g, 0, i17);
        c cVar = this.f392705f;
        if (cVar == null || i18 <= 0) {
            return true;
        }
        cVar.b(this.f392706g, i18);
        return true;
    }

    @Override // wk.f0
    public void b() {
        this.f392703d.setRecordPositionUpdateListener(null);
        this.f392703d = null;
        this.f392704e.quit();
        this.f392704e = null;
    }

    @Override // wk.f0
    public void c(boolean z16) {
        this.f392710k = z16;
    }
}
