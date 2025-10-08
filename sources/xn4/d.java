package xn4;

/* loaded from: classes7.dex */
public class d extends gp3.j {

    /* renamed from: d */
    public final int f425621d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "createTime", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "desc", "", 8, false, b.class, null)});
        this.f425621d = iAppendAttrs;
        super.set__serialName("NewLifeShareExtInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null});
    }

    public b k() {
        return (b) super.getCustom(this.f425621d + 1);
    }

    public void m(int i16) {
        super.set(this.f425621d + 0, Integer.valueOf(i16));
    }

    public void o(b bVar) {
        super.set(this.f425621d + 1, bVar);
    }
}
