package mp0;

import android.view.View;
import gq0.i0;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f306098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f306099e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar, a aVar) {
        super(1);
        this.f306098d = nVar;
        this.f306099e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object obj2;
        Object next;
        Object next2;
        View it = (View) obj;
        o.g(it, "it");
        n nVar = this.f306098d;
        dq0.b bVar = nVar.f306118y;
        if (bVar != null) {
            a aVar = this.f306099e;
            aVar.getClass();
            String textStyleID = bVar.f215421b;
            o.g(textStyleID, "textStyleID");
            i0 i0Var = aVar.I;
            i0Var.getClass();
            Iterator it5 = i0Var.f255331t.f347609d.iterator();
            while (true) {
                obj2 = null;
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (o.b(((dq0.d) next).f215428a.f29674b, textStyleID)) {
                    break;
                }
            }
            dq0.d dVar = (dq0.d) next;
            if (dVar != null) {
                nVar.e4().w(dVar, null);
            }
            String fontStyleID = bVar.f215423d;
            o.g(fontStyleID, "fontStyleID");
            i0Var.getClass();
            Iterator it6 = i0Var.f255333v.f347609d.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it6.next();
                if (o.b(((dq0.d) next2).f215428a.f29674b, fontStyleID)) {
                    break;
                }
            }
            dq0.d dVar2 = (dq0.d) next2;
            if (dVar2 != null) {
                nVar.e4().v(dVar2);
            }
            String colorStyleID = bVar.f215422c;
            o.g(colorStyleID, "colorStyleID");
            Iterator it7 = i0Var.f255332u.f347609d.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                Object next3 = it7.next();
                if (o.b(((dq0.d) next3).f215428a.f29674b, colorStyleID)) {
                    obj2 = next3;
                    break;
                }
            }
            dq0.d dVar3 = (dq0.d) obj2;
            if (dVar3 != null) {
                nVar.e4().u(dVar3);
            }
        }
        return Boolean.TRUE;
    }
}
