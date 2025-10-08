package vy4;

import com.tencent.mm.protobuf.j;
import qn4.c;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f387216e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "favLocalId", "", 3, false, null), j.d(0, "xmlContent", "", 8, false, c.class, null)});
        this.f387216e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public long k() {
        return super.getLong(this.f387216e + 0);
    }

    public c m() {
        return (c) super.getCustom(this.f387216e + 1);
    }

    public void o(long j16) {
        super.set(this.f387216e + 0, Long.valueOf(j16));
    }

    public void p(c cVar) {
        super.set(this.f387216e + 1, cVar);
    }
}
