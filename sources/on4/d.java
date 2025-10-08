package on4;

import com.tencent.mm.protobuf.j;
import un4.e;
import un4.v;

/* loaded from: classes7.dex */
public class d extends qn4.a {

    /* renamed from: d */
    public final int f321152d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "img", "", 8, false, a.class, null), j.e(0, "platform_signature", "", 1, false, null), j.e(0, "imgdatahash", "", 1, false, null), j.d(0, "appinfo", "", 8, false, b.class, null), j.d(0, "ImgSourceInfo", "", 8, false, un4.j.class, null), j.d(0, "wxaInfo", "", 8, false, v.class, null), j.d(0, "mpInfo", "", 8, false, e.class, null), j.d(0, "msgoperation", "", 8, false, qn4.d.class, null), j.d(0, "extcommoninfo", "", 8, false, wn4.b.class, null)});
        this.f321152d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new a(), null, null, null, null, null, null, null, null});
    }

    public void A(un4.j jVar) {
        super.set(this.f321152d + 4, jVar);
    }

    public void B(String str) {
        super.set(this.f321152d + 1, str);
    }

    public void C(v vVar) {
        super.set(this.f321152d + 5, vVar);
    }

    public b k() {
        return (b) super.getCustom(this.f321152d + 3);
    }

    public e m() {
        return (e) super.getCustom(this.f321152d + 6);
    }

    public a o() {
        return (a) super.getCustom(this.f321152d + 0);
    }

    public String p() {
        return super.getString(this.f321152d + 2);
    }

    public un4.j r() {
        return (un4.j) super.getCustom(this.f321152d + 4);
    }

    public qn4.d s() {
        return (qn4.d) super.getCustom(this.f321152d + 7);
    }

    public String t() {
        return super.getString(this.f321152d + 1);
    }

    public v u() {
        return (v) super.getCustom(this.f321152d + 5);
    }

    public void w(b bVar) {
        super.set(this.f321152d + 3, bVar);
    }

    public void x(e eVar) {
        super.set(this.f321152d + 6, eVar);
    }

    public void y(wn4.b bVar) {
        super.set(this.f321152d + 8, bVar);
    }

    public void z(String str) {
        super.set(this.f321152d + 2, str);
    }
}
