package ex4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e */
    public final int f224493e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, rn4.a.class, null), j.e(0, "cardUserName", "", 1, false, null)});
        this.f224493e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, ""});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public rn4.a k() {
        return (rn4.a) super.getCustom(this.f224493e + 0);
    }

    public String m() {
        return super.getString(this.f224493e + 1);
    }

    public void o(rn4.a aVar) {
        super.set(this.f224493e + 0, aVar);
    }

    public void p(String str) {
        super.set(this.f224493e + 1, str);
    }
}
