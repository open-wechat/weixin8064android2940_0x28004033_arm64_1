package el3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.r;
import ph5.c0;
import us4.i;
import v55.c1;
import v55.y;
import wk5.n0;
import wq4.ad5;
import zk5.k0;

/* loaded from: classes10.dex */
public final class b extends qb3.a {

    /* renamed from: g */
    public static final a f221989g = new a(null);

    /* renamed from: d */
    public final ad5 f221990d;

    /* renamed from: e */
    public final boolean f221991e;

    /* renamed from: f */
    public final LinkedList f221992f;

    public b(ad5 initItem, boolean z16) {
        o.g(initItem, "initItem");
        this.f221990d = initItem;
        this.f221991e = z16;
        this.f221992f = new LinkedList();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        o.g(scope, "scope");
        o.g(request, "request");
        k0 k0Var = new k0();
        qb3.d dVar = new qb3.d(request);
        dVar.f335204c.addAll(this.f221992f);
        k0Var.g(dVar);
        return new r(k0Var);
    }

    public final ad5 d(String key, ad5 item) {
        o.g(key, "key");
        o.g(item, "item");
        if (o.b(item.f394669d, key)) {
            return item;
        }
        if (item.f394671f != 1) {
            return null;
        }
        LinkedList<ad5> subItemList = item.f394674i;
        o.f(subItemList, "subItemList");
        for (ad5 ad5Var : subItemList) {
            o.d(ad5Var);
            ad5 ad5VarD = d(key, ad5Var);
            if (ad5VarD != null) {
                return ad5VarD;
            }
        }
        return null;
    }

    @Override // qb3.f
    public void onCreate() {
        LinkedList linkedList = this.f221992f;
        linkedList.clear();
        boolean z16 = this.f221991e;
        a aVar = f221989g;
        ad5 ad5Var = this.f221990d;
        int i16 = 0;
        if (z16) {
            String strL = c1.f378898a.l(y.RepairerConfig_Inner_TopKey_String, "");
            m2.j("MicroMsg.Repairer.RepairerDataSource", "favKeyString: ".concat(strL), null);
            int i17 = 0;
            for (Object obj : n0.b0(strL, new String[]{","}, false, 0, 6, null)) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                ad5 ad5VarD = d((String) obj, ad5Var);
                if (ad5VarD != null) {
                    linkedList.add(new ll3.d(i17, 0, ad5VarD, aVar.a(ad5VarD)));
                }
                i17 = i18;
            }
        }
        LinkedList subItemList = ad5Var.f394674i;
        o.f(subItemList, "subItemList");
        for (Object obj2 : subItemList) {
            int i19 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ad5 ad5Var2 = (ad5) obj2;
            o.d(ad5Var2);
            linkedList.add(new ll3.d(i16, 1, ad5Var2, aVar.a(ad5Var2)));
            i16 = i19;
        }
    }
}
