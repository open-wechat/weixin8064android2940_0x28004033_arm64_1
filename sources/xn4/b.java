package xn4;

/* loaded from: classes6.dex */
public class b extends gp3.j {

    /* renamed from: d */
    public final int f425617d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "rich_text_json", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "rich_text_title", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "picture_cut_ratio", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "from_rich_publisher", "", 2, false, null)});
        this.f425617d = iAppendAttrs;
        super.set__serialName("FinderNewLifeDesc");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", Double.valueOf(0.0d), 0});
    }

    public String k() {
        return super.getString(this.f425617d + 1);
    }
}
