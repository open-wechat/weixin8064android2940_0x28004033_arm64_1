package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f427417d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f427418e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f427419f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f427420g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(b2 b2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f427419f = b2Var;
        this.f427420g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n1 n1Var = new n1(this.f427419f, this.f427420g, continuation);
        n1Var.f427418e = obj;
        return n1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f427417d
            oh5.f0 r2 = oh5.f0.f319900a
            java.lang.String r3 = r14.f427420g
            r4 = 2
            r5 = 1
            r6 = 0
            xs0.b2 r7 = r14.f427419f
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L23
            if (r1 != r4) goto L1b
            java.lang.Object r0 = r14.f427418e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8a
        L1b:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L23:
            java.lang.Object r1 = r14.f427418e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r15)
            goto L62
        L2b:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.f427418e
            r1 = r15
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            android.app.Activity r15 = r7.getContext()
            java.lang.String r8 = "context"
            kotlin.jvm.internal.o.g(r15, r8)
            d05.z r8 = d05.z.f207384a
            boolean r9 = r15 instanceof androidx.appcompat.app.AppCompatActivity
            if (r9 == 0) goto Lb9
            androidx.appcompat.app.AppCompatActivity r15 = (androidx.appcompat.app.AppCompatActivity) r15
            d05.v r15 = r8.a(r15)
            java.lang.Class<os0.l> r8 = os0.l.class
            d05.c r15 = r15.c(r8)
            r8 = r15
            os0.l r8 = (os0.l) r8
            java.lang.String r9 = r14.f427420g
            r10 = 0
            r12 = 2
            r13 = 0
            r14.f427418e = r1
            r14.f427417d = r5
            r11 = r14
            java.lang.Object r15 = os0.l.t2(r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L62
            return r0
        L62:
            kotlinx.coroutines.flow.j r15 = (kotlinx.coroutines.flow.j) r15
            if (r15 == 0) goto L8c
            xs0.k1 r5 = new xs0.k1
            r5.<init>(r7, r3, r6)
            kotlinx.coroutines.flow.h0 r8 = new kotlinx.coroutines.flow.h0
            r8.<init>(r15, r5)
            xs0.l1 r15 = new xs0.l1
            r15.<init>(r7, r6)
            kotlinx.coroutines.flow.m0 r5 = new kotlinx.coroutines.flow.m0
            r5.<init>(r8, r15)
            xs0.m1 r15 = new xs0.m1
            r15.<init>(r7)
            r14.f427418e = r1
            r14.f427417d = r4
            java.lang.Object r15 = r5.a(r15, r14)
            if (r15 != r0) goto L8a
            return r0
        L8a:
            r15 = r2
            goto L8d
        L8c:
            r15 = r6
        L8d:
            if (r15 != 0) goto Lb8
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "recreateWithMusicID return null, musicId:"
            r15.<init>(r0)
            r15.append(r3)
            java.lang.String r15 = r15.toString()
            java.lang.String r0 = "MicroMsg.Template.TemplateControlUIC"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r15, r6)
            as0.f0 r15 = r7.T3()
            r15.dismiss()
            android.app.Activity r15 = r7.getContext()
            r0 = 2131757770(0x7f100aca, float:1.9146485E38)
            java.lang.String r0 = r7.getString(r0)
            tw4.u7.g(r15, r0)
        Lb8:
            return r2
        Lb9:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.n1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
