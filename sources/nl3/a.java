package nl3;

import gp3.j;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f312680d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "field1Custom", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "field2Custom", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "field3Custom", "", 8, true, b.class, null), com.tencent.mm.protobuf.j.a(0, "field4Custom", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "field5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "field6", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "field7", "", 1, true, null), com.tencent.mm.protobuf.j.e(0, "field8", "", 1, true, null), com.tencent.mm.protobuf.j.e(0, "field9", "", 1, true, null), com.tencent.mm.protobuf.j.e(0, "field10", "", 2, true, null), com.tencent.mm.protobuf.j.e(0, "field11", "", 5, true, null), com.tencent.mm.protobuf.j.e(0, "field12", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "field13", "", 7, false, null), com.tencent.mm.protobuf.j.d(0, "field14", "", 8, false, b.class, null), com.tencent.mm.protobuf.j.d(0, "field15", "", 8, false, b.class, null), com.tencent.mm.protobuf.j.d(0, "field16", "", 8, false, b.class, null)});
        this.f312680d = iAppendAttrs;
        super.set__serialName("TestSerialize");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, new LinkedList(), null, null, "", new LinkedList(), null, null, new LinkedList(), new LinkedList(), Double.valueOf(0.1d), Boolean.FALSE, null, new b(), new b()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f312680d + 9);
    }

    public b m() {
        return (b) super.getCustom(this.f312680d + 14);
    }

    public LinkedList o() {
        return super.getLinkedList(this.f312680d + 6);
    }

    public void p(String str) {
        super.set(this.f312680d + 0, str);
    }

    public void r(int i16) {
        super.set(this.f312680d + 1, Integer.valueOf(i16));
    }

    public void s(LinkedList linkedList) {
        super.set(this.f312680d + 2, linkedList);
    }
}
