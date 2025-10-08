package dz2;

import gp3.j;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f217565d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "reddotList", "", 8, true, c.class, null)});
        this.f217565d = iAppendAttrs;
        super.set__serialName("WebSearchFetchUniformReddotListResult");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new LinkedList()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f217565d + 0);
    }
}
