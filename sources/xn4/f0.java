package xn4;

/* loaded from: classes7.dex */
public class f0 extends gp3.j {

    /* renamed from: d */
    public final int f425626d;

    public f0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "listenItem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "listenId", "", 1, false, null)});
        this.f425626d = iAppendAttrs;
        super.set__serialName("RecordTingListenItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", ""});
    }

    public String k() {
        return super.getString(this.f425626d + 1);
    }

    public int m() {
        return super.getInteger(this.f425626d + 0);
    }

    public void o(String str) {
        super.set(this.f425626d + 2, str);
    }

    public void p(String str) {
        super.set(this.f425626d + 1, str);
    }

    public void r(int i16) {
        super.set(this.f425626d + 0, Integer.valueOf(i16));
    }
}
