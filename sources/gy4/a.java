package gy4;

import com.tencent.mm.protobuf.j;
import qn4.c;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f257058e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, c.class, null)});
        this.f257058e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public c k() {
        return (c) super.getCustom(this.f257058e + 0);
    }

    public void m(c cVar) {
        super.set(this.f257058e + 0, cVar);
    }
}
