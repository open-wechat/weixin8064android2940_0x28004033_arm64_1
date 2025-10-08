package g73;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class d extends f {

    /* renamed from: e, reason: collision with root package name */
    public final int f236585e;

    public d() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "imgPath", "", 1, false, null)});
        this.f236585e = iAppendAttrs;
        super.set__serialName("simpleappmsginfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    public String k() {
        return super.getString(this.f236585e + 0);
    }

    public void m(String str) {
        super.set(this.f236585e + 0, str);
    }
}
