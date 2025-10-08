package vn4;

import gp3.j;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d */
    public final int f385095d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "masssend_msg_info", "", 8, false, c.class, null), com.tencent.mm.protobuf.j.d(0, "newmsgid_list", "newmsgid", 8, true, d.class, null)});
        this.f385095d = iAppendAttrs;
        super.set__serialName("masssend_newxml");
        super.set__xmlPrefixTag("sysmsg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, new LinkedList()});
    }

    public c k() {
        return (c) super.getCustom(this.f385095d + 0);
    }

    public LinkedList m() {
        return super.getLinkedList(this.f385095d + 1);
    }
}
