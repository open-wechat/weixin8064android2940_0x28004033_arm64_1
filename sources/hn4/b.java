package hn4;

import gp3.j;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f263455d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "innertype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "paysubtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "feedesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "transcationid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "transferid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "invalidtime", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "effectivedate", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "total_fee", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fee_type", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pay_memo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "payer_username", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "receiver_username", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "scenetext", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sceneid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "receivertitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sendertitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "receiverdes", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "senderdes", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "templateid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nativeurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "localtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "paymsgid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "imageid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "imageaeskey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "imagelength", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "droptips", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "bubbletype", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "newaa", "", 8, false, a.class, null)});
        this.f263455d = iAppendAttrs;
        super.set__serialName("wcpayinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, null, null, null, 0, 0, 0, "ZAR", "", null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, 0, 0, 0, null});
    }

    public int k() {
        return super.getInteger(this.f263455d + 29);
    }

    public a m() {
        return (a) super.getCustom(this.f263455d + 30);
    }

    public String o() {
        return super.getString(this.f263455d + 24);
    }

    public String p() {
        return super.getString(this.f263455d + 15);
    }

    public String r() {
        return super.getString(this.f263455d + 5);
    }
}
