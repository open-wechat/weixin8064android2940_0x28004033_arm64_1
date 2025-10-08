package ux4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class d extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f376835e;

    public d() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "xmlContent", "", 1, false, null)});
        this.f376835e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String k() {
        return super.getString(this.f376835e + 0);
    }

    public void m(String str) {
        super.set(this.f376835e + 0, str);
    }
}
