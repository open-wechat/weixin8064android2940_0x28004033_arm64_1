package xn4;

/* loaded from: classes7.dex */
public class h0 extends gp3.j {

    /* renamed from: d */
    public final int f425630d;

    public h0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "recordinfo", "", 8, false, w.class, null)});
        this.f425630d = iAppendAttrs;
        super.set__serialName("RecordXmlDataItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public w k() {
        return (w) super.getCustom(this.f425630d + 0);
    }

    public void m(w wVar) {
        super.set(this.f425630d + 0, wVar);
    }
}
