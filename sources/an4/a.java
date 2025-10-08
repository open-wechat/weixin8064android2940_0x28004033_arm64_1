package an4;

import ym4.i;
import ym4.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: e, reason: collision with root package name */
    public final int f4729e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "appattach", "", 8, false, i.class, null), com.tencent.mm.protobuf.j.e(0, "recorditem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "announcement", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "textannouncement", "", 1, false, null)});
        this.f4729e = iAppendAttrs;
        super.set__serialName("appmsg");
        super.set__xmlPrefixTag("msg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, "", "", ""});
    }

    public String k() {
        return super.getString(this.f4729e + 2);
    }

    public i m() {
        return (i) super.getCustom(this.f4729e + 0);
    }

    public String o() {
        return super.getString(this.f4729e + 1);
    }

    public String p() {
        return super.getString(this.f4729e + 3);
    }
}
