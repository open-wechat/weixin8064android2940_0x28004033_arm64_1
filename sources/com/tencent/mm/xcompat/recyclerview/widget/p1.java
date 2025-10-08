package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public class p1 extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201230a;

    public p1(RecyclerView recyclerView) {
        this.f201230a = recyclerView;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.w0
    public void a() {
        RecyclerView recyclerView = this.f201230a;
        recyclerView.i(null);
        recyclerView.f201044y1.f201273f = true;
        recyclerView.T(true);
        if (recyclerView.f201016h.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.xcompat.recyclerview.widget.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r6, int r7) {
        /*
            r5 = this;
            com.tencent.mm.xcompat.recyclerview.widget.RecyclerView r0 = r5.f201230a
            r1 = 0
            r0.i(r1)
            com.tencent.mm.xcompat.recyclerview.widget.c r2 = r0.f201016h
            r3 = 1
            if (r7 >= r3) goto Lf
            r2.getClass()
            goto L24
        Lf:
            java.util.ArrayList r4 = r2.f201091b
            com.tencent.mm.xcompat.recyclerview.widget.b r6 = r2.h(r3, r6, r7, r1)
            r4.add(r6)
            int r6 = r2.f201095f
            r6 = r6 | r3
            r2.f201095f = r6
            int r6 = r4.size()
            if (r6 != r3) goto L24
            goto L25
        L24:
            r3 = 0
        L25:
            if (r3 == 0) goto L3e
            boolean r6 = com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.W1
            if (r6 == 0) goto L3b
            boolean r6 = r0.f201045z
            if (r6 == 0) goto L3b
            boolean r6 = r0.f201042y
            if (r6 == 0) goto L3b
            java.lang.Runnable r6 = r0.f201021o
            java.util.WeakHashMap r7 = g4.o1.f235921a
            g4.x0.m(r0, r6)
            goto L3e
        L3b:
            r0.requestLayout()
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.p1.b(int, int):void");
    }
}
