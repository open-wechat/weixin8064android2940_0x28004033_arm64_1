package h32;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import g32.d3;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f258735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f258736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f258737f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s2 f258738g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(d3 d3Var, int i16, List list, s2 s2Var) {
        super(0);
        this.f258735d = d3Var;
        this.f258736e = i16;
        this.f258737f = list;
        this.f258738g = s2Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("tabType=");
        sb6.append(this.f258735d.f235402d);
        sb6.append(" pullType=");
        sb6.append(this.f258736e);
        sb6.append(" valid=");
        sb6.append(this.f258737f.size());
        sb6.append(" raw=");
        s2 s2Var = this.f258738g;
        sb6.append(s2Var.getList(1).size());
        sb6.append(' ');
        StringBuilder sb7 = new StringBuilder("invalidFeed=");
        LinkedList list = s2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            kotlin.jvm.internal.o.d((FinderObject) obj);
            if (!j42.i0.x(r6)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(ah0.v.t(finderObject.getId()));
            sb8.append('#');
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            sb8.append(objectDesc != null ? Integer.valueOf(objectDesc.getMediaType()) : null);
            arrayList2.add(sb8.toString());
        }
        sb7.append(arrayList2);
        sb6.append(wk5.i0.t(sb7.toString(), ",", ";", false, 4, null));
        return sb6.toString();
    }
}
