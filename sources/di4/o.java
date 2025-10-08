package di4;

import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes9.dex */
public final class o implements ci4.n {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.e f211763a;

    /* renamed from: b, reason: collision with root package name */
    public final List f211764b;

    /* renamed from: c, reason: collision with root package name */
    public final j f211765c;

    /* renamed from: d, reason: collision with root package name */
    public final ci4.m f211766d;

    public o(fi4.e boxData, List data, j delegate) {
        kotlin.jvm.internal.o.g(boxData, "boxData");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f211763a = boxData;
        this.f211764b = data;
        this.f211765c = delegate;
        this.f211766d = ci4.m.f23927m;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    @Override // ci4.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(androidx.recyclerview.widget.h3 r21) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: di4.o.b(androidx.recyclerview.widget.h3):void");
    }

    @Override // ci4.n
    public ci4.m getType() {
        return this.f211766d;
    }

    @Override // gi4.g
    public String v() {
        StringBuilder sb6 = new StringBuilder();
        fi4.e eVar = this.f211763a;
        sb6.append(((ki4.h) eVar).f290392i);
        sb6.append('-');
        sb6.append(n0.e0(this.f211764b, null, null, null, 0, null, n.f211762d, 31, null));
        sb6.append('-');
        sb6.append(((ki4.h) eVar).f290394k);
        return sb6.toString();
    }

    @Override // gi4.g
    public void w() {
        Iterator it = this.f211764b.iterator();
        while (it.hasNext()) {
            ((ki4.k) ((fi4.f) it.next())).w();
        }
    }
}
