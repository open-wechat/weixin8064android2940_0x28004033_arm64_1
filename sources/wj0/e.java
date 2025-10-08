package wj0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w1;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jj0.i;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class e extends h {

    /* renamed from: r, reason: collision with root package name */
    public final hj0.d f392475r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.loader.cache.memory.e f392476s;

    /* renamed from: t, reason: collision with root package name */
    public final i f392477t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(sj0.a _url, mj0.f target, fj0.h reaper, w1 w1Var) {
        super(_url, target, reaper, w1Var);
        o.g(_url, "_url");
        o.g(target, "target");
        o.g(reaper, "reaper");
        fj0.h hVar = this.f392481h;
        this.f392475r = hVar.f229634j;
        this.f392476s = hVar.f229633i;
        this.f392477t = hVar.f229636l;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(ij0.h r20, wj0.f r21) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wj0.e.h(ij0.h, wj0.f):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i() {
        /*
            r4 = this;
            r0 = 0
            sj0.a r1 = r4.f392479f
            if (r1 != 0) goto L6
            return r0
        L6:
            r2 = 1
            if (r1 == 0) goto L1a
            sj0.b r3 = sj0.b.ASSET_DATA
            sj0.b r1 = r1.f356743b
            if (r1 == r3) goto L1a
            sj0.b r3 = sj0.b.DRAWABLE_ID
            if (r1 == r3) goto L1a
            sj0.b r3 = sj0.b.LOCAL_PATH
            if (r1 != r3) goto L18
            goto L1a
        L18:
            r1 = r0
            goto L1b
        L1a:
            r1 = r2
        L1b:
            if (r1 == 0) goto L1e
            return r2
        L1e:
            fj0.h r1 = r4.f392481h
            ij0.i r1 = r1.f229626b
            ij0.h r1 = r1.f270488d
            ij0.h r3 = ij0.h.f270482e
            if (r1 != r3) goto L29
            r0 = r2
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wj0.e.i():boolean");
    }

    public final a j(rj0.i iVar, tj0.f fVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        rj0.g gVarD;
        try {
            i iVar2 = this.f392477t;
            fj0.h hVar = this.f392481h;
            rj0.g gVarA = iVar2 != null ? iVar2.a(hVar.a().f305578a, hVar, fVar) : null;
            if (!(gVarA instanceof rj0.g)) {
                gVarA = null;
            }
            if (gVarA != null) {
                nj0.a aVar = hVar.f229637m;
                boolean z16 = false;
                if (aVar != null && nj0.a.e(aVar, null, 1, null)) {
                    z16 = true;
                }
                if (!z16) {
                    a aVar2 = new a(gVarA, new d(this, iVar, gVarA));
                    ai5.b.a(fVar, null);
                    return aVar2;
                }
                nj0.a aVar3 = hVar.f229637m;
                if (aVar3 != null && (gVarD = aVar3.d(hVar.a().f305578a, hVar, gVarA, nj0.c.f311838f)) != null) {
                    e(iVar, gVarA, gVarD, this);
                    a aVar4 = new a(gVarD, c.f392471d);
                    ai5.b.a(fVar, null);
                    return aVar4;
                }
            }
            ai5.b.a(fVar, null);
            return null;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(fVar, th6);
                throw th7;
            }
        }
    }

    public final void k(rj0.i iVar, long j16, f fVar) {
        tj0.f fVarA;
        com.tencent.mm.loader.cache.memory.e eVar;
        rj0.e eVar2 = new rj0.e();
        StringBuilder sb6 = new StringBuilder("whenDataReady ");
        sj0.a aVar = this.f392479f;
        sb6.append(aVar);
        sb6.append(" httpResponse ");
        sb6.append(iVar);
        m2.j("MicroMsg.Loader.ImageLoadWorkTask", sb6.toString(), null);
        eVar2.f346456a = 2;
        fj0.h hVar = this.f392481h;
        if (iVar != null) {
            if ((iVar.f346460a != null ? iVar : null) != null && (fVarA = iVar.a()) != null) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a aVarJ = j(iVar, fVarA);
                    if (aVarJ == null) {
                        oj0.a aVar2 = hVar.f229639o;
                        if (aVar2 != null) {
                            aVar2.a(false, new Object[0]);
                        }
                        ((g) fVar).b();
                        ai5.b.a(fVarA, null);
                        return;
                    }
                    rj0.g gVar = aVarJ.f392466a;
                    if (gVar != null) {
                        ah0.c cVar = new ah0.c("Transcoder");
                        nj0.a aVar3 = hVar.f229638n;
                        rj0.g gVarD = aVar3 != null ? aVar3.d(hVar.a().f305578a, hVar, gVar, nj0.c.f311837e) : null;
                        if (gVarD != null) {
                            gVar = gVarD;
                        }
                        nj0.a aVar4 = hVar.f229637m;
                        rj0.g gVarD2 = aVar4 != null ? aVar4.d(hVar.a().f305578a, hVar, gVar, nj0.c.f311837e) : null;
                        if (gVarD2 != null) {
                            gVar = gVarD2;
                        }
                        rj0.g gVarD3 = aVar4 != null ? aVar4.d(hVar.a().f305578a, hVar, gVar, nj0.c.f311836d) : null;
                        if (gVarD3 != null) {
                            gVar = gVarD3;
                        }
                        cVar.a();
                        Object obj = gVar.f346459a;
                        eVar2.f346457b = obj;
                        ((g) fVar).a(eVar2);
                        if (obj != null && (eVar = this.f392476s) != null) {
                            eVar.c(hVar.f229645u, aVar4, obj);
                        }
                    }
                    ah0.c cVar2 = new ah0.c("lazytask commit");
                    aVarJ.f392467b.invoke();
                    cVar2.a();
                    long j17 = jCurrentTimeMillis - j16;
                    oj0.f fVar2 = hVar.f229630f;
                    if (fVar2 != null) {
                        fVar2.b(j17);
                    }
                    oj0.a aVar5 = hVar.f229639o;
                    if (aVar5 != null) {
                        aVar5.a(true, new Object[0]);
                    }
                    ai5.b.a(fVarA, null);
                    return;
                } finally {
                }
            }
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.Loader.ImageLoadWorkTask", "httpRespone value is null %s %s", aVar, c4.b(true));
        oj0.a aVar6 = hVar.f229639o;
        if (aVar6 != null) {
            aVar6.a(false, new Object[0]);
        }
        ((g) fVar).b();
    }
}
