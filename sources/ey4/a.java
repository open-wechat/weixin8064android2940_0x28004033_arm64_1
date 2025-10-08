package ey4;

import com.tencent.mm.protobuf.j;
import un4.k;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e */
    public final int f224607e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "imgWidth", "", 2, false, null), j.e(0, "imgHeight", "", 2, false, null), j.e(0, "imgPath", "", 1, false, null), j.d(0, "imgSource", "", 8, false, k.class, null)});
        this.f224607e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, "", null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public int k() {
        return super.getInteger(this.f224607e + 1);
    }

    public String m() {
        return super.getString(this.f224607e + 2);
    }

    public k o() {
        return (k) super.getCustom(this.f224607e + 3);
    }

    public int p() {
        return super.getInteger(this.f224607e + 0);
    }

    public void r(int i16) {
        super.set(this.f224607e + 1, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f224607e + 2, str);
    }

    public void t(k kVar) {
        super.set(this.f224607e + 3, kVar);
    }

    public void u(int i16) {
        super.set(this.f224607e + 0, Integer.valueOf(i16));
    }
}
