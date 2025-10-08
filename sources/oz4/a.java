package oz4;

import com.tencent.mm.protobuf.j;
import qn4.c;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f323542e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, c.class, null), j.e(0, "thumbPath", "", 1, false, null)});
        this.f323542e = iAppendAttrs;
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
        return super.getString(this.f323542e + 1);
    }

    public c k() {
        return (c) super.getCustom(this.f323542e + 0);
    }

    public void m(String str) {
        super.set(this.f323542e + 1, str);
    }

    public void o(c cVar) {
        super.set(this.f323542e + 0, cVar);
    }
}
