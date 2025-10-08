package i85;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f268382d;

    /* renamed from: e, reason: collision with root package name */
    public int f268383e;

    /* renamed from: f, reason: collision with root package name */
    public Object f268384f;

    /* renamed from: g, reason: collision with root package name */
    public Object f268385g;

    /* renamed from: h, reason: collision with root package name */
    public Object f268386h;

    /* renamed from: i, reason: collision with root package name */
    public Object f268387i;

    /* renamed from: m, reason: collision with root package name */
    public Object f268388m;

    /* renamed from: n, reason: collision with root package name */
    public int f268389n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f268390o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f268391p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f268390o = i16;
        this.f268391p = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f268390o, this.f268391p, continuation);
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
            int r1 = r12.f268389n
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            int r1 = r12.f268383e
            int r3 = r12.f268382d
            java.lang.Object r4 = r12.f268388m
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r12.f268387i
            i85.h r5 = (i85.h) r5
            java.lang.Object r6 = r12.f268386h
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r12.f268385g
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r12.f268384f
            i85.h r8 = (i85.h) r8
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
            int r1 = r12.f268390o
            i85.h r3 = r12.f268391p
            r4 = 0
            r7 = r13
            r5 = r3
            r13 = r12
            r3 = r1
            r1 = r4
            r4 = r7
        L48:
            if (r1 >= r3) goto L98
            java.util.concurrent.ConcurrentLinkedQueue r6 = r5.f268398e
            java.lang.Object r6 = r6.poll()
            l85.f r6 = (l85.f) r6
            if (r6 != 0) goto L88
            r13.f268384f = r5
            r13.f268385g = r7
            r13.f268386h = r4
            r13.f268387i = r5
            r13.f268388m = r4
            r13.f268382d = r3
            r13.f268383e = r1
            r13.f268389n = r2
            i85.e r6 = new i85.e
            r8 = 0
            r6.<init>(r2, r5, r8)
            kotlinx.coroutines.o0 r8 = r5.f268397d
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
            l85.f r13 = (l85.f) r13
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
            i85.d r10 = new i85.d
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
        throw new UnsupportedOperationException("Method not decompiled: i85.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
