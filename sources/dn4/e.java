package dn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes6.dex */
public class e extends gp3.j {
    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "appID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "orderID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "priceWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "stateWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productImageURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "products", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productsCount", "", 2, false, null)});
        super.set__serialName("finderOrder");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, null, 0});
    }
}
