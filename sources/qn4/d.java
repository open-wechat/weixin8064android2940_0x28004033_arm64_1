package qn4;

import gp3.j;

/* loaded from: classes6.dex */
public class d extends j {

    /* renamed from: d */
    public final int f338300d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "expinfo", "", 8, false, sn4.a.class, null), com.tencent.mm.protobuf.j.d(0, "imagemsg", "", 8, false, f.class, null), com.tencent.mm.protobuf.j.d(0, "sightmsg", "", 8, false, g.class, null), com.tencent.mm.protobuf.j.d(0, "appMsg", "", 8, false, e.class, null)});
        this.f338300d = iAppendAttrs;
        super.set__serialName("msgoperation");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null});
    }

    public e k() {
        return (e) super.getCustom(this.f338300d + 3);
    }

    public sn4.a m() {
        return (sn4.a) super.getCustom(this.f338300d + 0);
    }

    public f o() {
        return (f) super.getCustom(this.f338300d + 1);
    }
}
