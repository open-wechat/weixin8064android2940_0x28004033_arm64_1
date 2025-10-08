package c84;

import android.content.Context;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gf5.hc0;
import gf5.kb0;
import i90.p0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import pp2.f5;
import up3.t;
import y64.f0;
import y64.v;

/* loaded from: classes9.dex */
public final class r implements a84.c, a84.b {

    /* renamed from: a, reason: collision with root package name */
    public a84.a f20893a;

    /* renamed from: b, reason: collision with root package name */
    public long f20894b;

    /* renamed from: c, reason: collision with root package name */
    public long f20895c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20896d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f20897e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f20898f;

    /* renamed from: g, reason: collision with root package name */
    public kb0 f20899g;

    /* renamed from: h, reason: collision with root package name */
    public String f20900h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f20901i;

    /* renamed from: j, reason: collision with root package name */
    public final y64.b f20902j;

    /* renamed from: k, reason: collision with root package name */
    public final int f20903k;

    /* renamed from: l, reason: collision with root package name */
    public final String f20904l;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f20905m;

    public r(Context context) {
        y64.c cVar;
        kotlin.jvm.internal.o.g(context, "context");
        this.f20901i = y0.b();
        int iHashCode = hashCode();
        this.f20903k = iHashCode;
        this.f20904l = "MicroMsg.TingFinderPlayerCore@" + iHashCode;
        oh5.g gVarA = oh5.h.a(new j(this));
        ((na0.q) ((oa0.q) n0.c(oa0.q.class))).getClass();
        v vVar = new v(context);
        this.f20902j = vVar;
        vVar.I(new e(this), 400L);
        vVar.K = new f(this);
        vVar.L = new g(this);
        y64.c cVar2 = vVar.f432460c;
        if (cVar2 != null) {
            ((f0) cVar2).setOnInfoListener(new h(this));
        }
        vVar.D(new i(this));
        if (!(((Boolean) ((oh5.n) gVarA).getValue()).booleanValue() && ((t) ((p0) n0.c(p0.class))).Ca()) || (cVar = vVar.f432460c) == null) {
            return;
        }
        ((na0.q) ((oa0.q) n0.c(oa0.q.class))).getClass();
        ((f0) cVar).b(new z64.b("finder", 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(c84.r r5, long r6, java.lang.String r8, gf5.dc0 r9, kotlin.coroutines.Continuation r10) {
        /*
            r5.getClass()
            boolean r0 = r10 instanceof c84.k
            if (r0 == 0) goto L16
            r0 = r10
            c84.k r0 = (c84.k) r0
            int r1 = r0.f20875g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f20875g = r1
            goto L1b
        L16:
            c84.k r0 = new c84.k
            r0.<init>(r5, r10)
        L1b:
            java.lang.Object r10 = r0.f20873e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f20875g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.f20872d
            c84.r r5 = (c84.r) r5
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L30
            goto Laf
        L30:
            r6 = move-exception
            goto Lb3
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r9 == 0) goto L53
            boolean[] r10 = r9.f239300w
            r2 = 3
            boolean r10 = r10[r2]
            if (r10 == 0) goto L4a
            com.tencent.mm.protobuf.g r9 = r9.f239286f
            goto L4c
        L4a:
            com.tencent.mm.protobuf.g r9 = com.tencent.mm.protobuf.g.f181695b
        L4c:
            if (r9 == 0) goto L53
            byte[] r9 = r9.g()
            goto L54
        L53:
            r9 = r4
        L54:
            if (r9 == 0) goto La4
            int r10 = r9.length
            if (r10 != 0) goto L5b
            r10 = r3
            goto L5c
        L5b:
            r10 = 0
        L5c:
            r10 = r10 ^ r3
            if (r10 == 0) goto La4
            com.tencent.mm.protocal.protobuf.FinderObject r10 = new com.tencent.mm.protocal.protobuf.FinderObject
            r10.<init>()
            r10.parseFrom(r9)     // Catch: java.io.IOException -> L9c
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r9 = r10.getObjectDesc()     // Catch: java.io.IOException -> L9c
            if (r9 == 0) goto L87
            java.util.LinkedList r9 = r9.getMedia()     // Catch: java.io.IOException -> L9c
            if (r9 == 0) goto L87
            java.lang.Object r9 = r9.getFirst()     // Catch: java.io.IOException -> L9c
            com.tencent.mm.protocal.protobuf.FinderMedia r9 = (com.tencent.mm.protocal.protobuf.FinderMedia) r9     // Catch: java.io.IOException -> L9c
            if (r9 == 0) goto L87
            wq4.z51 r9 = r9.getHls_spec()     // Catch: java.io.IOException -> L9c
            if (r9 == 0) goto L87
            r2 = 2
            java.lang.String r9 = r9.getString(r2)     // Catch: java.io.IOException -> L9c
            goto L88
        L87:
            r9 = r4
        L88:
            r5.f20900h = r9     // Catch: java.io.IOException -> L9c
            java.lang.Class<pp2.f5> r9 = pp2.f5.class
            bv4.m r9 = bv4.n0.c(r9)     // Catch: java.io.IOException -> L9c
            pp2.f5 r9 = (pp2.f5) r9     // Catch: java.io.IOException -> L9c
            dz0.w6 r9 = (dz0.w6) r9     // Catch: java.io.IOException -> L9c
            r64.a r9 = r9.lb(r10)     // Catch: java.io.IOException -> L9c
            if (r9 == 0) goto La4
            r1 = r9
            goto Lcc
        L9c:
            java.lang.String r9 = r5.f20904l
            java.lang.String r10 = "parseFrom finderObject fail"
            com.tencent.mm.sdk.platformtools.m2.s(r9, r10, r4)
        La4:
            r0.f20872d = r5     // Catch: java.lang.Exception -> L30
            r0.f20875g = r3     // Catch: java.lang.Exception -> L30
            java.lang.Object r10 = r5.p(r6, r8, r0)     // Catch: java.lang.Exception -> L30
            if (r10 != r1) goto Laf
            goto Lcc
        Laf:
            r1 = r10
            r64.a r1 = (r64.a) r1     // Catch: java.lang.Exception -> L30
            goto Lcc
        Lb3:
            java.lang.String r5 = r5.f20904l
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "requestFinderData fail "
            r7.<init>(r8)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r5, r6, r4)
            r1 = r4
        Lcc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c84.r.e(c84.r, long, java.lang.String, gf5.dc0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // a84.b
    public void a(di5.l lVar) {
        this.f20905m = lVar;
        if (!((v) this.f20902j).t() || lVar == null) {
            return;
        }
        lVar.invoke(this);
    }

    @Override // a84.c
    public float b() {
        return ((v) this.f20902j).f432470m;
    }

    @Override // a84.b
    public di5.l c() {
        return this.f20905m;
    }

    @Override // a84.c
    public void d(float f16) {
        v vVar = (v) this.f20902j;
        vVar.f432470m = f16;
        y64.c cVar = vVar.f432460c;
        if (cVar != null) {
            cVar.setPlaySpeedRatio(f16);
        }
    }

    @Override // a84.c
    public void f(boolean z16) {
        m2.j(this.f20904l, "pause", null);
        this.f20898f = true;
        y64.b.h(this.f20902j, true, false, 2, null);
    }

    @Override // a84.c
    public long g() {
        return this.f20894b;
    }

    @Override // a84.c
    public long h() {
        return this.f20895c;
    }

    @Override // a84.c
    public kb0 i() {
        kb0 kb0Var = this.f20899g;
        if (kb0Var == null) {
            kb0 kb0Var2 = kb0.f241598q;
            kotlin.jvm.internal.o.f(kb0Var2, "getDefaultInstance(...)");
            return kb0Var2;
        }
        if (kb0Var != null) {
            return kb0Var;
        }
        kotlin.jvm.internal.o.o("mPlayingItem");
        throw null;
    }

    @Override // a84.c
    public long j() {
        return 0L;
    }

    @Override // a84.c
    public String k() {
        return "TingFinderPlayerCore";
    }

    @Override // a84.c
    public void l(byte[] buffer, boolean z16, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        m2.j(this.f20904l, "setAudioMixPcmBuffer sr:" + i17 + ", ch:" + i19 + ", format:" + i18 + ", len:" + buffer.length, null);
    }

    @Override // a84.c
    public void m(a84.a aVar) {
        m2.j(this.f20904l, "set callback " + aVar, null);
        this.f20893a = aVar;
    }

    @Override // a84.c
    public void n(hc0 tingPlayerContext) {
        kotlin.jvm.internal.o.g(tingPlayerContext, "tingPlayerContext");
        if (tingPlayerContext.f240671m[1]) {
            m2.j(this.f20904l, "try begin startPlay", null);
            kotlinx.coroutines.l.d(this.f20901i, null, null, new q(tingPlayerContext, this, null), 3, null);
        } else {
            a84.a aVar = this.f20893a;
            if (aVar != null) {
                a84.a.a(aVar, 12, null, 2, null);
            }
        }
    }

    @Override // a84.c
    public int o() {
        return this.f20903k;
    }

    public final Object p(long j16, String str, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        f5 f5Var = (f5) n0.c(f5.class);
        m mVar = new m(this, f5Var, nVar);
        w6 w6Var = (w6) f5Var;
        FinderObject finderObjectYg = w6Var.Yg(j16, str, 0, false, false, "", mVar);
        if (finderObjectYg != null) {
            r64.a aVarLb = w6Var.lb(finderObjectYg);
            if (aVarLb != null) {
                nVar.resumeWith(Result.m311constructorimpl(aVarLb));
            } else {
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new Exception("media Info from cache finderObject failed"))));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // a84.c
    public void release() {
        m2.j(this.f20904l, "release", null);
        stop();
    }

    @Override // a84.c
    public void reset() {
    }

    @Override // a84.c
    public void resume() {
        m2.j(this.f20904l, "resume", null);
        this.f20898f = false;
        ((v) this.f20902j).O();
    }

    @Override // a84.c
    public void seek(long j16) {
        m2.j(this.f20904l, "seek " + j16, null);
        a84.a aVar = this.f20893a;
        if (aVar != null) {
            a84.a.a(aVar, 9, null, 2, null);
        }
        ((v) this.f20902j).z((int) j16, false, new o(this));
    }

    @Override // a84.b
    public void setSurface(Surface surface) {
        y64.b.f(this.f20902j, surface, false, 2, null);
    }

    @Override // a84.c
    public void setVolume(float f16) {
        ((v) this.f20902j).K(f16);
    }

    @Override // a84.c
    public void stop() {
        m2.j(this.f20904l, "stop", null);
        this.f20893a = null;
        this.f20897e = true;
        ((v) this.f20902j).stop();
    }

    @Override // a84.b
    public int videoHeight() {
        y64.c cVar = ((v) this.f20902j).f432460c;
        if (cVar != null) {
            return ((f0) cVar).getVideoHeight();
        }
        return 0;
    }

    @Override // a84.b
    public int videoWidth() {
        y64.c cVar = ((v) this.f20902j).f432460c;
        if (cVar != null) {
            return ((f0) cVar).getVideoWidth();
        }
        return 0;
    }
}
