package pb3;

import androidx.recyclerview.widget.o1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class p0 implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f326472a = new ArrayList();

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        List list = this.f326472a;
        b bVar = new b(c.f326403g);
        bVar.f326392b = i16;
        bVar.f326393c = i17;
        bVar.f326396f = obj;
        ((ArrayList) list).add(bVar);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        List list = this.f326472a;
        b bVar = new b(c.f326400d);
        bVar.f326392b = i16;
        bVar.f326393c = i17;
        ((ArrayList) list).add(bVar);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        List list = this.f326472a;
        b bVar = new b(c.f326401e);
        bVar.f326392b = i16;
        bVar.f326393c = i17;
        ((ArrayList) list).add(bVar);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        List list = this.f326472a;
        b bVar = new b(c.f326402f);
        bVar.f326394d = i16;
        bVar.f326395e = i17;
        ((ArrayList) list).add(bVar);
    }
}
