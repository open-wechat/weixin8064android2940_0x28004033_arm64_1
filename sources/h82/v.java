package h82;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f259870d;

    /* renamed from: e, reason: collision with root package name */
    public Object f259871e;

    /* renamed from: f, reason: collision with root package name */
    public int f259872f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f259873g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f259874h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f259875i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(List list, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f259874h = list;
        this.f259875i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f259874h, this.f259875i, continuation);
        vVar.f259873g = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ae -> B:19:0x00b2). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f259872f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r1 = r14.f259871e
            java.lang.StringBuilder r1 = (java.lang.StringBuilder) r1
            java.lang.Object r4 = r14.f259870d
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r14.f259873g
            java.util.Iterator r5 = (java.util.Iterator) r5
            kotlin.ResultKt.throwOnFailure(r15)
            r6 = r4
            r4 = r1
            r1 = r0
            r0 = r14
            goto Lb2
        L1f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L27:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.f259873g
            kotlinx.coroutines.x0 r15 = (kotlinx.coroutines.x0) r15
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r4 = r14.f259874h
            java.util.Iterator r10 = r4.iterator()
        L39:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L81
            java.lang.Object r4 = r10.next()
            r11 = r4
            wq4.rk1 r11 = (wq4.rk1) r11
            r5 = 0
            r6 = 0
            h82.r r7 = new h82.r
            boolean r12 = r14.f259875i
            r7.<init>(r11, r12, r3)
            r8 = 3
            r9 = 0
            r4 = r15
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r4, r5, r6, r7, r8, r9)
            r1.add(r4)
            h82.s r7 = new h82.s
            r7.<init>(r11, r12, r3)
            r4 = r15
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r4, r5, r6, r7, r8, r9)
            r1.add(r4)
            h82.t r7 = new h82.t
            r7.<init>(r11, r3)
            r4 = r15
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r4, r5, r6, r7, r8, r9)
            r1.add(r4)
            h82.u r7 = new h82.u
            r7.<init>(r11, r12, r3)
            r4 = r15
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r4, r5, r6, r7, r8, r9)
            r1.add(r4)
            goto L39
        L81:
            java.util.Iterator r15 = r1.iterator()
            r5 = r15
            r15 = r14
        L87:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lc1
            java.lang.Object r1 = r5.next()
            kotlinx.coroutines.e1 r1 = (kotlinx.coroutines.e1) r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "#refreshInner result:"
            r4.append(r6)
            r15.f259873g = r5
            java.lang.String r6 = "FinderGesturesFilesManager"
            r15.f259870d = r6
            r15.f259871e = r4
            r15.f259872f = r2
            java.lang.Object r1 = r1.f(r15)
            if (r1 != r0) goto Lae
            return r0
        Lae:
            r13 = r0
            r0 = r15
            r15 = r1
            r1 = r13
        Lb2:
            java.lang.String r15 = (java.lang.String) r15
            r4.append(r15)
            java.lang.String r15 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r15, r3)
            r15 = r0
            r0 = r1
            goto L87
        Lc1:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
