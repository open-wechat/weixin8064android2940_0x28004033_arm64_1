package np3;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public class o extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f313299d;

    public o() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "items", "", 8, true, p.class, null)});
        this.f313299d = iAppendAttrs;
        super.set__serialName("TipsData");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f313299d + 0);
    }
}
