package cn4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a extends gp3.j {

    /* renamed from: d */
    public final int f25506d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "subtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "wishmessage", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "gifttitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "takemethod", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "giftmsgid", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "jumpinfo", "", 8, false, d.class, null), com.tencent.mm.protobuf.j.d(0, "gifts", "gift", 8, true, b.class, null), com.tencent.mm.protobuf.j.e(0, "appmsg_sign", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "disable_receive", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "giftsourcename", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "giftcover", "", 8, false, c.class, null), com.tencent.mm.protobuf.j.e(0, "giftLabels", "item", 2, true, null), com.tencent.mm.protobuf.j.e(0, "gifttitletemplate", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "recvusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ellipsisindex", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromproductset", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "skuinfos", "skuinfo", 8, true, j.class, null), com.tencent.mm.protobuf.j.e(0, "drawtimewording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lotterymethod", "", 2, false, null)});
        this.f25506d = iAppendAttrs;
        super.set__serialName("ecsgift");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", 0, "", null, new LinkedList(), "", 0, "", null, new LinkedList(), "", "", 0, 0, new LinkedList(), "", 0});
    }

    public d A() {
        return (d) super.getCustom(this.f25506d + 5);
    }

    public int B() {
        return super.getInteger(this.f25506d + 18);
    }

    public String C() {
        return super.getString(this.f25506d + 13);
    }

    public LinkedList D() {
        return super.getLinkedList(this.f25506d + 16);
    }

    public int E() {
        return super.getInteger(this.f25506d + 3);
    }

    public String G() {
        return super.getString(this.f25506d + 1);
    }

    public int getSubType() {
        return super.getInteger(this.f25506d + 0);
    }

    public String k() {
        return super.getString(this.f25506d + 7);
    }

    public int m() {
        return super.getInteger(this.f25506d + 8);
    }

    public String o() {
        return super.getString(this.f25506d + 17);
    }

    public int p() {
        return super.getInteger(this.f25506d + 14);
    }

    public int r() {
        return super.getInteger(this.f25506d + 15);
    }

    public c s() {
        return (c) super.getCustom(this.f25506d + 10);
    }

    public LinkedList t() {
        return super.getLinkedList(this.f25506d + 11);
    }

    public LinkedList u() {
        return super.getLinkedList(this.f25506d + 6);
    }

    public String w() {
        return super.getString(this.f25506d + 4);
    }

    public String x() {
        return super.getString(this.f25506d + 9);
    }

    public String y() {
        return super.getString(this.f25506d + 2);
    }

    public String z() {
        return super.getString(this.f25506d + 12);
    }
}
