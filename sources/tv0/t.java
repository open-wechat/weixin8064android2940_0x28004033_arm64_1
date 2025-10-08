package tv0;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.jx5;

/* loaded from: classes4.dex */
public class t implements u {

    /* renamed from: a, reason: collision with root package name */
    public jx5 f367135a = new jx5();

    @Override // tv0.u
    public String a() {
        SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsScanCodeInfoObject");
        StringBuilder sb6 = new StringBuilder();
        try {
            if (this.f367135a != null) {
                sb6.append("<code_info>");
                sb6.append("<code_content>");
                sb6.append(rn0.q.g(this.f367135a.f402740d));
                sb6.append("</code_content>");
                sb6.append("<src_type>");
                sb6.append(this.f367135a.f402741e);
                sb6.append("</src_type>");
                sb6.append("</code_info>");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsScanCodeInfoObject", e16, "makeContent exception", new Object[0]);
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsScanCodeInfoObject");
        return string;
    }
}
