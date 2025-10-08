package np3;

/* loaded from: classes9.dex */
public class a extends gp3.j {

    /* renamed from: d */
    public final int f313283d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "packet_name", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "client_version", "", 1, false, null)});
        this.f313283d = iAppendAttrs;
        super.set__serialName("check_type");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", ""});
    }

    public String k() {
        return super.getString(this.f313283d + 0);
    }
}
