package ny1;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f315319a;

    /* renamed from: b, reason: collision with root package name */
    public final long f315320b;

    /* renamed from: c, reason: collision with root package name */
    public final String f315321c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f315322d;

    public h(long j16, String str, long j17, boolean z16) {
        this.f315319a = str;
        this.f315320b = j17;
        this.f315322d = z16;
        this.f315321c = new SimpleDateFormat("[yy-MM-dd HH:mm:ss:SSS]").format(new Date(j17));
    }

    public String toString() {
        return this.f315321c + ":" + this.f315319a;
    }
}
