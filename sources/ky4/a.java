package ky4;

import com.tencent.mm.protobuf.j;
import java.util.LinkedList;
import qn4.c;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f294633e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "msgIdList", "", 3, true, null), j.d(0, "xmlContent", "", 8, false, c.class, null)});
        this.f294633e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public LinkedList k() {
        return super.getLinkedList(this.f294633e + 0);
    }

    public c m() {
        return (c) super.getCustom(this.f294633e + 1);
    }

    public void o(LinkedList linkedList) {
        super.set(this.f294633e + 0, linkedList);
    }

    public void p(c cVar) {
        super.set(this.f294633e + 1, cVar);
    }
}
