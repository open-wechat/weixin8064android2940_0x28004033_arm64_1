package un4;

/* loaded from: classes7.dex */
public class p extends gp3.j {

    /* renamed from: d */
    public final int f374437d;

    public p() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "code_content", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "src_type", "", 2, false, null)});
        this.f374437d = iAppendAttrs;
        super.set__serialName("code_info");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0});
    }

    public String k() {
        return super.getString(this.f374437d + 0);
    }

    public int m() {
        return super.getInteger(this.f374437d + 1);
    }

    public void o(String str) {
        super.set(this.f374437d + 0, str);
    }

    public void p(int i16) {
        super.set(this.f374437d + 1, Integer.valueOf(i16));
    }

    @Override // gp3.k
    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (kotlin.jvm.internal.o.b(tagName, "code_content")) {
            return true;
        }
        return super.processXmlValueUseCData(value, tagName, itemTagName, z16);
    }
}
