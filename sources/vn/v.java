package vn;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class v {

    /* renamed from: a */
    public int f384924a;

    /* renamed from: b */
    public long f384925b;

    /* renamed from: c */
    public long f384926c;

    /* renamed from: d */
    public final long f384927d;

    /* renamed from: e */
    public long f384928e;

    /* renamed from: f */
    public int f384929f;

    public v(w wVar) {
        this.f384924a = 0;
        this.f384925b = 0L;
        this.f384926c = 0L;
        this.f384927d = 0L;
        this.f384928e = 0L;
        this.f384929f = 0;
    }

    public void a(String[] strArr) throws NumberFormatException {
        long j16 = Long.parseLong(strArr[4], 10);
        long j17 = 0;
        boolean z16 = true;
        for (String str : strArr) {
            if (z16) {
                z16 = false;
            } else {
                j17 += Long.parseLong(str, 10);
            }
        }
        long j18 = j16 - this.f384926c;
        this.f384924a = (int) (((r6 - j18) / (j17 - this.f384925b)) * 100.0f);
        this.f384925b = j17;
        this.f384926c = j16;
        m2.j(" MicroMsg.CpuUsage", "CpuUsageInfo(" + hashCode() + ") CPU total=" + j17 + "; idle=" + j16 + "; usage=" + this.f384924a, null);
    }

    public v(w wVar, long j16) {
        this.f384927d = j16;
    }
}
