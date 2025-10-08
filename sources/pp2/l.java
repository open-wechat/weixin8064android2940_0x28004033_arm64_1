package pp2;

import android.util.Base64;
import java.util.Iterator;
import java.util.Map;
import wq4.vi2;
import wq4.zs5;

/* loaded from: classes4.dex */
public final class l extends rn0.h {

    /* renamed from: b */
    public vi2 f329499b = new vi2();

    @Override // rn0.h
    public rn0.h a() {
        l lVar = new l();
        lVar.f329499b = this.f329499b;
        return lVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        vi2 vi2Var = this.f329499b;
        StringBuilder sb7 = new StringBuilder();
        if (vi2Var != null) {
            try {
                sb7.append("<finderLiveProductShare>");
                sb7.append("<finderLiveID>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(0)));
                sb7.append("</finderLiveID>");
                sb7.append("<finderUsername>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(1)));
                sb7.append("</finderUsername>");
                sb7.append("<finderObjectID>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(2)));
                sb7.append("</finderObjectID>");
                sb7.append("<finderNonceID>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(3)));
                sb7.append("</finderNonceID>");
                sb7.append("<liveStatus>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(4)));
                sb7.append("</liveStatus>");
                sb7.append("<appId>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(5)));
                sb7.append("</appId>");
                sb7.append("<pagePath>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(6)));
                sb7.append("</pagePath>");
                sb7.append("<productId>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(7)));
                sb7.append("</productId>");
                sb7.append("<coverUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(8)));
                sb7.append("</coverUrl>");
                sb7.append("<productTitle>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(9)));
                sb7.append("</productTitle>");
                sb7.append("<marketPrice>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(Integer.toString(vi2Var.getInteger(10))));
                sb7.append("</marketPrice>");
                sb7.append("<sellingPrice>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(Integer.toString(vi2Var.getInteger(11))));
                sb7.append("</sellingPrice>");
                sb7.append("<platformHeadImg>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(12)));
                sb7.append("</platformHeadImg>");
                sb7.append("<platformName>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(13)));
                sb7.append("</platformName>");
                sb7.append("<shopWindowId>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(14)));
                sb7.append("</shopWindowId>");
                sb7.append("<flashSalePrice>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(Integer.toString(vi2Var.getInteger(15))));
                sb7.append("</flashSalePrice>");
                sb7.append("<flashSaleEndTime>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(Long.toString(vi2Var.getLong(16))));
                sb7.append("</flashSaleEndTime>");
                sb7.append("<ecSource>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(17)));
                sb7.append("</ecSource>");
                sb7.append("<sellingPriceWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(18)));
                sb7.append("</sellingPriceWording>");
                sb7.append("<platformIconURL>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(19)));
                sb7.append("</platformIconURL>");
                sb7.append("<firstProductTagURL>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(20)));
                sb7.append("</firstProductTagURL>");
                sb7.append("<firstProductTagAspectRatioString>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(Float.toString(vi2Var.getFloat(21))));
                sb7.append("</firstProductTagAspectRatioString>");
                sb7.append("<secondProductTagURL>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(22)));
                sb7.append("</secondProductTagURL>");
                sb7.append("<secondProductTagAspectRatioString>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(Float.toString(vi2Var.getFloat(23))));
                sb7.append("</secondProductTagAspectRatioString>");
                sb7.append("<firstGuaranteeWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(24)));
                sb7.append("</firstGuaranteeWording>");
                sb7.append("<secondGuaranteeWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(25)));
                sb7.append("</secondGuaranteeWording>");
                sb7.append("<thirdGuaranteeWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(26)));
                sb7.append("</thirdGuaranteeWording>");
                sb7.append("<isPriceBeginShow>");
                sb7.append(vi2Var.getBoolean(27));
                sb7.append("</isPriceBeginShow>");
                sb7.append("<lastGMsgID>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(28)));
                sb7.append("</lastGMsgID>");
                sb7.append("<promoterKey>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(30)));
                sb7.append("</promoterKey>");
                sb7.append("<discountWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(29)));
                sb7.append("</discountWording>");
                sb7.append("<priceSuffixDescription>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(32)));
                sb7.append("</priceSuffixDescription>");
                sb7.append("<productCardKey>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(33)));
                sb7.append("</productCardKey>");
                sb7.append("<isWxShop>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(34)));
                sb7.append("</isWxShop>");
                sb7.append("<brandIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(35)));
                sb7.append("</brandIconUrl>");
                sb7.append("<rIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(36)));
                sb7.append("</rIconUrl>");
                sb7.append("<rIconUrlDarkMode>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(37)));
                sb7.append("</rIconUrlDarkMode>");
                sb7.append("<topShopIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(38)));
                sb7.append("</topShopIconUrl>");
                sb7.append("<topShopIconUrlDarkMode>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(39)));
                sb7.append("</topShopIconUrlDarkMode>");
                sb7.append("<simplifyTopShopIconUrl>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(40)));
                sb7.append("</simplifyTopShopIconUrl>");
                sb7.append("<simplifyTopShopIconUrlDarkmode>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(41)));
                sb7.append("</simplifyTopShopIconUrlDarkmode>");
                sb7.append("<topShopIconWidth>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getInteger(42) + ""));
                sb7.append("</topShopIconWidth>");
                sb7.append("<topShopIconHeight>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getInteger(43) + ""));
                sb7.append("</topShopIconHeight>");
                sb7.append("<simplifyTopShopIconWidth>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getInteger(44) + ""));
                sb7.append("</simplifyTopShopIconWidth>");
                sb7.append("<simplifyTopShopIconHeight>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getInteger(45) + ""));
                sb7.append("</simplifyTopShopIconHeight>");
                sb7.append("<maskPriceWording>");
                sb7.append(com.tencent.mm.sdk.platformtools.da.a(vi2Var.getString(46)));
                sb7.append("</maskPriceWording>");
                if (vi2Var.getList(31) != null) {
                    sb7.append("<showBoxItemStringList>");
                    Iterator it = vi2Var.getList(31).iterator();
                    while (it.hasNext()) {
                        String str2 = new String(Base64.encode(((zs5) it.next()).toByteArray(), 2));
                        sb7.append("<showBoxItemString>");
                        sb7.append(com.tencent.mm.sdk.platformtools.da.a(str2));
                        sb7.append("</showBoxItemString>");
                    }
                    sb7.append("</showBoxItemStringList>");
                }
                sb7.append("</finderLiveProductShare>");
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
        this.f329499b = h4.v(".msg.appmsg", values);
    }
}
