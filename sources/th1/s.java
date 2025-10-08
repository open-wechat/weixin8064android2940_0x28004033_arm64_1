package th1;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f364530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f364531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f364532f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WeakReference weakReference, z zVar, int i16) {
        super(0);
        this.f364530d = weakReference;
        this.f364531e = zVar;
        this.f364532f = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r7 = this;
            java.lang.ref.WeakReference r0 = r7.f364530d
            java.lang.Object r0 = r0.get()
            th1.v r0 = (th1.v) r0
            if (r0 == 0) goto L85
            th1.z r1 = r7.f364531e
            java.lang.String r1 = r1.f364565a
            java.lang.String r2 = "username"
            kotlin.jvm.internal.o.g(r1, r2)
            r2 = 0
            int r3 = r7.f364532f
            java.lang.String r4 = "adapter"
            if (r3 < 0) goto L4f
            th1.y r5 = r0.f364475f
            if (r5 == 0) goto L4b
            java.util.List r5 = r5.f364559d
            int r5 = r5.size()
            if (r3 >= r5) goto L4f
            th1.y r5 = r0.f364475f
            if (r5 == 0) goto L47
            java.util.List r5 = r5.f364559d
            java.lang.Object r5 = r5.get(r3)
            th1.z r5 = (th1.z) r5
            java.lang.String r5 = r5.f364565a
            boolean r5 = kotlin.jvm.internal.o.b(r5, r1)
            if (r5 == 0) goto L4f
            th1.y r0 = r0.f364475f
            if (r0 == 0) goto L43
            r0.notifyItemChanged(r3)
            goto L85
        L43:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L47:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L4b:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L4f:
            th1.y r3 = r0.f364475f
            if (r3 == 0) goto L81
            java.util.List r3 = r3.f364559d
            java.util.Iterator r3 = r3.iterator()
            r5 = 0
        L5a:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L72
            java.lang.Object r6 = r3.next()
            th1.z r6 = (th1.z) r6
            java.lang.String r6 = r6.f364565a
            boolean r6 = kotlin.jvm.internal.o.b(r6, r1)
            if (r6 == 0) goto L6f
            goto L73
        L6f:
            int r5 = r5 + 1
            goto L5a
        L72:
            r5 = -1
        L73:
            if (r5 < 0) goto L85
            th1.y r0 = r0.f364475f
            if (r0 == 0) goto L7d
            r0.notifyItemChanged(r5)
            goto L85
        L7d:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L81:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L85:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: th1.s.invoke():java.lang.Object");
    }
}
