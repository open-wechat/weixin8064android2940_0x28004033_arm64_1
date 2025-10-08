package bn3;

import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$AddressNode;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectResponse;
import gj4.y2;
import java.util.ArrayList;
import java.util.HashMap;
import oh5.f0;
import ph5.n0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f17142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f17143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f17144f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(HashMap map, gj4.j jVar, y2 y2Var) {
        super(1);
        this.f17142d = map;
        this.f17143e = jVar;
        this.f17144f = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String strValueOf;
        AddressSelectorContract$SelectResponse response = (AddressSelectorContract$SelectResponse) obj;
        kotlin.jvm.internal.o.g(response, "response");
        n0.e0(response.f74299d, ",", null, null, 0, null, q.f17141d, 30, null);
        HashMap map = this.f17142d;
        map.put("retCode", 0);
        ArrayList arrayList = response.f74299d;
        AddressSelectorContract$AddressNode addressSelectorContract$AddressNode = (AddressSelectorContract$AddressNode) n0.Y(arrayList, 0);
        if (addressSelectorContract$AddressNode == null || (str = addressSelectorContract$AddressNode.f74294d) == null) {
            str = "";
        }
        map.put("province", str);
        AddressSelectorContract$AddressNode addressSelectorContract$AddressNode2 = (AddressSelectorContract$AddressNode) n0.Y(arrayList, 1);
        if (addressSelectorContract$AddressNode2 == null || (str2 = addressSelectorContract$AddressNode2.f74294d) == null) {
            str2 = "";
        }
        map.put("city", str2);
        AddressSelectorContract$AddressNode addressSelectorContract$AddressNode3 = (AddressSelectorContract$AddressNode) n0.Y(arrayList, 2);
        if (addressSelectorContract$AddressNode3 == null || (str3 = addressSelectorContract$AddressNode3.f74294d) == null) {
            str3 = "";
        }
        map.put("district", str3);
        AddressSelectorContract$AddressNode addressSelectorContract$AddressNode4 = (AddressSelectorContract$AddressNode) n0.Y(arrayList, 3);
        if (addressSelectorContract$AddressNode4 == null || (str4 = addressSelectorContract$AddressNode4.f74294d) == null) {
            str4 = "";
        }
        map.put("street", str4);
        int size = arrayList.size() - 1;
        while (true) {
            if (-1 >= size) {
                strValueOf = null;
                break;
            }
            AddressSelectorContract$AddressNode addressSelectorContract$AddressNode5 = (AddressSelectorContract$AddressNode) n0.Y(arrayList, size);
            if (addressSelectorContract$AddressNode5 != null) {
                strValueOf = String.valueOf(addressSelectorContract$AddressNode5.f74295e);
                break;
            }
            size--;
        }
        map.put("nationalCode", strValueOf != null ? strValueOf : "");
        this.f17143e.f247399d.c(this.f17144f.f247558c, "showAddressPickerView:ok", map);
        return f0.f319900a;
    }
}
