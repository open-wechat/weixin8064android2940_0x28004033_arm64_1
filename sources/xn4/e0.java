package xn4;

/* loaded from: classes7.dex */
public class e0 extends gp3.j {

    /* renamed from: d */
    public final int f425624d;

    public e0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "categoryItem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "categoryId", "", 1, false, null)});
        this.f425624d = iAppendAttrs;
        super.set__serialName("RecordTingCategoryItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", ""});
    }

    public String k() {
        return super.getString(this.f425624d + 1);
    }

    public void m(String str) {
        super.set(this.f425624d + 2, str);
    }

    public void o(String str) {
        super.set(this.f425624d + 1, str);
    }

    public void p(int i16) {
        super.set(this.f425624d + 0, Integer.valueOf(i16));
    }
}
