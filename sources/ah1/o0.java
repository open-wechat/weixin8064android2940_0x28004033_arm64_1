package ah1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(a1 a1Var, long j16) {
        super(1);
        this.f3435d = a1Var;
        this.f3436e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List devices = (List) obj;
        kotlin.jvm.internal.o.g(devices, "devices");
        ArrayList arrayList = new ArrayList();
        Iterator it = devices.iterator();
        while (it.hasNext()) {
            arrayList.add(((ih1.d) it.next()).e());
        }
        com.tencent.wechat.aff.affroam.g0 g0Var = this.f3435d.f3310b;
        if (g0Var != null) {
            g0Var.O(this.f3436e, arrayList);
        }
        return oh5.f0.f319900a;
    }
}
