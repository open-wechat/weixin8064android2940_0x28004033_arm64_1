package o35;

import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.h3;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class h extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f316393a;

    public h(o oVar) {
        this.f316393a = oVar;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o oVar = this.f316393a;
        o.a(oVar);
        Collection collectionValues = oVar.f316406d.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oVar.f316406d.a((h3) it.next(), "onChanged");
        }
        oVar.f316406d.clear();
        o.b(this.f316393a, true, "onChanged", 0L, 4, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o oVar = this.f316393a;
        o.a(oVar);
        int i18 = i16 + i17;
        for (int i19 = i16; i19 < i18; i19++) {
            h3 h3Var = (h3) oVar.f316406d.remove(Integer.valueOf(i19));
            oVar.f316406d.a(h3Var, "onItemRangeChanged(" + i16 + '-' + i17 + ')');
        }
        o.b(this.f316393a, true, "onItemRangeChanged(" + i16 + '-' + i17 + ')', 0L, 4, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o oVar = this.f316393a;
        o.a(oVar);
        Collection collectionValues = oVar.f316406d.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oVar.f316406d.a((h3) it.next(), "onItemRangeInserted");
        }
        oVar.f316406d.clear();
        o.b(this.f316393a, true, "onItemRangeInserted(" + i16 + '-' + i17 + ')', 0L, 4, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o oVar = this.f316393a;
        o.a(oVar);
        Collection collectionValues = oVar.f316406d.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oVar.f316406d.a((h3) it.next(), "onItemRangeMoved");
        }
        oVar.f316406d.clear();
        o.b(this.f316393a, true, "onItemRangeMoved(" + i16 + '-' + i17 + '-' + i18 + ')', 0L, 4, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o oVar = this.f316393a;
        o.a(oVar);
        Collection collectionValues = oVar.f316406d.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oVar.f316406d.a((h3) it.next(), "onItemRangeRemoved");
        }
        oVar.f316406d.clear();
        o.b(this.f316393a, true, "onItemRangeRemoved(" + i16 + '-' + i17 + ')', 0L, 4, null);
    }
}
