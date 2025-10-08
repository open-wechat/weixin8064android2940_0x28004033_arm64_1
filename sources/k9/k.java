package k9;

import android.content.Context;
import android.view.WindowManager;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final j f287760a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f287761b;

    /* renamed from: c, reason: collision with root package name */
    public final long f287762c;

    /* renamed from: d, reason: collision with root package name */
    public final long f287763d;

    /* renamed from: e, reason: collision with root package name */
    public long f287764e;

    /* renamed from: f, reason: collision with root package name */
    public long f287765f;

    /* renamed from: g, reason: collision with root package name */
    public long f287766g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f287767h;

    /* renamed from: i, reason: collision with root package name */
    public long f287768i;

    /* renamed from: j, reason: collision with root package name */
    public long f287769j;

    /* renamed from: k, reason: collision with root package name */
    public long f287770k;

    public k(Context context) {
        double refreshRate = ((WindowManager) context.getSystemService("window")).getDefaultDisplay() != null ? r6.getDefaultDisplay().getRefreshRate() : -1.0d;
        boolean z16 = refreshRate != -1.0d;
        this.f287761b = z16;
        if (!z16) {
            this.f287760a = null;
            this.f287762c = -1L;
            this.f287763d = -1L;
        } else {
            this.f287760a = j.f287755h;
            long j16 = (long) (1.0E9d / refreshRate);
            this.f287762c = j16;
            this.f287763d = (j16 * 80) / 100;
        }
    }
}
