package ke2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f288912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f288913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f288912e = xVar;
        this.f288913f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f288912e, this.f288913f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws org.json.JSONException {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f288911d
            java.lang.String r2 = r8.f288913f
            r3 = 2
            r4 = 1
            ke2.x r5 = r8.f288912e
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r9)
            goto L39
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L2e
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.f288911d = r4
            r6 = 600(0x258, double:2.964E-321)
            java.lang.Object r9 = kotlinx.coroutines.j1.b(r6, r8)
            if (r9 != r0) goto L2e
            return r0
        L2e:
            k72.r0 r9 = r5.f288930f
            r8.f288911d = r3
            java.lang.Object r9 = r9.e4(r2, r8)
            if (r9 != r0) goto L39
            return r0
        L39:
            wq4.qq1 r9 = (wq4.qq1) r9
            if (r9 == 0) goto L40
            java.util.LinkedList r9 = r9.f408437d
            goto L41
        L40:
            r9 = 0
        L41:
            if (r9 != 0) goto L45
            ph5.p0 r9 = ph5.p0.f327427d
        L45:
            od2.b8 r0 = r5.f288936o
            r0.getClass()
            java.lang.String r1 = "searchKey"
            kotlin.jvm.internal.o.g(r2, r1)
            r0.f318029f = r2
            java.util.List r1 = r0.f318027d
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.clear()
            r1.addAll(r9)
            r0.notifyDataSetChanged()
            com.tencent.mm.plugin.finder.live.widget.bv r0 = r5.f288940s
            if (r0 == 0) goto L66
            r0.b()
        L66:
            com.tencent.mm.plugin.finder.live.widget.bv r0 = r5.f288939r
            if (r0 == 0) goto L7d
            android.content.Context r1 = r5.c()
            r2 = 2131763076(0x7f101f84, float:1.9157247E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r0.c(r9, r1)
        L7d:
            ke2.x.b(r5)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ke2.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
