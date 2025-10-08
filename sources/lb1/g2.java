package lb1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f297139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(i2 i2Var) {
        super(1);
        this.f297139d = i2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        PhoneItem it = (PhoneItem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        h0 h0Var = this.f297139d.f297148b;
        if (h0Var != null) {
            b2 b2Var = (b2) h0Var;
            b2Var.f297098f.add(it);
            ArrayList arrayList = b2Var.f297097e;
            arrayList.remove(it);
            i0 i0Var = b2Var.f297096d;
            if (i0Var != null) {
                ((i2) i0Var).a(b2Var.f297099g, arrayList);
            }
        }
        return oh5.f0.f319900a;
    }
}
