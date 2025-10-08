package rl0;

import am0.k;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static TextView f346829c;

    /* renamed from: d, reason: collision with root package name */
    public static am0.d f346830d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f346831e;

    /* renamed from: a, reason: collision with root package name */
    public static final c f346827a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static long f346828b = System.currentTimeMillis();

    /* renamed from: f, reason: collision with root package name */
    public static final e f346832f = new e();

    /* renamed from: g, reason: collision with root package name */
    public static String f346833g = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f346834h = "";

    /* renamed from: i, reason: collision with root package name */
    public static String f346835i = "";

    /* renamed from: j, reason: collision with root package name */
    public static long f346836j = -1;

    /* renamed from: k, reason: collision with root package name */
    public static long f346837k = -1;

    /* renamed from: l, reason: collision with root package name */
    public static long f346838l = -1;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(di5.l r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof rl0.a
            if (r0 == 0) goto L13
            r0 = r8
            rl0.a r0 = (rl0.a) r0
            int r1 = r0.f346825h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f346825h = r1
            goto L18
        L13:
            rl0.a r0 = new rl0.a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f346823f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f346825h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r1 = r0.f346822e
            java.lang.Object r7 = r0.f346821d
            rl0.c r7 = (rl0.c) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            long r4 = java.lang.System.currentTimeMillis()
            r0.f346821d = r6
            r0.f346822e = r4
            r0.f346825h = r3
            java.lang.Object r8 = r7.invoke(r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            r1 = r4
        L4a:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r1
            rl0.c.f346836j = r3
            long r0 = java.lang.System.currentTimeMillis()
            rl0.c.f346837k = r0
            r0 = -1
            rl0.c.f346838l = r0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: rl0.c.a(di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        k kVar;
        k kVar2;
        k kVar3;
        if (f346831e) {
            if (f346838l <= 0) {
                f346838l = System.currentTimeMillis() - f346837k;
                m2.j("MicroMsg.CameraAnalyse", "firstFrameTimeCostMs:" + f346838l, null);
            }
            e eVar = f346832f;
            eVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - eVar.f346843a;
            eVar.f346843a = System.currentTimeMillis();
            if (jCurrentTimeMillis > 0) {
                eVar.f346845c = 1000 / jCurrentTimeMillis;
            }
            d dVar = eVar.f346844b;
            dVar.f346840b++;
            if (System.currentTimeMillis() - dVar.f346839a > 1000) {
                dVar.f346839a = System.currentTimeMillis();
                dVar.f346842d = (dVar.f346840b * 1000) / 1000;
                dVar.f346839a = System.currentTimeMillis();
                dVar.f346840b = 0L;
            }
            if (System.currentTimeMillis() - f346828b > 100) {
                f346828b = System.currentTimeMillis();
                StringBuilder sb6 = new StringBuilder("\u5b9e\u4f8b:");
                sb6.append(f346835i);
                sb6.append("\n\u8017\u65f6:\u6253\u5f00");
                sb6.append(f346836j);
                sb6.append("ms \u9996\u5e27:");
                sb6.append(f346838l);
                sb6.append("ms\n\u9884\u89c8\u65b9\u5f0f:");
                sb6.append(f346833g);
                sb6.append("\n\u62cd\u7167\u65b9\u5f0f:");
                sb6.append(f346834h);
                sb6.append("\n\u5206\u8fa8\u7387:");
                am0.d dVar2 = f346830d;
                sb6.append((dVar2 == null || (kVar3 = dVar2.f4299b) == null) ? null : kVar3.f4315b);
                sb6.append("\n\u7eb9\u7406\u88c1\u526a:");
                am0.d dVar3 = f346830d;
                sb6.append((dVar3 == null || (kVar2 = dVar3.f4299b) == null) ? null : kVar2.f4316c);
                sb6.append("\nView\u5c3a\u5bf8:");
                am0.d dVar4 = f346830d;
                sb6.append((dVar4 == null || (kVar = dVar4.f4299b) == null) ? null : kVar.f4314a);
                sb6.append("\n\u987a\u65f6\u9488\u65cb\u8f6c:");
                am0.d dVar5 = f346830d;
                sb6.append(dVar5 != null ? Integer.valueOf(dVar5.f4302e) : null);
                sb6.append("\u00b0\n\u8bbe\u7f6e\u5e27\u7387:");
                am0.d dVar6 = f346830d;
                sb6.append(dVar6 != null ? Integer.valueOf(dVar6.f4304g) : null);
                ((t0) t0.f344539d).B(new b(sb6.toString()));
            }
        }
    }
}
