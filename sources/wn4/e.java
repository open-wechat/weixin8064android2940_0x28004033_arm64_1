package wn4;

import gp3.j;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class e extends j {

    /* renamed from: d */
    public final int f394026d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "start", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "end", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "startindex", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "endindex", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "quotemd5", "", 1, false, null)});
        this.f394026d = iAppendAttrs;
        super.set__serialName("partialtext");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, 0, 0, null});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public int getEndIndex() {
        return super.getInteger(this.f394026d + 3);
    }

    public String getMd5() {
        return super.getString(this.f394026d + 4);
    }

    public String k() {
        return super.getString(this.f394026d + 1);
    }

    public String m() {
        return super.getString(this.f394026d + 0);
    }

    public int o() {
        return super.getInteger(this.f394026d + 2);
    }

    public void p(String str) {
        super.set(this.f394026d + 1, str);
    }

    @Override // gp3.k
    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        o.g(value, "value");
        o.g(tagName, "tagName");
        o.g(itemTagName, "itemTagName");
        if (o.b(tagName, "start") || o.b(tagName, "end")) {
            return true;
        }
        return super.processXmlValueUseCData(value, tagName, itemTagName, z16);
    }

    public void r(int i16) {
        super.set(this.f394026d + 3, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f394026d + 4, str);
    }

    public void t(String str) {
        super.set(this.f394026d + 0, str);
    }

    public void u(int i16) {
        super.set(this.f394026d + 2, Integer.valueOf(i16));
    }
}
