package wk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public final class d implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f393263d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f393264e;

    /* renamed from: f, reason: collision with root package name */
    public int f393265f;

    /* renamed from: g, reason: collision with root package name */
    public ji5.k f393266g;

    /* renamed from: h, reason: collision with root package name */
    public int f393267h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f393268i;

    public d(e eVar) {
        this.f393268i = eVar;
        int iF = ji5.p.f(eVar.f393270b, 0, eVar.f393269a.length());
        this.f393264e = iF;
        this.f393265f = iF;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r7 = this;
            int r0 = r7.f393265f
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.f393263d = r1
            r0 = 0
            r7.f393266g = r0
            goto L7b
        Lb:
            wk5.e r2 = r7.f393268i
            int r3 = r2.f393271c
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.f393267h
            int r6 = r6 + r5
            r7.f393267h = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f393269a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            ji5.k r0 = new ji5.k
            int r1 = r7.f393264e
            java.lang.CharSequence r2 = r2.f393269a
            int r2 = wk5.n0.E(r2)
            r0.<init>(r1, r2)
            r7.f393266g = r0
            r7.f393265f = r4
            goto L79
        L34:
            di5.p r0 = r2.f393272d
            java.lang.CharSequence r3 = r2.f393269a
            int r6 = r7.f393265f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            oh5.l r0 = (oh5.l) r0
            if (r0 != 0) goto L58
            ji5.k r0 = new ji5.k
            int r1 = r7.f393264e
            java.lang.CharSequence r2 = r2.f393269a
            int r2 = wk5.n0.E(r2)
            r0.<init>(r1, r2)
            r7.f393266g = r0
            r7.f393265f = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.f319907d
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f319908e
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f393264e
            ji5.k r3 = ji5.p.l(r3, r2)
            r7.f393266g = r3
            int r2 = r2 + r0
            r7.f393264e = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.f393265f = r2
        L79:
            r7.f393263d = r5
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wk5.d.b():void");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f393263d == -1) {
            b();
        }
        return this.f393263d == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f393263d == -1) {
            b();
        }
        if (this.f393263d == 0) {
            throw new NoSuchElementException();
        }
        ji5.k kVar = this.f393266g;
        kotlin.jvm.internal.o.e(kVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f393266g = null;
        this.f393263d = -1;
        return kVar;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
