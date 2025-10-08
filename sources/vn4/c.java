package vn4;

import gp3.j;

/* loaded from: classes6.dex */
public class c extends j {

    /* renamed from: d */
    public final int f385096d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "newmsgid", "", 1, false, null)});
        this.f385096d = iAppendAttrs;
        super.set__serialName("masssend_msg_info");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public String k() {
        return super.getString(this.f385096d + 0);
    }
}
