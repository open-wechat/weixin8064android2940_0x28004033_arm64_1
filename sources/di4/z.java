package di4;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki4.k0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class z implements ci4.n {

    /* renamed from: a */
    public final ki4.q f211784a;

    /* renamed from: b */
    public final j f211785b;

    public z(ki4.q data, j delegate) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f211784a = data;
        this.f211785b = delegate;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        d dVar = holder instanceof d ? (d) holder : null;
        if (dVar == null) {
            return;
        }
        Object value = ((oh5.n) dVar.f211745d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setOnClickListener(new x(this));
    }

    @Override // ci4.n
    public ci4.m getType() {
        return ci4.m.f23933s;
    }

    @Override // gi4.g
    public String v() {
        ci4.l lVar = ci4.m.f23922e;
        return "10-".concat(n0.e0(this.f211784a.f290444c, "-", null, null, 0, null, y.f211783d, 30, null));
    }

    @Override // gi4.g
    public void w() {
        ki4.q qVar = this.f211784a;
        if (qVar.f290455n) {
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "reportExpose: skip duplicate sessionId " + qVar.f290442a.f229609a, null);
            return;
        }
        List list = qVar.f290444c;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k0) it.next()).f290429e);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (qVar.f290449h.length() > 0) {
            arrayList3.add(qVar.f290449h);
        }
        arrayList3.addAll(arrayList2);
        qVar.f(ph4.a.f327338e, ph4.b.B, n0.e0(arrayList3, "#", null, null, 0, null, null, 62, null));
    }
}
