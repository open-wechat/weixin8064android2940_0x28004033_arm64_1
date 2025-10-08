package un4;

/* loaded from: classes6.dex */
public class c extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f374428d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "cf", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fr", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "inlenlist", "", 1, false, null)});
        this.f374428d = iAppendAttrs;
        super.set__serialName("alnode");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, null});
    }

    public void k(int i16) {
        super.set(this.f374428d + 1, Integer.valueOf(i16));
    }
}
