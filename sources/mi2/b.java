package mi2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.tc0;
import wq4.uc0;

/* loaded from: classes10.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f305464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f305465e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, com.tencent.mm.modelbase.f fVar2) {
        super(0);
        this.f305464d = fVar;
        this.f305465e = fVar2;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList<uc0> list;
        LinkedList list2;
        f fVar = this.f305464d;
        fVar.f305476g = null;
        ArrayList arrayList = fVar.f305477h;
        int size = arrayList.size();
        com.tencent.mm.modelbase.f fVar2 = this.f305465e;
        int i16 = fVar2.f66520a;
        if (i16 == 0 && fVar2.f66521b == 0) {
            Iterator it = arrayList.iterator();
            int size2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    size2 = -1;
                    break;
                }
                if (o.b(((a) it.next()).f305446d.getString(11), fVar.f305472c)) {
                    break;
                }
                size2++;
            }
            if (size2 < 0) {
                size2 = arrayList.size();
            }
            arrayList.subList(size2, arrayList.size()).clear();
            StringBuilder sb6 = new StringBuilder("updateOrderId, from:");
            sb6.append(fVar.f305472c);
            sb6.append(", to:");
            String string = ((tc0) fVar2.f66523d).getString(4);
            if (string == null) {
                string = "";
            }
            sb6.append(string);
            String string2 = sb6.toString();
            String str = fVar.f305475f;
            m2.j(str, string2, null);
            StringBuilder sb7 = new StringBuilder("result size:");
            tc0 tc0Var = (tc0) fVar2.f66523d;
            sb7.append((tc0Var == null || (list2 = tc0Var.getList(1)) == null) ? null : Integer.valueOf(list2.size()));
            m2.j(str, sb7.toString(), null);
            String string3 = ((tc0) fVar2.f66523d).getString(4);
            if (string3 == null) {
                string3 = "";
            }
            fVar.f305472c = string3;
            tc0 tc0Var2 = (tc0) fVar2.f66523d;
            if (tc0Var2 != null && (list = tc0Var2.getList(1)) != null) {
                for (uc0 uc0Var : list) {
                    if (uc0Var != null) {
                        String string4 = uc0Var.getString(10);
                        if (string4 == null) {
                            string4 = "";
                        }
                        arrayList.add(new a(uc0Var, string4));
                    }
                }
            }
            fVar.f305474e.v(Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b), fVar2.f66523d, Integer.valueOf(size), Integer.valueOf(arrayList.size()));
        } else {
            fVar.f305474e.v(Integer.valueOf(i16), Integer.valueOf(fVar2.f66521b), fVar2.f66523d, Integer.valueOf(size), Integer.valueOf(size));
        }
        return f0.f319900a;
    }
}
