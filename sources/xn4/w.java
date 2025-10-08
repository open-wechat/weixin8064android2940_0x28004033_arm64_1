package xn4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class w extends pn4.b {

    /* renamed from: e, reason: collision with root package name */
    public final int f425645e;

    public w() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "noteinfo", "", 8, false, a0.class, null), com.tencent.mm.protobuf.j.d(0, "datalist", "dataitem", 8, true, h.class, null), com.tencent.mm.protobuf.j.e(0, "favusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "favcreatetime", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "edittime", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "editusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isChatRoom", "", 2, false, null)});
        this.f425645e = iAppendAttrs;
        super.set__serialName("recordinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, new LinkedList(), "", "", 0L, "", 0});
    }

    @Override // gp3.k
    public boolean isXmlListNeedCountAttr(String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (kotlin.jvm.internal.o.b(tagName, "datalist")) {
            return true;
        }
        return super.isXmlListNeedCountAttr(tagName, itemTagName, z16);
    }

    public LinkedList k() {
        return super.getLinkedList(this.f425645e + 1);
    }

    public void m(int i16) {
        super.set(this.f425645e + 6, Integer.valueOf(i16));
    }

    public void o(long j16) {
        super.set(this.f425645e + 4, Long.valueOf(j16));
    }

    public void p(String str) {
        super.set(this.f425645e + 5, str);
    }

    public void r(String str) {
        super.set(this.f425645e + 3, str);
    }

    public void s(a0 a0Var) {
        super.set(this.f425645e + 0, a0Var);
    }
}
