package qn4;

import gp3.j;

/* loaded from: classes6.dex */
public class f extends j {

    /* renamed from: d */
    public final int f338302d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "downloadcontroltype", "", 2, false, null)});
        this.f338302d = iAppendAttrs;
        super.set__serialName("imagemsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0});
    }

    public int k() {
        return super.getInteger(this.f338302d + 0);
    }
}
