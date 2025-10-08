package as0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f8884d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f8886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f8887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f8886f = yVar;
        this.f8887g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.f8886f, this.f8887g, continuation);
        sVar.f8885e = obj;
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f8884d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 2
            r4 = 1
            r5 = 0
            as0.y r6 = r13.f8886f
            if (r1 == 0) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r13.f8885e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L88
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            java.lang.Object r1 = r13.f8885e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L60
        L29:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f8885e
            r1 = r14
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            android.app.Activity r14 = r6.getContext()
            java.lang.String r7 = "context"
            kotlin.jvm.internal.o.g(r14, r7)
            d05.z r7 = d05.z.f207384a
            boolean r8 = r14 instanceof androidx.appcompat.app.AppCompatActivity
            if (r8 == 0) goto Lab
            androidx.appcompat.app.AppCompatActivity r14 = (androidx.appcompat.app.AppCompatActivity) r14
            d05.v r14 = r7.a(r14)
            java.lang.Class<os0.l> r7 = os0.l.class
            d05.c r14 = r14.c(r7)
            r7 = r14
            os0.l r7 = (os0.l) r7
            java.lang.String r8 = r13.f8887g
            r9 = 0
            r11 = 2
            r12 = 0
            r13.f8885e = r1
            r13.f8884d = r4
            r10 = r13
            java.lang.Object r14 = os0.l.t2(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L60
            return r0
        L60:
            kotlinx.coroutines.flow.j r14 = (kotlinx.coroutines.flow.j) r14
            if (r14 == 0) goto L8a
            as0.p r4 = new as0.p
            r4.<init>(r6, r5)
            kotlinx.coroutines.flow.h0 r7 = new kotlinx.coroutines.flow.h0
            r7.<init>(r14, r4)
            as0.q r14 = new as0.q
            r14.<init>(r6, r5)
            kotlinx.coroutines.flow.m0 r4 = new kotlinx.coroutines.flow.m0
            r4.<init>(r7, r14)
            as0.r r14 = new as0.r
            r14.<init>(r6)
            r13.f8885e = r1
            r13.f8884d = r3
            java.lang.Object r14 = r4.a(r14, r13)
            if (r14 != r0) goto L88
            return r0
        L88:
            r14 = r2
            goto L8b
        L8a:
            r14 = r5
        L8b:
            if (r14 != 0) goto Laa
            java.lang.String r14 = "MaasBaseUILogicUIC"
            java.lang.String r0 = "recreateWithMusicID return null"
            com.tencent.mm.sdk.platformtools.m2.e(r14, r0, r5)
            as0.f0 r14 = r6.C3()
            r14.dismiss()
            android.app.Activity r14 = r6.getContext()
            r0 = 2131757770(0x7f100aca, float:1.9146485E38)
            java.lang.String r0 = r6.getString(r0)
            tw4.u7.g(r14, r0)
        Laa:
            return r2
        Lab:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: as0.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
