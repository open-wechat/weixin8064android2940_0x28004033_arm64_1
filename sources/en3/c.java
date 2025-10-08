package en3;

import android.graphics.Rect;
import com.tencent.mm.plugin.scanner.view.ScanCardRectView;
import com.tencent.mm.plugin.scanner.view.i;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lc5.h;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: l */
    public static final c f222224l = new c();

    /* renamed from: m */
    public static final float f222225m = 1.15f;

    /* renamed from: e */
    public long f222230e;

    /* renamed from: f */
    public a f222231f;

    /* renamed from: g */
    public volatile boolean f222232g;

    /* renamed from: h */
    public boolean f222233h;

    /* renamed from: k */
    public int f222236k;

    /* renamed from: a */
    public final Map f222226a = new HashMap();

    /* renamed from: b */
    public final Object f222227b = new Object();

    /* renamed from: c */
    public final Object f222228c = new Object();

    /* renamed from: d */
    public final ExecutorService f222229d = Executors.newSingleThreadExecutor();

    /* renamed from: i */
    public Rect f222234i = new Rect();

    /* renamed from: j */
    public final Rect f222235j = new Rect();

    public static void a(c cVar) {
        if (!((HashMap) cVar.f222226a).isEmpty()) {
            long j16 = cVar.f222230e;
            if (j16 != 0) {
                m2.j("MicroMsg.BankCardDetectQueue", "%d decode hit cache", Long.valueOf(j16));
                ot4.d.b(new b(cVar, cVar.f222230e), "BankCardDetectQueue_detect_task");
                return;
            }
        }
        a aVar = cVar.f222231f;
        if (aVar != null) {
            long j17 = cVar.f222230e;
            ScanCardRectView scanCardRectView = ((i) aVar).f150574a;
            if (j17 == scanCardRectView.f150521p) {
                scanCardRectView.k(0L);
            }
        }
    }

    public void b() {
        m2.j("MicroMsg.BankCardDetectQueue", "release", null);
        long j16 = this.f222230e;
        synchronized (this.f222227b) {
            if (this.f222230e == j16) {
                this.f222230e = 0L;
                this.f222236k = 0;
                this.f222231f = null;
                ((HashMap) this.f222226a).clear();
            }
        }
        synchronized (this.f222228c) {
            if (this.f222232g) {
                boolean z16 = h.f297479a;
                com.tencent.wechat.aff.iam_scan.c.f202782b.e();
            }
            this.f222232g = false;
        }
    }
}
