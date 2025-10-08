package pd4;

import android.view.OrientationEventListener;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public class c extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public int f326671a;

    /* renamed from: b, reason: collision with root package name */
    public long f326672b;

    /* renamed from: c, reason: collision with root package name */
    public b f326673c;

    public c(b bVar) {
        super(a3.f181960a);
        this.f326671a = -1;
        this.f326672b = 0L;
        if (bVar == null) {
            return;
        }
        this.f326673c = bVar;
        enable();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    @Override // android.view.OrientationEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOrientationChanged(int r8) {
        /*
            r7 = this;
            if (r8 < 0) goto L6f
            r0 = 360(0x168, float:5.04E-43)
            if (r8 <= r0) goto L8
            goto L6f
        L8:
            int r0 = r7.f326671a
            int r0 = r0 - r8
            int r0 = java.lang.Math.abs(r0)
            r1 = 30
            if (r0 >= r1) goto L22
            long r2 = r7.f326672b
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r2
            r2 = 300(0x12c, double:1.48E-321)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L6f
        L22:
            r7.f326671a = r8
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = android.os.SystemClock.elapsedRealtime()
            r7.f326672b = r2
            r0 = 330(0x14a, float:4.62E-43)
            r2 = 60
            r3 = -1
            if (r8 <= r2) goto L5e
            r4 = 300(0x12c, float:4.2E-43)
            if (r8 < r4) goto L38
            goto L5e
        L38:
            r5 = 150(0x96, float:2.1E-43)
            r6 = 120(0x78, float:1.68E-43)
            if (r8 < r1) goto L46
            if (r8 > r5) goto L46
            if (r8 < r2) goto L63
            if (r8 > r6) goto L63
            r8 = 2
            goto L66
        L46:
            r1 = 240(0xf0, float:3.36E-43)
            r2 = 210(0xd2, float:2.94E-43)
            if (r8 < r6) goto L54
            if (r8 > r1) goto L54
            if (r8 < r5) goto L63
            if (r8 > r2) goto L63
            r8 = 3
            goto L66
        L54:
            if (r8 < r2) goto L63
            if (r8 > r0) goto L63
            if (r8 < r1) goto L63
            if (r8 > r4) goto L63
            r8 = 4
            goto L66
        L5e:
            if (r8 <= r1) goto L65
            if (r8 < r0) goto L63
            goto L65
        L63:
            r8 = r3
            goto L66
        L65:
            r8 = 1
        L66:
            if (r8 == r3) goto L6f
            pd4.b r0 = r7.f326673c
            if (r0 == 0) goto L6f
            r0.d(r8)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pd4.c.onOrientationChanged(int):void");
    }
}
