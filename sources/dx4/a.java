package dx4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f216988e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "imgPath", "", 1, false, null), j.d(0, "xmlContent", "", 8, false, bn4.b.class, null)});
        this.f216988e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public bn4.b k() {
        return (bn4.b) super.getCustom(this.f216988e + 1);
    }

    public String m() {
        return super.getString(this.f216988e + 0);
    }

    public void o(bn4.b bVar) {
        super.set(this.f216988e + 1, bVar);
    }

    public void p(String str) {
        super.set(this.f216988e + 0, str);
    }
}
