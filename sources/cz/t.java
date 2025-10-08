package cz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class t {

    /* renamed from: a */
    public final Table f206977a;

    public t(Database db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        op.b bVar = op.b.f321242b;
        db6.createTable("EcsWeShopItem", bVar);
        Table table = db6.getTable("EcsWeShopItem", bVar);
        kotlin.jvm.internal.o.f(table, "getTable(...)");
        this.f206977a = table;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final op.d a(String shopAppId) {
        kotlin.jvm.internal.o.g(shopAppId, "shopAppId");
        try {
            return (op.d) this.f206977a.getFirstObject(b(), op.b.f321244d.eq(shopAppId));
        } catch (Exception e16) {
            m2.n("EcsWeShopItemStorage", e16, "getByShopAppId error: " + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    public final Field[] b() {
        ArrayList arrayList = new ArrayList();
        Field localId = op.b.f321243c;
        kotlin.jvm.internal.o.f(localId, "localId");
        arrayList.add(localId);
        Field shopAppId = op.b.f321244d;
        kotlin.jvm.internal.o.f(shopAppId, "shopAppId");
        arrayList.add(shopAppId);
        Field shopName = op.b.f321245e;
        kotlin.jvm.internal.o.f(shopName, "shopName");
        arrayList.add(shopName);
        Field shopLogoUrl = op.b.f321246f;
        kotlin.jvm.internal.o.f(shopLogoUrl, "shopLogoUrl");
        arrayList.add(shopLogoUrl);
        Field shopRIconLightUrl = op.b.f321247g;
        kotlin.jvm.internal.o.f(shopRIconLightUrl, "shopRIconLightUrl");
        arrayList.add(shopRIconLightUrl);
        Field shopRIconDarkUrl = op.b.f321248h;
        kotlin.jvm.internal.o.f(shopRIconDarkUrl, "shopRIconDarkUrl");
        arrayList.add(shopRIconDarkUrl);
        Field shopStatusValue = op.b.f321249i;
        kotlin.jvm.internal.o.f(shopStatusValue, "shopStatusValue");
        arrayList.add(shopStatusValue);
        Field shopTagTypeValue = op.b.f321250j;
        kotlin.jvm.internal.o.f(shopTagTypeValue, "shopTagTypeValue");
        arrayList.add(shopTagTypeValue);
        Field shopTagModifyTime = op.b.f321251k;
        kotlin.jvm.internal.o.f(shopTagModifyTime, "shopTagModifyTime");
        arrayList.add(shopTagModifyTime);
        Field updateSeq = op.b.f321253m;
        kotlin.jvm.internal.o.f(updateSeq, "updateSeq");
        arrayList.add(updateSeq);
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    public final Field[] c() {
        ArrayList arrayList = new ArrayList();
        Field shopName = op.b.f321245e;
        kotlin.jvm.internal.o.f(shopName, "shopName");
        arrayList.add(shopName);
        Field shopLogoUrl = op.b.f321246f;
        kotlin.jvm.internal.o.f(shopLogoUrl, "shopLogoUrl");
        arrayList.add(shopLogoUrl);
        Field shopRIconLightUrl = op.b.f321247g;
        kotlin.jvm.internal.o.f(shopRIconLightUrl, "shopRIconLightUrl");
        arrayList.add(shopRIconLightUrl);
        Field shopRIconDarkUrl = op.b.f321248h;
        kotlin.jvm.internal.o.f(shopRIconDarkUrl, "shopRIconDarkUrl");
        arrayList.add(shopRIconDarkUrl);
        Field shopStatusValue = op.b.f321249i;
        kotlin.jvm.internal.o.f(shopStatusValue, "shopStatusValue");
        arrayList.add(shopStatusValue);
        Field shopTagTypeValue = op.b.f321250j;
        kotlin.jvm.internal.o.f(shopTagTypeValue, "shopTagTypeValue");
        arrayList.add(shopTagTypeValue);
        Field shopTagModifyTime = op.b.f321251k;
        kotlin.jvm.internal.o.f(shopTagModifyTime, "shopTagModifyTime");
        arrayList.add(shopTagModifyTime);
        Field updateSeq = op.b.f321253m;
        kotlin.jvm.internal.o.f(updateSeq, "updateSeq");
        arrayList.add(updateSeq);
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    public final boolean d(op.d item) {
        kotlin.jvm.internal.o.g(item, "item");
        try {
            this.f206977a.updateObject((Table) item, (Field<Table>[]) c(), op.b.f321243c.eq(item.f321256a));
            return true;
        } catch (Exception e16) {
            m2.n("EcsWeShopItemStorage", e16, "update error: " + e16.getMessage(), new Object[0]);
            return false;
        }
    }
}
