package xs0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f427355d;

    /* renamed from: e */
    public final /* synthetic */ b2 f427356e;

    /* renamed from: f */
    public final /* synthetic */ List f427357f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b2 b2Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f427356e = b2Var;
        this.f427357f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f427356e, this.f427357f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009a A[LOOP:0: B:44:0x0094->B:46:0x009a, LOOP_END] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f427355d
            r2 = 0
            java.lang.String r3 = "MicroMsg.Template.TemplateControlUIC"
            r4 = 1
            java.util.List r5 = r8.f427357f
            xs0.b2 r6 = r8.f427356e
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L14
            kotlin.ResultKt.throwOnFailure(r9)
            goto L53
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = "show wecaht backend list"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
            boolean r9 = r6.Y3()
            if (r9 == 0) goto L85
            android.app.Activity r9 = r6.getContext()
            java.lang.String r1 = "context"
            kotlin.jvm.internal.o.g(r9, r1)
            d05.z r1 = d05.z.f207384a
            boolean r7 = r9 instanceof androidx.appcompat.app.AppCompatActivity
            if (r7 == 0) goto L79
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            d05.v r9 = r1.a(r9)
            java.lang.Class<os0.l> r1 = os0.l.class
            d05.c r9 = r9.c(r1)
            os0.l r9 = (os0.l) r9
            r8.f427355d = r4
            ls0.g5 r9 = ls0.g5.f299614a
            java.lang.Object r9 = r9.n(r5, r8)
            if (r9 != r0) goto L53
            return r0
        L53:
            java.util.List r9 = (java.util.List) r9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "template list filter before: "
            r0.<init>(r1)
            int r1 = r5.size()
            r0.append(r1)
            java.lang.String r1 = " after: "
            r0.append(r1)
            int r1 = r9.size()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            r5 = r9
            goto L85
        L79:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L85:
            java.util.ArrayList r9 = new java.util.ArrayList
            r0 = 10
            int r0 = ph5.d0.q(r5, r0)
            r9.<init>(r0)
            java.util.Iterator r0 = r5.iterator()
        L94:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Laa
            java.lang.Object r1 = r0.next()
            wq4.gm6 r1 = (wq4.gm6) r1
            com.tencent.mm.mj_template.sns.compose.widget.i5 r2 = com.tencent.mm.mj_template.sns.compose.widget.j5.f65901m
            com.tencent.mm.mj_template.sns.compose.widget.j5 r1 = r2.c(r1)
            r9.add(r1)
            goto L94
        Laa:
            com.tencent.mm.mj_template.sns.compose.widget.l7 r0 = r6.b4()
            r0.c(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
