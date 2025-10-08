package f64;

/* loaded from: classes6.dex */
public class a extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f226102d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "new_msg", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "same_friend", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "show_attractive_reddot", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "self_status", "", 1, false, null)});
        this.f226102d = iAppendAttrs;
        super.set__serialName("ActionResult");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, ""});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public void k(int i16) {
        super.set(this.f226102d + 0, Integer.valueOf(i16));
    }

    public void m(int i16) {
        super.set(this.f226102d + 1, Integer.valueOf(i16));
    }

    public void o(String str) {
        super.set(this.f226102d + 3, str);
    }

    public void p(int i16) {
        super.set(this.f226102d + 2, Integer.valueOf(i16));
    }
}
