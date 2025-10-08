package bx4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e */
    public final int f18624e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "md5", "", 1, false, null), j.e(0, "xmlContent", "", 1, false, null)});
        this.f18624e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String k() {
        return super.getString(this.f18624e + 0);
    }

    public String m() {
        return super.getString(this.f18624e + 1);
    }

    public void o(String str) {
        super.set(this.f18624e + 0, str);
    }

    public void p(String str) {
        super.set(this.f18624e + 1, str);
    }
}
