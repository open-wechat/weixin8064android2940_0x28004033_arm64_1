package ao4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class d extends qn4.a {

    /* renamed from: d */
    public final int f8313d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "videomsg", "", 8, false, c.class, null), j.d(0, "extcommoninfo", "", 8, false, wn4.b.class, null), j.d(0, "msgoperation", "", 8, false, qn4.d.class, null)});
        this.f8313d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new c(), null, null});
    }

    public qn4.d k() {
        return (qn4.d) super.getCustom(this.f8313d + 2);
    }

    public c m() {
        return (c) super.getCustom(this.f8313d + 0);
    }

    public void o(wn4.b bVar) {
        super.set(this.f8313d + 1, bVar);
    }
}
