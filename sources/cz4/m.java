package cz4;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f207185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f207186f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z zVar, View view, Continuation continuation) {
        super(2, continuation);
        this.f207185e = zVar;
        this.f207186f = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f207185e, this.f207186f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f207184d
            r2 = 2
            r3 = 0
            r4 = 1
            cz4.z r5 = r9.f207185e
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r10)
            goto Laa
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L42
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Class<vj.a8> r10 = vj.a8.class
            bv4.m r10 = bv4.n0.c(r10)
            vj.a8 r10 = (vj.a8) r10
            java.lang.String r1 = r5.f207292f
            dz0.ua r10 = (dz0.ua) r10
            r10.aa(r1)
            r9.f207184d = r4
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293216c
            cz4.o r1 = new cz4.o
            r1.<init>(r5, r4, r3)
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r1, r9)
            if (r10 != r0) goto L42
            return r0
        L42:
            oh5.l r10 = (oh5.l) r10
            java.lang.Object r1 = r10.f319907d
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r10 = r10.f319908e
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            r5.I3()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "get result >> "
            r6.<init>(r7)
            int r7 = r1.size()
            r6.append(r7)
            java.lang.String r7 = ", "
            r6.append(r7)
            int r7 = r10.size()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "MicroMsg.FTSMultiImageUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r3)
            yx4.b r6 = yx4.b.f440276a
            java.lang.String r7 = r5.f207292f
            r6.a(r7)
            java.lang.String r7 = ""
            yx4.b.f440278c = r7
            androidx.appcompat.app.AppCompatActivity r7 = r5.getActivity()
            androidx.appcompat.app.AppCompatActivity r8 = r5.getActivity()
            int r8 = com.tencent.mm.ui.nk.c(r8)
            int r7 = is4.a.c(r7, r8)
            yx4.b.f440279d = r7
            java.lang.String r7 = r5.f207292f
            java.lang.String r8 = "<set-?>"
            kotlin.jvm.internal.o.g(r7, r8)
            yo.o.f438024b = r7
            yo.p.f438033b = r6
            r9.f207184d = r2
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293216c
            com.tencent.mm.storage.u7 r6 = new com.tencent.mm.storage.u7
            r6.<init>(r1, r10, r3)
            java.lang.Object r10 = kotlinx.coroutines.l.g(r2, r6, r9)
            if (r10 != r0) goto Laa
            return r0
        Laa:
            com.tencent.mm.ui.widget.dialog.r3 r10 = r5.f207294h
            if (r10 == 0) goto Lb5
            boolean r10 = r10.isShowing()
            if (r10 != r4) goto Lb5
            goto Lb6
        Lb5:
            r4 = 0
        Lb6:
            if (r4 == 0) goto Lc6
            com.tencent.mm.ui.widget.dialog.r3 r10 = r5.f207294h
            if (r10 == 0) goto Lbf
            r10.dismiss()
        Lbf:
            r5.f207294h = r3
            android.view.View r10 = r9.f207186f
            r5.J3(r10)
        Lc6:
            yo.n r10 = yo.o.f438025c
            if (r10 == 0) goto Ld1
            androidx.appcompat.app.AppCompatActivity r0 = r5.getActivity()
            r10.a(r0)
        Ld1:
            z65.n0 r10 = r5.D3()
            java.lang.String r0 = "access$getImageDataQueryModel(...)"
            kotlin.jvm.internal.o.f(r10, r0)
            java.lang.String r0 = r5.f207293g
            java.util.List r1 = z65.n0.E
            r10.C3(r0, r3)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
