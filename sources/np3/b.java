package np3;

/* loaded from: classes9.dex */
public class b extends gp3.j {

    /* renamed from: d */
    public final int f313284d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "simplified_chinese", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "traditional_chinese", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "english", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "days", "", 2, false, null)});
        this.f313284d = iAppendAttrs;
        super.set__serialName("enableTips");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", 60});
    }

    public int k() {
        return super.getInteger(this.f313284d + 3);
    }

    public String m() {
        return super.getString(this.f313284d + 2);
    }

    public String o() {
        return super.getString(this.f313284d + 0);
    }

    public String p() {
        return super.getString(this.f313284d + 1);
    }
}
