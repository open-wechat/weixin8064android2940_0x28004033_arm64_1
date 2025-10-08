package nl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f312635a;

    /* renamed from: b, reason: collision with root package name */
    public Map f312636b = Collections.emptyMap();

    /* renamed from: c, reason: collision with root package name */
    public long f312637c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f312638d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f312639e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f312640f = 0;

    public y(String str) {
        this.f312635a = str;
    }

    public void a() {
        if (this.f312636b != Collections.EMPTY_MAP) {
            synchronized (this) {
                if (!this.f312636b.isEmpty()) {
                    Iterator it = this.f312636b.values().iterator();
                    while (it.hasNext()) {
                        this.f312637c += ((Integer) it.next()).intValue();
                    }
                    this.f312636b.clear();
                }
            }
            long j16 = this.f312639e;
            if (j16 > 0) {
                this.f312640f += j16;
                this.f312639e = 0L;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() {
        /*
            r8 = this;
            java.util.Map r0 = r8.f312636b
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r2 = 1
            r3 = 0
            if (r0 == r1) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r3
        Lb:
            if (r0 != 0) goto Le
            return r3
        Le:
            long r0 = android.os.SystemClock.uptimeMillis()
            long r4 = r8.f312638d
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L50
            long r4 = r0 - r4
            r6 = 10000(0x2710, double:4.9407E-320)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L50
            long r6 = r8.f312639e
            long r6 = r6 + r4
            r8.f312639e = r6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "collect "
            r3.<init>(r6)
            java.lang.String r6 = r8.f312635a
            r3.append(r6)
            java.lang.String r6 = " addicted ms: "
            r3.append(r6)
            r3.append(r4)
            java.lang.String r4 = ", all="
            r3.append(r4)
            long r4 = r8.f312639e
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 0
            java.lang.String r5 = "MicroMsg.NotifyPowerInspector"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r4)
            goto L51
        L50:
            r2 = r3
        L51:
            r8.f312638d = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.y.b():boolean");
    }

    public void c(String str) {
        if (this.f312636b != Collections.EMPTY_MAP) {
            synchronized (this) {
                Integer num = (Integer) this.f312636b.get(str);
                this.f312636b.put(str, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
    }

    public void d() {
        synchronized (this) {
            this.f312636b = new HashMap();
        }
    }
}
