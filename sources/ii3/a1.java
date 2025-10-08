package ii3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d64;
import wq4.er0;
import wq4.gr0;
import wq4.u54;

/* loaded from: classes12.dex */
public final class a1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f270298a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f270299b;

    public a1(b1 b1Var, boolean z16) {
        this.f270298a = b1Var;
        this.f270299b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        gr0 gr0Var = (gr0) fVar.f66523d;
        boolean z16 = gr0Var.f400206e;
        com.tencent.mm.protobuf.g gVar = gr0Var.f400205d;
        LinkedList items = gr0Var.f400207f;
        kotlin.jvm.internal.o.f(items, "items");
        b1 b1Var = this.f270298a;
        b1Var.getClass();
        StringBuilder sb6 = new StringBuilder("GetListenVideoBgmList callback ");
        sb6.append(i16);
        sb6.append(' ');
        sb6.append(i17);
        sb6.append(", ");
        sb6.append(str);
        sb6.append(", loadFirstPage:");
        boolean z17 = this.f270299b;
        sb6.append(z17);
        m2.j("MicroMsg.NewLifeGetListenVideoBgmListHelper", sb6.toString(), null);
        di5.q qVar = b1Var.f270305e;
        if ((i16 != 0 || i17 != 0) && qVar != null) {
            qVar.invoke(new LinkedList(), Boolean.valueOf(z17), Boolean.valueOf(z16));
        }
        b1Var.f270306f = gVar;
        m2.j("MicroMsg.NewLifeGetListenVideoBgmListHelper", "GetListenVideoBgmList count:" + items.size() + ", has_more:" + z16, null);
        ArrayList arrayList = new ArrayList(ph5.d0.q(items, 10));
        Iterator it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((er0) it.next()).f398432d);
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            d64 d64Var = (d64) it5.next();
            StringBuilder sb7 = new StringBuilder("title:");
            u54 u54Var = d64Var.f397174d;
            sb7.append(u54Var != null ? u54Var.f411345f : null);
            sb7.append("-author:");
            u54 u54Var2 = d64Var.f397174d;
            sb7.append(u54Var2 != null ? u54Var2.f411346g : null);
            sb7.append("-duration:");
            u54 u54Var3 = d64Var.f397174d;
            sb7.append(u54Var3 != null ? Integer.valueOf(u54Var3.f411348i) : null);
            sb7.append("-mir_begin:");
            sb7.append(d64Var.f397178h);
            sb7.append("-mir_end:");
            sb7.append(d64Var.f397179i);
            sb7.append("-listen_id:");
            u54 u54Var4 = d64Var.f397174d;
            sb7.append(u54Var4 != null ? u54Var4.f411343d : null);
            sb7.append("-url:");
            sb7.append(d64Var.f397176f);
            arrayList2.add(sb7.toString());
        }
        arrayList2.toString();
        if (qVar != null) {
            qVar.invoke(items, Boolean.valueOf(z17), Boolean.valueOf(z16));
        }
        return null;
    }
}
