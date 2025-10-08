package lb1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class m1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y1 f297225a;

    public m1(y1 y1Var) {
        this.f297225a = y1Var;
    }

    public void b(int i16, boolean z16) {
        y1 y1Var = this.f297225a;
        if (i16 != 1) {
            if (i16 == 2) {
                y1Var.C.invoke();
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                y1Var.D.invoke();
                return;
            }
        }
        y1Var.B.invoke(Boolean.valueOf(y1Var.f297118f.a()));
        l0 l0Var = y1Var.f297325z;
        ArrayList arrayList = l0Var != null ? l0Var.f297215e : null;
        kotlin.jvm.internal.o.d(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PhoneItem phoneItem = (PhoneItem) it.next();
            if (phoneItem.f82310o) {
                y1Var.H.invoke(phoneItem);
                return;
            }
        }
    }
}
