package cz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f206983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f206984e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(LinkedList linkedList, String str) {
        super(1);
        this.f206983d = linkedList;
        this.f206984e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        boolean zA;
        boolean z16;
        e tempDB = (e) obj;
        kotlin.jvm.internal.o.g(tempDB, "tempDB");
        LinkedList shopLabelInfos = this.f206983d;
        kotlin.jvm.internal.o.f(shopLabelInfos, "$shopLabelInfos");
        op.c cVar = null;
        if (!shopLabelInfos.isEmpty()) {
            m2.j("EcsWeShopDB", "insertOrUpdateWeShopItemsWithShopLabels count: " + shopLabelInfos.size(), null);
            zA = tempDB.a(shopLabelInfos, new c(tempDB));
        } else {
            zA = true;
        }
        String shopHistoryNextKey = this.f206984e;
        kotlin.jvm.internal.o.f(shopHistoryNextKey, "$shopHistoryNextKey");
        if (shopHistoryNextKey.length() > 0) {
            f fVar = tempDB.f206923b;
            if (fVar != null) {
                Table table = fVar.f206927a;
                try {
                    cVar = (op.c) table.getFirstObject(op.a.f321239c.eq(1));
                } catch (Exception e16) {
                    m2.n("EcsWeShopExtItemStorage", e16, "getByBizId error: " + e16.getMessage(), new Object[0]);
                }
                if (cVar == null) {
                    try {
                        op.c cVar2 = new op.c();
                        cVar2.f321254a = 1;
                        cVar2.f321255b = shopHistoryNextKey;
                        table.insertObject(cVar2);
                        z16 = true;
                    } catch (Exception e17) {
                        m2.n("EcsWeShopExtItemStorage", e17, "updateShopHistoryNextKey error: " + e17.getMessage(), new Object[0]);
                    }
                } else {
                    try {
                        table.updateValue(shopHistoryNextKey, op.a.f321240d, op.a.f321239c.eq(1));
                        z16 = true;
                    } catch (Exception e18) {
                        m2.n("EcsWeShopExtItemStorage", e18, "updateShopHistoryNextKey error: " + e18.getMessage(), new Object[0]);
                    }
                }
            }
            z16 = false;
        } else {
            z16 = true;
        }
        return Boolean.valueOf(zA && z16);
    }
}
