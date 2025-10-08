package p62;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f325112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f325113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(t21.h hVar, b3 b3Var) {
        super(0);
        this.f325112d = hVar;
        this.f325113e = b3Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        b3 b3Var;
        int i16;
        b2 b2Var;
        tb2.e eVar;
        ArrayList arrayList;
        tb2.e eVar2;
        ArrayList arrayList2;
        t21.c cVar;
        t21.h hVar = this.f325112d;
        if (hVar != null && hVar.f360317a != null && (i16 = (b3Var = this.f325113e).C) != b3Var.f324639o) {
            if (i16 != b3Var.f324638n) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434040g, this.f325113e.a());
            }
            b2 b2Var2 = this.f325113e.f324634g;
            Object obj = null;
            if (b2Var2 != null && (eVar2 = ((k2) b2Var2).f324877d) != null && (arrayList2 = ((h62.i) eVar2.a(h62.i.class)).f259274g) != null) {
                t21.h hVar2 = this.f325112d;
                synchronized (arrayList2) {
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        t21.h hVar3 = ((o2) next).f325008a;
                        String str = (hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i;
                        t21.c cVar2 = hVar2.f360317a;
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str, cVar2 != null ? cVar2.f360311i : null)) {
                            obj = next;
                            break;
                        }
                    }
                }
                obj = (o2) obj;
            }
            b3 b3Var2 = this.f325113e;
            b3Var2.e(b3Var2.f324638n);
            if (obj == null && (b2Var = this.f325113e.f324634g) != null && (eVar = ((k2) b2Var).f324877d) != null && (arrayList = ((h62.i) eVar.a(h62.i.class)).f259274g) != null) {
                t21.h hVar4 = this.f325112d;
                b3 b3Var3 = this.f325113e;
                arrayList.add(new o2(hVar4));
                if (arrayList.size() > 0) {
                    b3Var3.B.notifyItemInserted(arrayList.size() - 1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
