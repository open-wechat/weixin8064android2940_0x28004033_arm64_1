package un4;

/* loaded from: classes7.dex */
public class t extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f374439d;

    public t() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "publisher-id", "", 1, false, null)});
        this.f374439d = iAppendAttrs;
        super.set__serialName("tmp_node");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    public String k() {
        return super.getString(this.f374439d + 0);
    }

    public void m(String str) {
        super.set(this.f374439d + 0, str);
    }
}
