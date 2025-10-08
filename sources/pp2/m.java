package pp2;

import java.util.Iterator;
import java.util.Map;
import wq4.ln2;
import wq4.xe5;

/* loaded from: classes4.dex */
public final class m extends rn0.h {

    /* renamed from: b */
    public ln2 f329506b = new ln2();

    @Override // rn0.h
    public rn0.h a() {
        m mVar = new m();
        mVar.f329506b = this.f329506b;
        return mVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        ln2 ln2Var = this.f329506b;
        String str2 = "";
        StringBuilder sb7 = new StringBuilder();
        if (ln2Var != null) {
            try {
                ((nx.l) ((ox.o1) bv4.n0.c(ox.o1.class))).getClass();
                boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ecs_shop_window_escape_query, 0) == 1;
                sb7.append("<finderShopWindowShare>");
                sb7.append("<finderUsername>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(0)));
                sb7.append("</finderUsername>");
                sb7.append("<avatar>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(1)));
                sb7.append("</avatar>");
                sb7.append("<nickname>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(2)));
                sb7.append("</nickname>");
                sb7.append("<commodityInStockCount>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(3)));
                sb7.append("</commodityInStockCount>");
                sb7.append("<appId>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(4)));
                sb7.append("</appId>");
                sb7.append("<path>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(5)));
                sb7.append("</path>");
                sb7.append("<appUsername>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(6)));
                sb7.append("</appUsername>");
                sb7.append("<query>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(z16 ? com.tencent.mm.sdk.platformtools.x8.p(ln2Var.getString(7)) : ln2Var.getString(7)));
                sb7.append("</query>");
                sb7.append("<liteAppId>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(8)));
                sb7.append("</liteAppId>");
                sb7.append("<liteAppPath>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(9)));
                sb7.append("</liteAppPath>");
                sb7.append("<liteAppQuery>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(z16 ? com.tencent.mm.sdk.platformtools.x8.p(ln2Var.getString(10)) : ln2Var.getString(10)));
                sb7.append("</liteAppQuery>");
                sb7.append("<platformTagURL>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(11)));
                sb7.append("</platformTagURL>");
                sb7.append("<saleWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(13)));
                sb7.append("</saleWording>");
                sb7.append("<lastGMsgID>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(15)));
                sb7.append("</lastGMsgID>");
                sb7.append("<profileTypeWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(16)));
                sb7.append("</profileTypeWording>");
                sb7.append("<saleWordingExtra>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(17)));
                sb7.append("</saleWordingExtra>");
                sb7.append("<isWxShop>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(18)));
                sb7.append("</isWxShop>");
                sb7.append("<platformIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(19)));
                sb7.append("</platformIconUrl>");
                sb7.append("<brandIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(20)));
                sb7.append("</brandIconUrl>");
                sb7.append("<description>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(22)));
                sb7.append("</description>");
                sb7.append("<backgroundUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(21)));
                sb7.append("</backgroundUrl>");
                sb7.append("<darkModePlatformIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(23)));
                sb7.append("</darkModePlatformIconUrl>");
                sb7.append("<rIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(24)));
                sb7.append("</rIconUrl>");
                sb7.append("<rIconUrlDarkMode>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(25)));
                sb7.append("</rIconUrlDarkMode>");
                sb7.append("<rWords>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(26)));
                sb7.append("</rWords>");
                sb7.append("<topShopIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(27)));
                sb7.append("</topShopIconUrl>");
                sb7.append("<topShopIconUrlDarkMode>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(28)));
                sb7.append("</topShopIconUrlDarkMode>");
                sb7.append("<simplifyTopShopIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(29)));
                sb7.append("</simplifyTopShopIconUrl>");
                sb7.append("<simplifyTopShopIconUrlDarkmode>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getString(30)));
                sb7.append("</simplifyTopShopIconUrlDarkmode>");
                sb7.append("<topShopIconWidth>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getInteger(31) + ""));
                sb7.append("</topShopIconWidth>");
                sb7.append("<topShopIconHeight>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getInteger(32) + ""));
                sb7.append("</topShopIconHeight>");
                sb7.append("<simplifyTopShopIconWidth>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getInteger(33) + ""));
                sb7.append("</simplifyTopShopIconWidth>");
                sb7.append("<simplifyTopShopIconHeight>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(ln2Var.getInteger(34) + ""));
                sb7.append("</simplifyTopShopIconHeight>");
                if (((xe5) ln2Var.getCustom(12)) != null) {
                    sb7.append("<reputationInfo>");
                    sb7.append("<hasReputationInfo>");
                    sb7.append(((xe5) ln2Var.getCustom(12)).getInteger(0));
                    sb7.append("</hasReputationInfo>");
                    sb7.append("<reputationScore>");
                    sb7.append(((xe5) ln2Var.getCustom(12)).getInteger(1));
                    sb7.append("</reputationScore>");
                    sb7.append("<reputationWording>");
                    String string = ((xe5) ln2Var.getCustom(12)).getString(2);
                    if (string != null) {
                        str2 = string;
                    }
                    sb7.append(str2);
                    sb7.append("</reputationWording>");
                    sb7.append("<reputationTextColor>");
                    sb7.append(((xe5) ln2Var.getCustom(12)).getString(4));
                    sb7.append("</reputationTextColor>");
                    sb7.append("<reputationLevelWording>");
                    sb7.append(((xe5) ln2Var.getCustom(12)).getString(5));
                    sb7.append("</reputationLevelWording>");
                    sb7.append("<reputationBackgroundColor>");
                    sb7.append(((xe5) ln2Var.getCustom(12)).getString(3));
                    sb7.append("</reputationBackgroundColor>");
                    sb7.append("</reputationInfo>");
                }
                if (ln2Var.getList(14) != null) {
                    sb7.append("<productImageURLList>");
                    Iterator it = ln2Var.getList(14).iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        sb7.append("<productImageURL>");
                        sb7.append(com.tencent.mm.sdk.platformtools.da.a(str3));
                        sb7.append("</productImageURL>");
                    }
                    sb7.append("</productImageURLList>");
                }
                sb7.append("</finderShopWindowShare>");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        sb6.append(sb7.toString());
    }

    @Override // rn0.h
    public void d(Map values, rn0.q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        this.f329506b = h4.w(".msg.appmsg", values);
    }

    public final ln2 f() {
        return this.f329506b;
    }
}
