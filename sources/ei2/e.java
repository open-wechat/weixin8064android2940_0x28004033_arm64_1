package ei2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f221544d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f221545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f221546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f221546f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f221546f, continuation);
        eVar.f221545e = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0095 -> B:30:0x0098). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f221544d
            java.lang.String r3 = "FinderLivePlayTogetherBottomBarUIC"
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L2e
            if (r2 == r6) goto L24
            if (r2 != r4) goto L1c
            java.lang.Object r2 = r0.f221545e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            kotlin.ResultKt.throwOnFailure(r18)
            r7 = r6
            r6 = r0
            goto L98
        L1c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L24:
            java.lang.Object r2 = r0.f221545e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            kotlin.ResultKt.throwOnFailure(r18)
            r7 = r6
            r6 = r0
            goto L8b
        L2e:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.f221545e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            r7 = r0
        L36:
            boolean r8 = kotlinx.coroutines.y0.h(r2)
            ei2.p r9 = r7.f221546f
            if (r8 == 0) goto Lb3
            boolean r8 = r9.f221574o
            if (r8 == 0) goto Lb3
            long r10 = r9.f221575p
            r12 = 0
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 <= 0) goto Lb3
            long r14 = android.os.SystemClock.elapsedRealtime()
            r18 = r7
            long r6 = r9.f221576q
            long r14 = r14 - r6
            long r10 = r10 - r14
            int r6 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r6 <= 0) goto L5a
            r6 = r10
            goto L5b
        L5a:
            r6 = r12
        L5b:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "checkPreload: delay preload, delay="
            r14.<init>(r15)
            r14.append(r6)
            java.lang.String r15 = ", preloadIntervalMs="
            r14.append(r15)
            long r8 = r9.f221575p
            r14.append(r8)
            java.lang.String r8 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r5)
            int r6 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r6 <= 0) goto L88
            r6 = r18
            r6.f221545e = r2
            r7 = 1
            r6.f221544d = r7
            java.lang.Object r8 = kotlinx.coroutines.j1.b(r10, r6)
            if (r8 != r1) goto L8b
            return r1
        L88:
            r6 = r18
            r7 = 1
        L8b:
            r6.f221545e = r2
            r6.f221544d = r4
            ei2.p r8 = r6.f221546f
            java.lang.Object r8 = ei2.p.D3(r8, r7, r6)
            if (r8 != r1) goto L98
            return r1
        L98:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "heckPreload: after preload, preloadIntervalMs="
            r8.<init>(r9)
            ei2.p r9 = r6.f221546f
            long r9 = r9.f221575p
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r5)
            r16 = r7
            r7 = r6
            r6 = r16
            goto L36
        Lb3:
            r9.f221578s = r5
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
