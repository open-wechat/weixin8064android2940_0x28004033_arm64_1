package n72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f309234d;

    /* renamed from: e */
    public /* synthetic */ Object f309235e;

    /* renamed from: f */
    public final /* synthetic */ s f309236f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(2, continuation);
        this.f309236f = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f309236f, continuation);
        rVar.f309235e = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:59:0x0057, B:51:0x0044], limit reached: 33 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0076  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0034 -> B:47:0x0037). Please report as a decompilation issue!!! */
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
            int r2 = r0.f309234d
            r3 = 1
            if (r2 == 0) goto L1c
            if (r2 != r3) goto L14
            java.lang.Object r2 = r0.f309235e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            kotlin.ResultKt.throwOnFailure(r18)
            r4 = r0
            goto L37
        L14:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1c:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.f309235e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            r4 = r0
        L24:
            boolean r5 = kotlinx.coroutines.y0.h(r2)
            if (r5 == 0) goto L76
            r4.f309235e = r2
            r4.f309234d = r3
            r5 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r4)
            if (r5 != r1) goto L37
            return r1
        L37:
            n72.s r5 = r4.f309236f
            boolean r5 = n72.s.N3(r5)
            if (r5 == 0) goto L24
            ei0.v0 r5 = qb2.nc.f334685c
            r6 = 0
            if (r5 == 0) goto L57
            wm0.o r5 = r5.f221507v
            if (r5 == 0) goto L52
            wm0.b r5 = (wm0.b) r5
            boolean r5 = r5.G()
            if (r5 != r3) goto L52
            r5 = r3
            goto L53
        L52:
            r5 = r6
        L53:
            if (r5 != r3) goto L57
            r5 = r3
            goto L58
        L57:
            r5 = r6
        L58:
            if (r5 == 0) goto L24
            np2.b r7 = np2.b.f313277b
            java.lang.String r8 = "need_block_but_camera_previewing"
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 124(0x7c, float:1.74E-43)
            r16 = 0
            ah0.z.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            ei0.v0 r5 = qb2.nc.f334685c
            if (r5 == 0) goto L24
            r5.C0()
            vh5.b.b(r6)
            goto L24
        L76:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n72.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
