package p35;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f324109d;

    /* renamed from: e, reason: collision with root package name */
    public int f324110e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f324111f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f324112g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f324112g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f324112g, continuation);
        gVar.f324111f = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f324110e
            r2 = 1
            p35.h r3 = r7.f324112g
            r4 = 0
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r7.f324109d
            p35.h r0 = (p35.h) r0
            java.lang.Object r1 = r7.f324111f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3c
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.f324111f
            kotlinx.coroutines.x0 r8 = (kotlinx.coroutines.x0) r8
            p35.f r1 = new p35.f
            r1.<init>(r3, r4)
            r7.f324111f = r8
            r7.f324109d = r3
            r7.f324110e = r2
            r5 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r8 = kotlinx.coroutines.y3.c(r5, r1, r7)
            if (r8 != r0) goto L3b
            return r0
        L3b:
            r0 = r3
        L3c:
            java.lang.String r8 = (java.lang.String) r8
            r0.f324129x2 = r8
            java.lang.String r8 = r3.f324129x2
            oh5.f0 r0 = oh5.f0.f319900a
            java.lang.String r1 = "MicroMsg.MMImageBottomSheet"
            java.lang.String r2 = "mContext"
            if (r8 == 0) goto L80
            java.lang.String r5 = "setGenImg, genImg got"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r4)
            r3.w(r8)
            com.tencent.mm.ui.widget.button.WeButton r8 = r3.f324126u2
            if (r8 == 0) goto L79
            android.content.Context r5 = r3.f324119n2
            if (r5 == 0) goto L75
            r6 = 2131774168(0x7f104ad8, float:1.9179744E38)
            java.lang.String r5 = r5.getString(r6)
            r8.setText(r5)
            r8 = 0
            r3.f324117l2 = r8
            com.tencent.mm.ui.widget.dialog.r3 r8 = r3.f324130y2
            if (r8 == 0) goto L71
            r8.dismiss()
            r8 = r0
            goto L72
        L71:
            r8 = r4
        L72:
            if (r8 != 0) goto Lac
            goto L80
        L75:
            kotlin.jvm.internal.o.o(r2)
            throw r4
        L79:
            java.lang.String r8 = "switchBtn"
            kotlin.jvm.internal.o.o(r8)
            throw r4
        L80:
            java.lang.String r8 = "setGenImg, genImg failed"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r8, r4)
            com.tencent.mm.ui.widget.dialog.r3 r8 = r3.f324130y2
            if (r8 == 0) goto L8d
            r8.dismiss()
        L8d:
            android.content.Context r8 = r3.f324119n2
            if (r8 == 0) goto Lb1
            int r1 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r1 = new com.tencent.mm.ui.widget.dialog.b4
            r1.<init>(r8)
            if (r8 == 0) goto Lad
            r2 = 2131769329(0x7f1037f1, float:1.916993E38)
            java.lang.String r8 = r8.getString(r2)
            r1.f198353c = r8
            r8 = 2131690861(0x7f0f056d, float:1.9010778E38)
            r1.b(r8)
            r1.c()
        Lac:
            return r0
        Lad:
            kotlin.jvm.internal.o.o(r2)
            throw r4
        Lb1:
            kotlin.jvm.internal.o.o(r2)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p35.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
