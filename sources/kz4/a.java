package kz4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f294772e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "textContent", "", 1, false, null)});
        this.f294772e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public String k() {
        return super.getString(this.f294772e + 0);
    }

    public void m(String str) {
        super.set(this.f294772e + 0, str);
    }
}
