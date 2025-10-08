package ra0;

import android.content.Context;
import bv4.w;
import vj.e8;
import vj.f8;
import vj.g8;
import vj.h8;

@cv4.b
/* loaded from: classes14.dex */
public final class n extends w implements h8 {

    /* renamed from: d, reason: collision with root package name */
    public i f343698d;

    /* renamed from: e, reason: collision with root package name */
    public q f343699e = q.f343709d;

    /* renamed from: f, reason: collision with root package name */
    public double f343700f;

    /* renamed from: g, reason: collision with root package name */
    public double f343701g;

    /* renamed from: h, reason: collision with root package name */
    public g8 f343702h;

    /* renamed from: i, reason: collision with root package name */
    public e8 f343703i;

    /* renamed from: m, reason: collision with root package name */
    public f8 f343704m;

    /* JADX WARN: Removed duplicated region for block: B:52:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(android.app.Activity r11) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.n.aa(android.app.Activity):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void da() {
        /*
            r5 = this;
            ra0.i r0 = r5.f343698d
            if (r0 == 0) goto L4f
            long r1 = java.lang.System.currentTimeMillis()
            r0.f343686d = r1
            r0.a()
            y71.h r1 = r0.f343689g
            r2 = 0
            if (r1 == 0) goto L19
            y71.d r1 = (y71.d) r1
            x71.c r1 = r1.d()
            goto L1a
        L19:
            r1 = r2
        L1a:
            y71.h r3 = r0.f343689g
            if (r3 == 0) goto L29
            java.lang.String r4 = r0.f343688f
            y71.a r3 = (y71.a) r3
            java.util.Map r3 = r3.f432691d
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            r3.remove(r4)
        L29:
            if (r1 == 0) goto L37
            java.lang.String r3 = "ok"
            java.lang.String r1 = r1.f76511b
            boolean r1 = r3.equals(r1)
            r3 = 1
            if (r1 != r3) goto L37
            goto L38
        L37:
            r3 = 0
        L38:
            if (r3 != 0) goto L4f
            java.lang.String r1 = "MicroMsg.TingAudioRecorder"
            java.lang.String r3 = "stopRecord failed"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r2)
            ra0.e r0 = r0.f343687e
            if (r0 == 0) goto L4f
            ra0.j r0 = (ra0.j) r0
            r1 = 99991(0x18697, float:1.40117E-40)
            java.lang.String r2 = ""
            r0.a(r1, r2)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.n.da():void");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        this.f343699e = q.f343709d;
        o.f343705a = 0;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        this.f343699e = q.f343709d;
        o.f343705a = 0;
    }
}
