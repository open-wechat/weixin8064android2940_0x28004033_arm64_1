package bk5;

import fj5.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.h0;
import wi5.f1;

/* loaded from: classes14.dex */
public final class a implements g {

    /* renamed from: b */
    public final List f16866b;

    public a(List inner) {
        o.g(inner, "inner");
        this.f16866b = inner;
    }

    public void a(l context_receiver_0, ti5.g thisDescriptor, List result) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        o.g(result, "result");
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            ((a) ((g) it.next())).a(context_receiver_0, thisDescriptor, result);
        }
    }

    public void b(l context_receiver_0, ti5.g thisDescriptor, sj5.g name, Collection result) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        o.g(name, "name");
        o.g(result, "result");
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            ((a) ((g) it.next())).b(context_receiver_0, thisDescriptor, name, result);
        }
    }

    public void c(l context_receiver_0, ti5.g thisDescriptor, sj5.g name, List result) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        o.g(name, "name");
        o.g(result, "result");
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            ((a) ((g) it.next())).c(context_receiver_0, thisDescriptor, name, result);
        }
    }

    public void d(l context_receiver_0, ti5.g thisDescriptor, sj5.g name, Collection result) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        o.g(name, "name");
        o.g(result, "result");
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            ((a) ((g) it.next())).d(context_receiver_0, thisDescriptor, name, result);
        }
    }

    public List e(l context_receiver_0, ti5.g thisDescriptor) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            h0.u(arrayList, ((a) ((g) it.next())).e(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    public List f(l context_receiver_0, ti5.g thisDescriptor) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            h0.u(arrayList, ((a) ((g) it.next())).f(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    public List g(l context_receiver_0, ti5.g thisDescriptor) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            h0.u(arrayList, ((a) ((g) it.next())).g(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    public f1 h(l context_receiver_0, ti5.g thisDescriptor, f1 propertyDescriptor) {
        o.g(context_receiver_0, "$context_receiver_0");
        o.g(thisDescriptor, "thisDescriptor");
        o.g(propertyDescriptor, "propertyDescriptor");
        Iterator it = this.f16866b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((a) ((g) it.next())).h(context_receiver_0, thisDescriptor, propertyDescriptor);
        }
        return propertyDescriptor;
    }
}
