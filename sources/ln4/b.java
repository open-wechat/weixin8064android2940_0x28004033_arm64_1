package ln4;

import gp3.j;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d */
    public final int f298860d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "atUserList", "", 1, true, null)});
        this.f298860d = iAppendAttrs;
        super.set__serialName("DraftOneAtRecord");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f298860d + 0);
    }

    public void m(LinkedList linkedList) {
        super.set(this.f298860d + 0, linkedList);
    }
}
