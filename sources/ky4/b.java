package ky4;

import com.tencent.mm.protobuf.j;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f294634e;

    public b() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "msgIdList", "", 3, true, null), j.e(0, "desc", "", 1, false, null), j.e(0, "picturePaths", "", 1, true, null)});
        this.f294634e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, "", null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String k() {
        return super.getString(this.f294634e + 1);
    }

    public LinkedList m() {
        return super.getLinkedList(this.f294634e + 0);
    }

    public LinkedList o() {
        return super.getLinkedList(this.f294634e + 2);
    }

    public void p(String str) {
        super.set(this.f294634e + 1, str);
    }

    public void r(LinkedList linkedList) {
        super.set(this.f294634e + 0, linkedList);
    }

    public void s(LinkedList linkedList) {
        super.set(this.f294634e + 2, linkedList);
    }
}
