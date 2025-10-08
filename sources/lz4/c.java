package lz4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class c extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f301576e;

    public c() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, qn4.c.class, null), j.e(0, "thumbPath", "", 1, false, null)});
        this.f301576e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String getThumbPath() {
        return super.getString(this.f301576e + 1);
    }

    public qn4.c k() {
        return (qn4.c) super.getCustom(this.f301576e + 0);
    }

    public void m(String str) {
        super.set(this.f301576e + 1, str);
    }

    public void o(qn4.c cVar) {
        super.set(this.f301576e + 0, cVar);
    }
}
