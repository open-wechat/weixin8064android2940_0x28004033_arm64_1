package ho0;

import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import zj0.s0;

/* loaded from: classes12.dex */
public final class o0 {

    /* renamed from: a */
    public final String f263569a;

    /* renamed from: b */
    public final s0 f263570b;

    /* renamed from: c */
    public final y f263571c;

    /* renamed from: d */
    public final oh5.g f263572d;

    /* renamed from: e */
    public final io0.f f263573e;

    /* renamed from: f */
    public final io0.d f263574f;

    /* renamed from: g */
    public final g0 f263575g;

    /* renamed from: h */
    public ko0.m f263576h;

    /* renamed from: i */
    public q2 f263577i;

    /* renamed from: j */
    public final x0 f263578j;

    public o0(String finderUserName, s0 s0Var, y requestListener) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(requestListener, "requestListener");
        this.f263569a = finderUserName;
        this.f263570b = s0Var;
        this.f263571c = requestListener;
        this.f263572d = oh5.h.a(a0.f263492d);
        this.f263573e = new io0.f();
        this.f263574f = new io0.d(new n0(this));
        this.f263575g = new g0(this);
        this.f263578j = y0.a(p1.f293214a.plus(r3.a(null, 1, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0742  */
    /* JADX WARN: Type inference failed for: r1v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r25v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v15 */
    /* JADX WARN: Type inference failed for: r29v16 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r5v35, types: [float] */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ho0.o0 r35, com.tencent.maas.moviecomposing.segments.ClipSegment r36, kotlin.coroutines.Continuation r37) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1906
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ho0.o0.a(ho0.o0, com.tencent.maas.moviecomposing.segments.ClipSegment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.List r10) {
        /*
            r9 = this;
            java.lang.String r0 = "allClipSegment"
            kotlin.jvm.internal.o.g(r10, r0)
            io0.d r0 = r9.f263574f
            java.util.concurrent.ConcurrentHashMap r0 = r0.f271473b
            r0.clear()
            ho0.y r0 = r9.f263571c
            r0.b()
            io0.f r1 = r9.f263573e
            java.util.concurrent.ConcurrentHashMap r1 = r1.f271478a
            r1.clear()
            java.lang.String r1 = "VideoSubtitleService"
            r2 = 0
            zj0.s0 r3 = r9.f263570b
            if (r3 != 0) goto L28
            java.lang.String r10 = "automaticSubtitles: mjAudioTaskManager == null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r10, r2)
            r0.a()
            return
        L28:
            java.lang.Class<zj0.h0> r4 = zj0.h0.class
            bv4.m r4 = bv4.n0.c(r4)
            zj0.h0 r4 = (zj0.h0) r4
            js0.m0 r4 = (js0.m0) r4
            boolean r4 = r4.Na()
            ho0.g0 r5 = r9.f263575g
            if (r4 == 0) goto L47
            ko0.m r3 = new ko0.m
            eo0.r r4 = new eo0.r
            java.lang.String r6 = r9.f263569a
            r4.<init>(r6, r5)
            r3.<init>(r4)
            goto L52
        L47:
            ko0.m r4 = new ko0.m
            eo0.a0 r6 = new eo0.a0
            r6.<init>(r3, r5)
            r4.<init>(r6)
            r3 = r4
        L52:
            r9.f263576h = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r10 = r10.iterator()
        L5d:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto Lba
            java.lang.Object r4 = r10.next()
            com.tencent.maas.moviecomposing.segments.ClipSegment r4 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r4
            r4.getClass()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            com.tencent.maas.moviecomposing.Timeline r6 = r4.D()
            if (r6 == 0) goto L79
            java.lang.Boolean r6 = com.tencent.maas.moviecomposing.segments.ClipSegment.K0(r4, r6)
            goto L7a
        L79:
            r6 = r5
        L7a:
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto Lb3
            com.tencent.maas.moviecomposing.Timeline r6 = r4.D()
            if (r6 == 0) goto L8a
            java.lang.Boolean r5 = com.tencent.maas.moviecomposing.segments.ClipSegment.V0(r4, r6)
        L8a:
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L91
            goto Lb3
        L91:
            java.lang.String r5 = r4.s1()
            if (r5 == 0) goto La0
            int r5 = r5.length()
            if (r5 != 0) goto L9e
            goto La0
        L9e:
            r5 = 0
            goto La1
        La0:
            r5 = 1
        La1:
            if (r5 == 0) goto La4
            goto Lb3
        La4:
            com.tencent.maas.model.time.MJTimeRange r5 = r4.B()
            java.lang.String r6 = "getPresentationTimeRange(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            boolean r5 = r5.isValid()
            if (r5 != 0) goto Lb4
        Lb3:
            r4 = r2
        Lb4:
            if (r4 == 0) goto L5d
            r3.add(r4)
            goto L5d
        Lba:
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto Lc9
            java.lang.String r10 = "automaticSubtitles: videoClipSegments isEmpty"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r10, r2)
            r0.c(r2)
            return
        Lc9:
            kotlinx.coroutines.x0 r10 = r9.f263578j
            r4 = 0
            r5 = 0
            ho0.c0 r6 = new ho0.c0
            r6.<init>(r3, r9, r2)
            r7 = 3
            r8 = 0
            r3 = r10
            kotlinx.coroutines.q2 r10 = kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
            r9.f263577i = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ho0.o0.b(java.util.List):void");
    }

    public final void c() {
        this.f263573e.f271478a.clear();
        io0.d dVar = this.f263574f;
        dVar.f271474c.removeCallbacksAndMessages(null);
        dVar.f271473b.clear();
        ko0.m mVar = this.f263576h;
        if (mVar != null) {
            mVar.b();
        }
        this.f263576h = null;
        q2 q2Var = this.f263577i;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f263577i = null;
    }
}
