package w31;

import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.plugin.address.ui.m1;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$AddressNode;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectRequest;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectResponse;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import oh5.f0;
import wk5.n0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c0 f388755d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f388756e;

    /* renamed from: f */
    public final /* synthetic */ l f388757f;

    /* renamed from: g */
    public final /* synthetic */ AddressSelectorContract$SelectRequest f388758g;

    /* renamed from: h */
    public final /* synthetic */ h0 f388759h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(c0 c0Var, di5.l lVar, l lVar2, AddressSelectorContract$SelectRequest addressSelectorContract$SelectRequest, h0 h0Var) {
        super(1);
        this.f388755d = c0Var;
        this.f388756e = lVar;
        this.f388757f = lVar2;
        this.f388758g = addressSelectorContract$SelectRequest;
        this.f388759h = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws NumberFormatException {
        RcptItem rcptItem = (RcptItem) obj;
        kotlin.jvm.internal.o.g(rcptItem, "rcptItem");
        this.f388755d.f292771d = true;
        l lVar = this.f388757f;
        lVar.getClass();
        ArrayList arrayList = new ArrayList();
        String post = rcptItem.f70008f;
        kotlin.jvm.internal.o.f(post, "post");
        AddressSelectorContract$SelectResponse addressSelectorContract$SelectResponse = new AddressSelectorContract$SelectResponse(arrayList, Integer.parseInt(n0.q0(post).toString()));
        do {
            c cVar = this.f388758g.f74296d;
            c cVar2 = c.f388744h;
            String strT = rcptItem.f70007e;
            if (cVar == cVar2) {
                strT = ym5.l.t(strT, 0, 6);
            }
            kotlin.jvm.internal.o.d(strT);
            int i16 = Integer.parseInt(strT);
            String name = rcptItem.f70006d;
            kotlin.jvm.internal.o.f(name, "name");
            addressSelectorContract$SelectResponse.f74299d.add(0, new AddressSelectorContract$AddressNode(name, i16));
            rcptItem = lVar.aa().c(rcptItem.f70010h);
        } while (rcptItem != null);
        this.f388756e.invoke(addressSelectorContract$SelectResponse);
        Object obj2 = this.f388759h.f292782d;
        kotlin.jvm.internal.o.d(obj2);
        ((m1) obj2).dismiss();
        return f0.f319900a;
    }
}
