package un4;

/* loaded from: classes6.dex */
public class n extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f374434d;

    public n() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "sec-hash", "", 1, false, null)});
        this.f374434d = iAppendAttrs;
        super.set__serialName("passthrough");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    public String k() {
        return super.getString(this.f374434d + 0);
    }

    public void m(String str) {
        super.set(this.f374434d + 0, str);
    }
}
