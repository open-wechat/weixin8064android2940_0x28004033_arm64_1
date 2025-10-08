package dn4;

/* loaded from: classes7.dex */
public class c extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215090d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "finderLiveID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderObjectID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderNonceID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liveStatus", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pagePath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productTitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "marketPrice", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "sellingPrice", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "platformHeadImg", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "platformName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "shopWindowId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "flashSalePrice", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "flashSaleEndTime", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "ecSource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sellingPriceWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "platformIconURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "firstProductTagURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "firstProductTagAspectRatioString", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "secondProductTagURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "secondProductTagAspectRatioString", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "firstGuaranteeWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "secondGuaranteeWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thirdGuaranteeWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isPriceBeginShow", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "lastGMsgID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "promoterKey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "discountWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "priceSuffixDescription", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productCardKey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isWxShop", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "brandIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "showBoxItemStringList", "", 1, false, null)});
        this.f215090d = iAppendAttrs;
        super.set__serialName("finderLiveProductShare");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, 0, 0, null, null, null, null, fValueOf, null, fValueOf, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null});
    }

    public String k() {
        return super.getString(this.f215090d + 9);
    }
}
