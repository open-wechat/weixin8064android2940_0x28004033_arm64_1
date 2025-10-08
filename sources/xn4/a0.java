package xn4;

/* loaded from: classes7.dex */
public class a0 extends gp3.j {

    /* renamed from: d */
    public final int f425616d;

    public a0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "noteauthor", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "noteeditor", "", 1, false, null)});
        this.f425616d = iAppendAttrs;
        super.set__serialName("RecordNoteInfoItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", ""});
    }

    public void k(String str) {
        super.set(this.f425616d + 0, str);
    }

    public void m(String str) {
        super.set(this.f425616d + 1, str);
    }
}
