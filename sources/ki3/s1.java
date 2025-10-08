package ki3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import vj.s7;

/* loaded from: classes3.dex */
public final class s1 implements s7 {

    /* renamed from: a */
    public final /* synthetic */ long f290259a;

    /* renamed from: b */
    public final /* synthetic */ b2 f290260b;

    /* renamed from: c */
    public final /* synthetic */ boolean f290261c;

    /* renamed from: d */
    public final /* synthetic */ di5.l f290262d;

    public s1(long j16, b2 b2Var, boolean z16, di5.l lVar) {
        this.f290259a = j16;
        this.f290260b = b2Var;
        this.f290261c = z16;
        this.f290262d = lVar;
    }

    @Override // vj.s7
    public void a(Exception e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EditPhotoPluginLayout", "photoEditor onError: %s", e16);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 125L, 1L, false);
        boolean z16 = x8.f182599a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 128L, SystemClock.elapsedRealtime() - this.f290259a, false);
        this.f290260b.f289964s = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // vj.s7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.graphics.Bitmap r18, boolean r19) {
        /*
            r17 = this;
            r0 = r17
            r2 = r18
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "photoEditor onSuccess: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r3 = " isNever\uff1a"
            r1.append(r3)
            r3 = r19
            r1.append(r3)
            java.lang.String r3 = "  cost:"
            r1.append(r3)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r0.f290259a
            long r3 = r3 - r5
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "MicroMsg.EditPhotoPluginLayout"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            boolean r1 = r0.f290261c
            ki3.b2 r3 = r0.f290260b
            if (r1 == 0) goto L44
            oh5.g r1 = r3.f289956h
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            goto L4a
        L44:
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r1 = r3.f289958m
            if (r1 == 0) goto L4c
            java.lang.String r1 = r1.E
        L4a:
            r3 = r1
            goto L4d
        L4c:
            r3 = r4
        L4d:
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r14 = r7 - r5
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r10 = 985(0x3d9, double:4.867E-321)
            r12 = 128(0x80, double:6.3E-322)
            r16 = 0
            r9 = r4
            r9.idkeyStat(r10, r12, r14, r16)
            if (r2 != 0) goto L6b
            r5 = 985(0x3d9, double:4.867E-321)
            r7 = 126(0x7e, double:6.23E-322)
            r9 = 1
            r11 = 0
            r4.idkeyStat(r5, r7, r9, r11)
        L6b:
            if (r2 == 0) goto L8b
            long r4 = r0.f290259a
            ki3.b2 r6 = r0.f290260b
            di5.l r7 = r0.f290262d
            kotlinx.coroutines.h2 r9 = kotlinx.coroutines.h2.f293122d
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293216c
            r11 = 0
            ki3.r1 r12 = new ki3.r1
            r8 = 0
            r1 = r12
            r2 = r18
            r1.<init>(r2, r3, r4, r6, r7, r8)
            r1 = 2
            r13 = 0
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r1
            kotlinx.coroutines.l.d(r8, r9, r10, r11, r12, r13)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.s1.b(android.graphics.Bitmap, boolean):void");
    }
}
