package k6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.target.ImageViewTarget;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.n0;
import pl5.k0;
import s6.e;
import t6.s;
import t6.z;
import v6.r;

/* loaded from: classes12.dex */
public final class p implements j {

    /* renamed from: b */
    public final Context f286573b;

    /* renamed from: c */
    public final v6.c f286574c;

    /* renamed from: d */
    public final l6.a f286575d;

    /* renamed from: e */
    public final s f286576e;

    /* renamed from: f */
    public final f f286577f;

    /* renamed from: g */
    public final z6.j f286578g;

    /* renamed from: h */
    public final x0 f286579h;

    /* renamed from: i */
    public final t6.a f286580i;

    /* renamed from: j */
    public final t6.n f286581j;

    /* renamed from: k */
    public final z f286582k;

    /* renamed from: l */
    public final List f286583l;

    /* renamed from: m */
    public final AtomicBoolean f286584m;

    public p(Context context, v6.c defaults, l6.a bitmapPool, s memoryCache, pl5.m callFactory, f eventListenerFactory, c componentRegistry, z6.j options, z6.k kVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(defaults, "defaults");
        kotlin.jvm.internal.o.g(bitmapPool, "bitmapPool");
        kotlin.jvm.internal.o.g(memoryCache, "memoryCache");
        kotlin.jvm.internal.o.g(callFactory, "callFactory");
        kotlin.jvm.internal.o.g(eventListenerFactory, "eventListenerFactory");
        kotlin.jvm.internal.o.g(componentRegistry, "componentRegistry");
        kotlin.jvm.internal.o.g(options, "options");
        this.f286573b = context;
        this.f286574c = defaults;
        this.f286575d = bitmapPool;
        this.f286576e = memoryCache;
        this.f286577f = eventListenerFactory;
        this.f286578g = options;
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f286579h = y0.a(((b3) objA).plus(((yk5.a) b0.f293133a).f437514h).plus(new o(p0.f293213d, this)));
        l6.c cVar = memoryCache.f361728c;
        this.f286580i = new t6.a(this, cVar, null);
        t6.n nVar = new t6.n(cVar, memoryCache.f361726a, memoryCache.f361727b);
        this.f286581j = nVar;
        z zVar = new z(null);
        this.f286582k = zVar;
        o6.h hVar = new o6.h(bitmapPool);
        z6.l lVar = new z6.l(this, context, options.f442025c);
        b bVar = new b(componentRegistry);
        bVar.b(new e(), String.class);
        bVar.b(new s6.a(), Uri.class);
        bVar.b(new s6.d(context), Uri.class);
        bVar.b(new s6.c(context), Integer.class);
        bVar.a(new q6.k(callFactory), Uri.class);
        bVar.a(new q6.l(callFactory), k0.class);
        bVar.a(new q6.h(options.f442023a), File.class);
        bVar.a(new q6.a(context), Uri.class);
        bVar.a(new q6.c(context), Uri.class);
        bVar.a(new q6.m(context, hVar), Uri.class);
        bVar.a(new q6.d(hVar), Drawable.class);
        bVar.a(new q6.b(), Bitmap.class);
        o6.c cVar2 = new o6.c(context);
        List list = bVar.f286532d;
        ((ArrayList) list).add(cVar2);
        List listQ0 = n0.Q0(bVar.f286529a);
        this.f286583l = n0.s0(listQ0, new r6.c(new c(listQ0, n0.Q0(bVar.f286530b), n0.Q0(bVar.f286531c), n0.Q0(list)), bitmapPool, memoryCache.f361728c, memoryCache.f361726a, nVar, zVar, lVar, hVar, null));
        this.f286584m = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x03f5: MOVE (r6 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:379:0x03f4 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x03fd: MOVE (r11 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:381:0x03fa */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x03f6: MOVE (r3 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:379:0x03f4 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x03fb: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:381:0x03fa */
    /* JADX WARN: Removed duplicated region for block: B:221:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00c0 A[PHI: r1 r2 r3 r6 r10 r11
  0x00c0: PHI (r1v21 ??) = (r1v17 ??), (r1v17 ??), (r1v28 ??) binds: [B:322:0x02f3, B:319:0x02d5, B:238:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r2v21 t6.b0) = (r2v17 t6.b0), (r2v17 t6.b0), (r2v27 t6.b0) binds: [B:322:0x02f3, B:319:0x02d5, B:238:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r3v27 java.lang.Object) = (r3v24 java.lang.Object), (r3v25 java.lang.Object), (r3v1 java.lang.Object) binds: [B:322:0x02f3, B:319:0x02d5, B:238:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r6v22 k6.g) = (r6v18 k6.g), (r6v18 k6.g), (r6v26 k6.g) binds: [B:322:0x02f3, B:319:0x02d5, B:238:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r10v14 'request' v6.j) = (r10v10 'request' v6.j), (r10v10 'request' v6.j), (r10v18 'request' v6.j) binds: [B:322:0x02f3, B:319:0x02d5, B:238:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r11v29 k6.p) = (r11v25 k6.p), (r11v25 k6.p), (r11v33 k6.p) binds: [B:322:0x02f3, B:319:0x02d5, B:238:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0233 A[Catch: all -> 0x0408, TRY_LEAVE, TryCatch #4 {all -> 0x0408, blocks: (B:294:0x0225, B:296:0x0229, B:309:0x0269, B:311:0x026d, B:312:0x0270, B:383:0x0400, B:385:0x0404, B:386:0x0407, B:299:0x0233, B:282:0x01ef, B:285:0x01fb, B:288:0x0208, B:389:0x040c, B:390:0x0411, B:300:0x0237, B:305:0x0250, B:308:0x0260, B:303:0x023e), top: B:417:0x01ef, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x023e A[Catch: all -> 0x025d, TryCatch #8 {all -> 0x025d, blocks: (B:300:0x0237, B:305:0x0250, B:308:0x0260, B:303:0x023e), top: B:422:0x0237, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0250 A[Catch: all -> 0x025d, TryCatch #8 {all -> 0x025d, blocks: (B:300:0x0237, B:305:0x0250, B:308:0x0260, B:303:0x023e), top: B:422:0x0237, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x026d A[Catch: all -> 0x0408, TryCatch #4 {all -> 0x0408, blocks: (B:294:0x0225, B:296:0x0229, B:309:0x0269, B:311:0x026d, B:312:0x0270, B:383:0x0400, B:385:0x0404, B:386:0x0407, B:299:0x0233, B:282:0x01ef, B:285:0x01fb, B:288:0x0208, B:389:0x040c, B:390:0x0411, B:300:0x0237, B:305:0x0250, B:308:0x0260, B:303:0x023e), top: B:417:0x01ef, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x02c2 A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:238:0x00bd, B:316:0x0297, B:318:0x02c2, B:321:0x02d9, B:246:0x0109), top: B:410:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02d9 A[Catch: all -> 0x0110, TRY_LEAVE, TryCatch #0 {all -> 0x0110, blocks: (B:238:0x00bd, B:316:0x0297, B:318:0x02c2, B:321:0x02d9, B:246:0x0109), top: B:410:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02fe A[Catch: all -> 0x03eb, TRY_LEAVE, TryCatch #7 {all -> 0x03eb, blocks: (B:232:0x0072, B:367:0x03cd, B:324:0x02f7, B:326:0x02fe, B:362:0x03a2, B:364:0x03a6), top: B:410:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0389 A[Catch: all -> 0x039a, TryCatch #6 {all -> 0x039a, blocks: (B:351:0x0381, B:353:0x0389, B:355:0x038d, B:358:0x0396, B:359:0x0399), top: B:420:0x0381 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x03a2 A[Catch: all -> 0x03eb, TRY_ENTER, TryCatch #7 {all -> 0x03eb, blocks: (B:232:0x0072, B:367:0x03cd, B:324:0x02f7, B:326:0x02fe, B:362:0x03a2, B:364:0x03a6), top: B:410:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x03e0 A[Catch: all -> 0x03e6, TRY_LEAVE, TryCatch #3 {all -> 0x03e6, blocks: (B:368:0x03db, B:371:0x03e0), top: B:415:0x03db }] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0418 A[Catch: all -> 0x004f, TryCatch #11 {all -> 0x004f, blocks: (B:227:0x0049, B:398:0x0446, B:401:0x0458, B:392:0x0414, B:394:0x0418, B:404:0x0461, B:405:0x046c), top: B:410:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0458 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #11 {all -> 0x004f, blocks: (B:227:0x0049, B:398:0x0446, B:401:0x0458, B:392:0x0414, B:394:0x0418, B:404:0x0461, B:405:0x046c), top: B:410:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0461 A[Catch: all -> 0x004f, TRY_ENTER, TryCatch #11 {all -> 0x004f, blocks: (B:227:0x0049, B:398:0x0446, B:401:0x0458, B:392:0x0414, B:394:0x0418, B:404:0x0461, B:405:0x046c), top: B:410:0x002e }] */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.lifecycle.x, coil.memory.BaseRequestDelegate] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v43, types: [coil.memory.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r11v44, types: [coil.memory.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r14v6, types: [androidx.lifecycle.x, coil.memory.ViewTargetRequestDelegate] */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v28, types: [coil.memory.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r27v0, types: [coil.memory.RequestDelegate, int] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v5, types: [coil.memory.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(k6.p r25, v6.j r26, int r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k6.p.a(k6.p, v6.j, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public v6.e b(v6.j request) {
        kotlin.jvm.internal.o.g(request, "request");
        q2 q2VarD = kotlinx.coroutines.l.d(this.f286579h, null, null, new k(this, request, null), 3, null);
        x6.b bVar = request.f379182c;
        return bVar instanceof x6.c ? new r(z6.d.b(((ImageViewTarget) ((x6.c) bVar)).f25616d).a(q2VarD), (x6.c) bVar) : new v6.a(q2VarD);
    }
}
