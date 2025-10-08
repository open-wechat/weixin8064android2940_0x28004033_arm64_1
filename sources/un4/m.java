package un4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f374433d;

    public m() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "emojilist", "emojiitem", 8, true, f.class, null)});
        this.f374433d = iAppendAttrs;
        super.set__serialName("mediaeditcontent");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f374433d + 0);
    }

    public void m(LinkedList linkedList) {
        super.set(this.f374433d + 0, linkedList);
    }
}
