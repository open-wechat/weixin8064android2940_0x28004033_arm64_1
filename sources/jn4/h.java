package jn4;

/* loaded from: classes7.dex */
public class h extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f281530d;

    public h() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "categoryItem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "categoryId", "", 1, false, null)});
        this.f281530d = iAppendAttrs;
        super.set__serialName("tingCategoryItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null, null});
    }

    public int getType() {
        return super.getInteger(this.f281530d + 0);
    }

    public String k() {
        return super.getString(this.f281530d + 2);
    }

    public String m() {
        return super.getString(this.f281530d + 1);
    }

    public void o(String str) {
        super.set(this.f281530d + 2, str);
    }

    public void p(String str) {
        super.set(this.f281530d + 1, str);
    }

    public void r(int i16) {
        super.set(this.f281530d + 0, Integer.valueOf(i16));
    }
}
