package lz4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class b extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f301575e;

    public b() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, qn4.c.class, null), j.e(0, "thumbPath", "", 1, false, null)});
        this.f301575e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public qn4.c k() {
        return (qn4.c) super.getCustom(this.f301575e + 0);
    }

    public void m(String str) {
        super.set(this.f301575e + 1, str);
    }

    public void o(qn4.c cVar) {
        super.set(this.f301575e + 0, cVar);
    }
}
