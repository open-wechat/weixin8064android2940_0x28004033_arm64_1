package c83;

import android.util.Size;
import kotlin.coroutines.Continuation;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes13.dex */
public final class d implements w73.c {

    /* renamed from: a, reason: collision with root package name */
    public final g f20848a = h.a(a.f20842d);

    /* renamed from: b, reason: collision with root package name */
    public final g f20849b = h.a(b.f20843d);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w73.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof c83.c
            if (r0 == 0) goto L13
            r0 = r6
            c83.c r0 = (c83.c) r0
            int r1 = r0.f20847g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20847g = r1
            goto L18
        L13:
            c83.c r0 = new c83.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f20845e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f20847g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.f20844d
            c83.d r0 = (c83.d) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f20844d = r5
            r0.f20847g = r4
            if (r3 != r1) goto L3f
            return r1
        L3f:
            r0 = r5
        L40:
            oh5.g r6 = r0.f20848a
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            rm0.c r6 = (rm0.c) r6
            r6.n()
            oh5.g r6 = r0.f20849b
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            rm0.e r6 = (rm0.e) r6
            r6.n()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c83.d.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // w73.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object c(e eVar, Continuation continuation) {
        boolean z16 = eVar.f20853d;
        Size size = eVar.f20851b;
        e83.g gVar = eVar.f20850a;
        int i16 = eVar.f20852c;
        if (z16) {
            rm0.c cVar = (rm0.c) ((n) this.f20848a).getValue();
            cVar.H = i16;
            cVar.w(gVar.f219764a, gVar.f219765b);
            cVar.f346946p = gVar.f219767d;
            cVar.u(size.getWidth(), size.getHeight());
            cVar.s(gVar.f219766c);
            cVar.o();
        } else {
            rm0.e eVar2 = (rm0.e) ((n) this.f20849b).getValue();
            eVar2.H = i16;
            eVar2.w(gVar.f219764a, gVar.f219765b);
            eVar2.f346946p = gVar.f219767d;
            eVar2.u(size.getWidth(), size.getHeight());
            eVar2.s(gVar.f219766c);
            eVar2.o();
        }
        return new f();
    }
}
