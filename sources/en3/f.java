package en3;

import android.graphics.Point;
import android.graphics.Rect;
import bv4.n0;
import com.tencent.mm.plugin.licence.model.LibCardRecog;
import com.tencent.mm.plugin.scanner.view.ScanCardRectView;
import com.tencent.mm.plugin.scanner.view.n;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: m, reason: collision with root package name */
    public static final f f222243m = new f();

    /* renamed from: e, reason: collision with root package name */
    public long f222248e;

    /* renamed from: f, reason: collision with root package name */
    public e f222249f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f222250g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f222251h;

    /* renamed from: i, reason: collision with root package name */
    public int f222252i;

    /* renamed from: j, reason: collision with root package name */
    public int f222253j;

    /* renamed from: a, reason: collision with root package name */
    public final Map f222244a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Object f222245b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Object f222246c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final ExecutorService f222247d = Executors.newSingleThreadExecutor();

    /* renamed from: k, reason: collision with root package name */
    public Rect f222254k = new Rect();

    /* renamed from: l, reason: collision with root package name */
    public Rect f222255l = new Rect();

    public static void a(f fVar) {
        if (!((HashMap) fVar.f222244a).isEmpty()) {
            long j16 = fVar.f222248e;
            if (j16 != 0) {
                m2.j("MicroMsg.LicenseCardDecodeQueue", "%d decode hit cache", Long.valueOf(j16));
                ot4.d.b(new d(fVar, fVar.f222248e), "BankCardDecodeQueue_decode_task");
                return;
            }
        }
        e eVar = fVar.f222249f;
        if (eVar != null) {
            long j17 = fVar.f222248e;
            ScanCardRectView scanCardRectView = ((n) eVar).f150596e;
            if (j17 == scanCardRectView.f150521p) {
                scanCardRectView.k(0L);
            }
        }
    }

    public void b(byte[] bArr, Point point, int i16, Rect rect) {
        synchronized (this.f222245b) {
            if (rect.width() != this.f222254k.width() || rect.height() != this.f222254k.height()) {
                m2.j("MicroMsg.LicenseCardDecodeQueue", "release", null);
                synchronized (this.f222246c) {
                    if (this.f222250g) {
                        LibCardRecog.recognizeCardRelease();
                    }
                    this.f222250g = false;
                }
                this.f222250g = false;
            }
        }
        if (!this.f222250g) {
            synchronized (this.f222246c) {
                this.f222254k = rect;
                int iWidth = (((int) (rect.width() * 1.05d)) / 4) * 4;
                int iHeight = (((int) (rect.height() * 1.05d)) / 4) * 4;
                this.f222255l.left = rect.left - ((iWidth - rect.width()) / 2);
                this.f222255l.top = rect.top - ((iHeight - rect.height()) / 2);
                Rect rect2 = this.f222255l;
                rect2.right = rect2.left + iWidth;
                rect2.bottom = rect2.top + iHeight;
                if (i16 % 180 != 0) {
                    int iHeight2 = (point.y - rect2.height()) / 2;
                    int iWidth2 = (point.x - this.f222255l.width()) / 2;
                    if (c()) {
                        iWidth2 = rect.left;
                    }
                    this.f222255l = new Rect(iHeight2, iWidth2, this.f222255l.height() + iHeight2, this.f222255l.width() + iWidth2);
                }
                m2.j("MicroMsg.LicenseCardDecodeQueue", "init cropRect %s", this.f222255l);
                int iRecognizeCardInit = LibCardRecog.recognizeCardInit(this.f222255l.width(), this.f222255l.height(), this.f222252i);
                this.f222255l.width();
                this.f222255l.height();
                this.f222250g = iRecognizeCardInit == 0;
            }
        }
        if (this.f222250g) {
            synchronized (this.f222245b) {
                ((HashMap) this.f222244a).clear();
                ((HashMap) this.f222244a).put("param_preview_data", bArr);
                ((HashMap) this.f222244a).put("param_camera_resolution", point);
                ((HashMap) this.f222244a).put("param_camera_rotation", Integer.valueOf(i16));
                if (!this.f222251h) {
                    long j16 = this.f222248e;
                    if (j16 != 0) {
                        m2.j("MicroMsg.LicenseCardDecodeQueue", "%d submit decode license card", Long.valueOf(j16));
                        this.f222247d.execute(new d(this, this.f222248e));
                    }
                }
            }
        }
    }

    public final boolean c() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_id_card_scan_v2, 0) == 1;
        m2.j("MicroMsg.LicenseCardDecodeQueue", "id_card_scan_v2: %s", Boolean.valueOf(z16));
        return z16;
    }

    public void d(long j16) {
        synchronized (this.f222245b) {
            if (this.f222248e == j16) {
                this.f222248e = 0L;
                this.f222253j = 0;
                this.f222249f = null;
                ((HashMap) this.f222244a).clear();
            }
        }
    }
}
