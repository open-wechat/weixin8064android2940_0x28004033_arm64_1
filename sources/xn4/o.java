package xn4;

/* loaded from: classes7.dex */
public class o extends gp3.j {

    /* renamed from: d */
    public final int f425637d;

    public o() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "objectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "objectNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.CONTENT_TYPE, "", 2, false, null)});
        this.f425637d = iAppendAttrs;
        super.set__serialName("RecordFinderFeedMegaVideoItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0});
    }

    public int k() {
        return super.getInteger(this.f425637d + 2);
    }

    public void m(String str) {
        super.set(this.f425637d + 0, str);
    }

    public void o(String str) {
        super.set(this.f425637d + 1, str);
    }
}
