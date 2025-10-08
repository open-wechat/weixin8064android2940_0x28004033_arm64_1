package iy4;

import com.tencent.mm.protobuf.j;
import tn4.b;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f275152e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, b.class, null)});
        this.f275152e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public b k() {
        return (b) super.getCustom(this.f275152e + 0);
    }

    public void m(b bVar) {
        super.set(this.f275152e + 0, bVar);
    }
}
