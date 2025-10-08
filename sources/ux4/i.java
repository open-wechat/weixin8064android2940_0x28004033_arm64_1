package ux4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class i extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public ju0.i f376840e;

    /* renamed from: f, reason: collision with root package name */
    public final int f376841f;

    public i() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, qn4.c.class, null)});
        this.f376841f = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public qn4.c k() {
        return (qn4.c) super.getCustom(this.f376841f + 0);
    }

    public void m(qn4.c cVar) {
        super.set(this.f376841f + 0, cVar);
    }
}
