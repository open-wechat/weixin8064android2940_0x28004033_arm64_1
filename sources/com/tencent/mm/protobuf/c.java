package com.tencent.mm.protobuf;

import di5.p;
import java.util.LinkedList;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f181693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LinkedList linkedList) {
        super(2);
        this.f181693d = linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            java.lang.String r0 = "k"
            kotlin.jvm.internal.o.g(r7, r0)
            java.util.LinkedList r0 = r6.f181693d
            java.util.Iterator r1 = r0.iterator()
            r2 = 0
            r3 = r2
        Ld:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L36
            java.lang.Object r4 = r1.next()
            com.tencent.mm.protobuf.e r4 = (com.tencent.mm.protobuf.e) r4
            java.lang.Object r5 = r4.getOrDefault(r2)
            boolean r5 = kotlin.jvm.internal.o.b(r5, r7)
            if (r5 == 0) goto L2f
            r5 = 1
            java.lang.Object r4 = r4.getOrDefault(r5)
            boolean r4 = kotlin.jvm.internal.o.b(r4, r8)
            if (r4 == 0) goto L2f
            goto L30
        L2f:
            r5 = r2
        L30:
            if (r5 == 0) goto L33
            goto L37
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            r3 = -1
        L37:
            r0.remove(r3)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.protobuf.c.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
