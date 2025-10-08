package l95;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f296913d;

    /* renamed from: e, reason: collision with root package name */
    public int f296914e;

    /* renamed from: f, reason: collision with root package name */
    public Object f296915f;

    /* renamed from: g, reason: collision with root package name */
    public Object f296916g;

    /* renamed from: h, reason: collision with root package name */
    public Object f296917h;

    /* renamed from: i, reason: collision with root package name */
    public Object f296918i;

    /* renamed from: m, reason: collision with root package name */
    public Object f296919m;

    /* renamed from: n, reason: collision with root package name */
    public int f296920n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f296921o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f296922p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f296921o = i16;
        this.f296922p = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f296921o, this.f296922p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0073 -> B:16:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0088 -> B:18:0x008b). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f296920n
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            int r1 = r12.f296914e
            int r3 = r12.f296913d
            java.lang.Object r4 = r12.f296919m
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r12.f296918i
            l95.h r5 = (l95.h) r5
            java.lang.Object r6 = r12.f296917h
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r12.f296916g
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r12.f296915f
            l95.h r8 = (l95.h) r8
            kotlin.ResultKt.throwOnFailure(r13)
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r12
            goto L7d
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L36:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.List r13 = ph5.b0.b()
            int r1 = r12.f296921o
            l95.h r3 = r12.f296922p
            r4 = 0
            r7 = r13
            r5 = r3
            r13 = r12
            r3 = r1
            r1 = r4
            r4 = r7
        L48:
            if (r1 >= r3) goto L98
            java.util.concurrent.ConcurrentLinkedQueue r6 = r5.f296929e
            java.lang.Object r6 = r6.poll()
            m95.f r6 = (m95.f) r6
            if (r6 != 0) goto L88
            r13.f296915f = r5
            r13.f296916g = r7
            r13.f296917h = r4
            r13.f296918i = r5
            r13.f296919m = r4
            r13.f296913d = r3
            r13.f296914e = r1
            r13.f296920n = r2
            l95.e r6 = new l95.e
            r8 = 0
            r6.<init>(r2, r5, r8)
            kotlinx.coroutines.o0 r8 = r5.f296928d
            java.lang.Object r6 = kotlinx.coroutines.l.g(r8, r6, r13)
            if (r6 != r0) goto L73
            return r0
        L73:
            r9 = r5
            r8 = r7
            r5 = r4
            r7 = r5
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r13
            r13 = r6
            r6 = r9
        L7d:
            m95.f r13 = (m95.f) r13
            r11 = r6
            r6 = r13
            r13 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            r4 = r5
            r5 = r11
            goto L8b
        L88:
            r9 = r5
            r8 = r7
            r7 = r4
        L8b:
            l95.d r10 = new l95.d
            r10.<init>(r5, r6)
            r4.add(r10)
            int r1 = r1 + r2
            r4 = r7
            r7 = r8
            r5 = r9
            goto L48
        L98:
            java.util.List r13 = ph5.b0.a(r7)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: l95.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
