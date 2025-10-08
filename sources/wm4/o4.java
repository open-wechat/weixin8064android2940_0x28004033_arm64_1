package wm4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public long f393877a;

    /* renamed from: b, reason: collision with root package name */
    public long f393878b;

    /* renamed from: c, reason: collision with root package name */
    public int f393879c;

    /* renamed from: d, reason: collision with root package name */
    public long f393880d;

    /* renamed from: e, reason: collision with root package name */
    public int f393881e;

    /* renamed from: f, reason: collision with root package name */
    public int f393882f;

    /* renamed from: g, reason: collision with root package name */
    public long f393883g;

    /* renamed from: h, reason: collision with root package name */
    public long f393884h;

    /* renamed from: i, reason: collision with root package name */
    public long f393885i;

    public final void a() {
        this.f393881e++;
        long j16 = this.f393880d;
        long j17 = this.f393885i;
        boolean z16 = x8.f182599a;
        this.f393880d = j16 + (SystemClock.elapsedRealtime() - j17);
    }
}
