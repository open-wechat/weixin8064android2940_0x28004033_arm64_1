package dv;

import com.tencent.mm.ui.widget.dialog.r3;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f216183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f216184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f216185f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f216186g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f216187h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r3 r3Var, long j16, LinkedList linkedList, di5.l lVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f216183d = r3Var;
        this.f216184e = j16;
        this.f216185f = linkedList;
        this.f216186g = lVar;
        this.f216187h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f216183d, this.f216184e, this.f216185f, this.f216186g, this.f216187h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.ui.widget.dialog.r3 r10 = r9.f216183d
            if (r10 == 0) goto Lc
            r10.dismiss()
        Lc:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "handleMultiMediaResult finished, total cost: "
            r10.<init>(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r9.f216184e
            long r0 = r0 - r2
            r10.append(r0)
            java.lang.String r0 = "ms, processed "
            r10.append(r0)
            java.util.LinkedList r0 = r9.f216185f
            int r0 = r0.size()
            r10.append(r0)
            java.lang.String r0 = " items"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.BizFlutterSelectPhotoHandler"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r0)
            com.tencent.pigeon.biz.BizImageSelectInfo r10 = new com.tencent.pigeon.biz.BizImageSelectInfo
            java.util.LinkedList r3 = r9.f216185f
            r4 = 0
            r5 = 0
            dv.l r0 = dv.l.f216220a
            r0 = 1
            int r1 = r9.f216187h
            if (r1 == r0) goto L55
            r0 = 2
            if (r1 == r0) goto L52
            r0 = 3
            if (r1 == r0) goto L4f
            goto L55
        L4f:
            r0 = 2
            goto L57
        L52:
            r0 = 1
            goto L57
        L55:
            r0 = 0
        L57:
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r0)
            r7 = 6
            r8 = 0
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            di5.l r0 = r9.f216186g
            r0.invoke(r10)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: dv.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
