package l94;

import gp3.j;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f296890d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "reddotList", "", 8, true, b.class, null)});
        this.f296890d = iAppendAttrs;
        super.set__serialName("fetchUniformReddotResult");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f296890d + 0);
    }
}
