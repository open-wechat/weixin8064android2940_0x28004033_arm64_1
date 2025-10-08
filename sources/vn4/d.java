package vn4;

import gl.d4;
import gp3.j;

/* loaded from: classes6.dex */
public class d extends j {

    /* renamed from: d */
    public final int f385097d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "receiver", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_ID, "", 1, false, null)});
        this.f385097d = iAppendAttrs;
        super.set__serialName("newmsgid");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    public String k() {
        return super.getString(this.f385097d + 1);
    }

    public String m() {
        return super.getString(this.f385097d + 0);
    }
}
