package an4;

import gp3.j;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f4730d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "datalist", "dataitem", 8, true, mn4.a.class, null)});
        this.f4730d = iAppendAttrs;
        super.set__serialName("group_notice_item");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList()});
    }

    @Override // gp3.k
    public boolean isXmlListNeedCountAttr(String tagName, String itemTagName, boolean z16) {
        o.g(tagName, "tagName");
        o.g(itemTagName, "itemTagName");
        if (o.b(tagName, "datalist")) {
            return true;
        }
        return super.isXmlListNeedCountAttr(tagName, itemTagName, z16);
    }

    public LinkedList k() {
        return super.getLinkedList(this.f4730d + 0);
    }
}
