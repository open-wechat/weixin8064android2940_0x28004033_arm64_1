package fn4;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import ym4.j;

/* loaded from: classes7.dex */
public class d extends j {

    /* renamed from: e */
    public final int f232241e;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, WxaLiteAppInfo.KEY_PAGE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "minVersion", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "srcId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.SOURCE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isGameShareCard", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isTransparent", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "hideIcon", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "forbidForward", "", 7, false, null)});
        this.f232241e = iAppendAttrs;
        super.set__serialName("liteappmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Boolean bool = Boolean.FALSE;
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, bool, bool, bool});
    }

    public void A(String str) {
        super.set(this.f232241e + 0, str);
    }

    public void B(String str) {
        super.set(this.f232241e + 1, str);
    }

    public void C(String str) {
        super.set(this.f232241e + 4, str);
    }

    public void D(String str) {
        super.set(this.f232241e + 3, str);
    }

    public void E(boolean z16) {
        super.set(this.f232241e + 6, Boolean.valueOf(z16));
    }

    public boolean k() {
        return super.getBoolean(this.f232241e + 8);
    }

    public boolean m() {
        return super.getBoolean(this.f232241e + 7);
    }

    public String o() {
        return super.getString(this.f232241e + 2);
    }

    public String p() {
        return super.getString(this.f232241e + 0);
    }

    public String r() {
        return super.getString(this.f232241e + 1);
    }

    public String s() {
        return super.getString(this.f232241e + 4);
    }

    public String t() {
        return super.getString(this.f232241e + 3);
    }

    public boolean u() {
        return super.getBoolean(this.f232241e + 6);
    }

    public void w(boolean z16) {
        super.set(this.f232241e + 8, Boolean.valueOf(z16));
    }

    public void x(String str) {
        super.set(this.f232241e + 5, str);
    }

    public void y(boolean z16) {
        super.set(this.f232241e + 7, Boolean.valueOf(z16));
    }

    public void z(String str) {
        super.set(this.f232241e + 2, str);
    }
}
