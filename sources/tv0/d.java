package tv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.xd0;

/* loaded from: classes4.dex */
public class d implements u {

    /* renamed from: a, reason: collision with root package name */
    public xd0 f367119a = new xd0();

    @Override // tv0.u
    public String a() {
        StringBuilder sb6 = new StringBuilder();
        try {
            if (this.f367119a != null) {
                sb6.append("<EcsShareInfo>");
                sb6.append("<title>");
                sb6.append(x8.p(this.f367119a.f414219e));
                sb6.append("</title>");
                sb6.append("<productId>");
                sb6.append(x8.p(this.f367119a.f414220f));
                sb6.append("</productId>");
                sb6.append("<ecsJumpInfoBase64>");
                sb6.append(x8.p(this.f367119a.f414221g));
                sb6.append("</ecsJumpInfoBase64>");
                sb6.append("<type>");
                sb6.append(this.f367119a.f414218d);
                sb6.append("</type>");
                sb6.append("<reportData>");
                sb6.append(x8.p(this.f367119a.f414223i));
                sb6.append("</reportData>");
                sb6.append("</EcsShareInfo>");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsEcsShareInfoObject", "make content error %s", e16.getMessage());
        }
        return sb6.toString();
    }
}
