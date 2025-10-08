package ca4;

import android.net.TrafficStats;

/* loaded from: classes11.dex */
public abstract class c implements w {

    /* renamed from: a, reason: collision with root package name */
    public long f21360a = TrafficStats.getMobileRxBytes();

    /* renamed from: b, reason: collision with root package name */
    public long f21361b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21362c;

    public c() {
        long mobileTxBytes = TrafficStats.getMobileTxBytes();
        this.f21361b = mobileTxBytes;
        this.f21362c = (this.f21360a == -1 || mobileTxBytes == -1) ? false : true;
    }
}
