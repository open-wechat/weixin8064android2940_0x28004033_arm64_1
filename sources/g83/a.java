package g83;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import oy1.e;

/* loaded from: classes13.dex */
public final class a implements w73.c {

    /* renamed from: a */
    public final ThreadLocal f236755a = new ThreadLocal();

    /* renamed from: b */
    public final boolean f236756b;

    /* renamed from: c */
    public final boolean f236757c;

    /* renamed from: d */
    public final ThreadLocal f236758d;

    /* renamed from: e */
    public final ThreadLocal f236759e;

    /* renamed from: f */
    public final ThreadLocal f236760f;

    public a() {
        boolean z16 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_use_new_yuv_buffer, 0) == 1;
        m2.j("MicroMsg.MultitalkUtils", "uploadUseYuvBuffer: " + z16, null);
        this.f236756b = z16;
        boolean z17 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_upload_disable_finish_call, 0) == 1;
        m2.j("MicroMsg.MultitalkUtils", "disableUploadFinishCall: " + z17, null);
        this.f236757c = z17 ^ true;
        this.f236758d = new ThreadLocal();
        this.f236759e = new ThreadLocal();
        this.f236760f = new ThreadLocal();
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0094  */
    @Override // w73.c
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(g83.b r23, kotlin.coroutines.Continuation r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g83.a.c(g83.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.nio.ByteBuffer r16, g83.b r17) throws java.lang.Throwable {
        /*
            r15 = this;
            r0 = r16
            r1 = r17
            r16.clear()
            e83.g r10 = r1.f236762b
            f83.e r11 = r1.f236763c
            java.util.concurrent.locks.ReentrantLock r12 = r11.f227342e
            r12.lock()
            boolean r1 = r11.f227341d     // Catch: java.lang.Throwable -> L95
            r13 = 0
            if (r1 == 0) goto L1e
            f83.d r1 = r11.f227338a     // Catch: java.lang.Throwable -> L95
            boolean r2 = r1.f227336b     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L1e
            lm0.c r1 = r1.f227335a     // Catch: java.lang.Throwable -> L95
            goto L1f
        L1e:
            r1 = r13
        L1f:
            if (r1 == 0) goto L31
            int r2 = r10.f219764a     // Catch: java.lang.Throwable -> L95
            int r3 = r10.f219765b     // Catch: java.lang.Throwable -> L95
            r4 = 6409(0x1909, float:8.981E-42)
            r6 = 0
            r7 = 0
            r8 = 48
            r9 = 0
            r5 = r16
            lm0.c.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L95
        L31:
            int r1 = r10.f219764a     // Catch: java.lang.Throwable -> L95
            int r14 = r10.f219765b
            int r1 = r1 * r14
            r0.position(r1)     // Catch: java.lang.Throwable -> L95
            boolean r1 = r11.f227341d     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L46
            f83.d r1 = r11.f227339b     // Catch: java.lang.Throwable -> L95
            boolean r2 = r1.f227336b     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L46
            lm0.c r1 = r1.f227335a     // Catch: java.lang.Throwable -> L95
            goto L47
        L46:
            r1 = r13
        L47:
            int r10 = r10.f219764a
            if (r1 == 0) goto L5b
            int r2 = r10 / 2
            int r3 = r14 / 2
            r4 = 6409(0x1909, float:8.981E-42)
            r6 = 0
            r7 = 0
            r8 = 48
            r9 = 0
            r5 = r16
            lm0.c.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L95
        L5b:
            int r1 = r10 * r14
            int r1 = r1 * 5
            int r1 = r1 / 4
            r0.position(r1)     // Catch: java.lang.Throwable -> L95
            boolean r1 = r11.f227341d     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L71
            f83.d r1 = r11.f227340c     // Catch: java.lang.Throwable -> L95
            boolean r2 = r1.f227336b     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L71
            lm0.c r1 = r1.f227335a     // Catch: java.lang.Throwable -> L95
            goto L72
        L71:
            r1 = r13
        L72:
            if (r1 == 0) goto L84
            int r2 = r10 / 2
            int r3 = r14 / 2
            r4 = 6409(0x1909, float:8.981E-42)
            r6 = 0
            r7 = 0
            r8 = 48
            r9 = 0
            r5 = r16
            lm0.c.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L95
        L84:
            r16.clear()     // Catch: java.lang.Throwable -> L95
            r1 = r15
            boolean r0 = r1.f236757c     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L8f
            android.opengl.GLES20.glFinish()     // Catch: java.lang.Throwable -> L93
        L8f:
            r12.unlock()
            return
        L93:
            r0 = move-exception
            goto L97
        L95:
            r0 = move-exception
            r1 = r15
        L97:
            r12.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g83.a.e(java.nio.ByteBuffer, g83.b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.nio.ByteBuffer r18, g83.b r19) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g83.a.f(java.nio.ByteBuffer, g83.b):void");
    }
}
