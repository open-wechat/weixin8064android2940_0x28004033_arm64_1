package we2;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import kotlin.coroutines.Continuation;
import s65.q1;
import wq4.al2;

/* loaded from: classes.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f391300d;

    /* renamed from: e, reason: collision with root package name */
    public int f391301e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f391302f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f391303g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ oh5.l f391304h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f391305i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q1 f391306m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f391307n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, al2 al2Var, oh5.l lVar, BaseFeedLoader baseFeedLoader, q1 q1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f391302f = context;
        this.f391303g = al2Var;
        this.f391304h = lVar;
        this.f391305i = baseFeedLoader;
        this.f391306m = q1Var;
        this.f391307n = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f391302f, this.f391303g, this.f391304h, this.f391305i, this.f391306m, this.f391307n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00af  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f391301e
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2e
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r13.f391300d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lcb
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            java.lang.Object r1 = r13.f391300d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lab
        L2a:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L81
        L2e:
            kotlin.ResultKt.throwOnFailure(r14)
            wq4.jm2 r14 = new wq4.jm2
            r14.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r6 = 10460(0x28dc, float:1.4658E-41)
            wq4.al2 r7 = r13.f391303g
            wq4.rq0 r1 = r1.b(r6, r7)
            r14.set(r5, r1)
            oh5.l r1 = r13.f391304h
            java.lang.Object r6 = r1.f319908e
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r6 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r6
            long r6 = r6.getItemId()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r14.set(r4, r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r14.set(r3, r6)
            java.lang.Object r1 = r1.f319908e
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r1
            java.lang.String r1 = r1.c0()
            r6 = 4
            r14.set(r6, r1)
            com.tencent.mm.modelbase.i r14 = r14.d()
            qp2.j r14 = (qp2.j) r14
            android.content.Context r7 = r13.f391302f
            r8 = 0
            r9 = 0
            r11 = 6
            r12 = 0
            r6 = r14
            qp2.j.r(r6, r7, r8, r9, r11, r12)
            r13.f391301e = r5
            java.lang.Object r14 = m82.g.c(r14, r2, r13, r5, r2)
            if (r14 != r0) goto L81
            return r0
        L81:
            r1 = r14
            m82.h r1 = (m82.h) r1
            oh5.l r8 = r13.f391304h
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r9 = r13.f391305i
            s65.q1 r10 = r13.f391306m
            java.lang.String r11 = r13.f391307n
            boolean r14 = r1 instanceof m82.i
            if (r14 == 0) goto Lab
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L98
            th5.l r14 = r13.getContext()
        L98:
            we2.d0 r12 = new we2.d0
            r7 = 0
            r5 = r12
            r6 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r13.f391300d = r1
            r13.f391301e = r4
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r12, r13)
            if (r14 != r0) goto Lab
            return r0
        Lab:
            boolean r14 = r1 instanceof m82.b
            if (r14 == 0) goto Lcb
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto Lb7
            th5.l r14 = r13.getContext()
        Lb7:
            we2.c0 r4 = new we2.c0
            android.content.Context r5 = r13.f391302f
            java.lang.String r6 = r13.f391307n
            r4.<init>(r1, r2, r5, r6)
            r13.f391300d = r1
            r13.f391301e = r3
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r4, r13)
            if (r14 != r0) goto Lcb
            return r0
        Lcb:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
