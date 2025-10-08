package tv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.mw5;

/* loaded from: classes4.dex */
public class o implements u {

    /* renamed from: a, reason: collision with root package name */
    public mw5 f367131a = new mw5();

    @Override // tv0.u
    public String a() {
        StringBuilder sb6 = new StringBuilder();
        try {
            if (this.f367131a != null) {
                sb6.append("<EcsInfo>");
                sb6.append("<productId>");
                sb6.append(x8.p(this.f367131a.f405225d));
                sb6.append("</productId>");
                sb6.append("<bizType>");
                sb6.append(this.f367131a.f405226e);
                sb6.append("</bizType>");
                sb6.append("<ecsJumpInfoBase64>");
                sb6.append(x8.p(this.f367131a.f405227f));
                sb6.append("</ecsJumpInfoBase64>");
                sb6.append("<reportData>");
                sb6.append(x8.p(this.f367131a.f405228g));
                sb6.append("</reportData>");
                sb6.append("<showDetailBtn>");
                sb6.append(this.f367131a.f405229h);
                sb6.append("</showDetailBtn>");
                sb6.append("</EcsInfo>");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsMediaEcsInfoObject", "make content error %s", e16.getMessage());
        }
        return sb6.toString();
    }
}
