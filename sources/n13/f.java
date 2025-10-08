package n13;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.gf5;
import wq4.hf5;
import wq4.yf5;

/* loaded from: classes4.dex */
public class f extends b {
    public f(gf5 gf5Var) {
        this.f308199b = gf5Var;
    }

    @Override // n13.b
    public yf5 b() {
        return new hf5();
    }

    @Override // n13.b
    public int c() {
        return 2857;
    }

    @Override // n13.b
    public String d() {
        return "/cgi-bin/mmbiz-bin/wxahb/requestwxaapphb";
    }

    @Override // n13.b
    public void e() {
        m2.j("MicroMsg.CgiRequestWxaHB", "CgiRequestWxaHB.onCgiEnd ", null);
    }

    @Override // n13.b
    public void f() {
        m2.j("MicroMsg.CgiRequestWxaHB", "CgiRequestWxaHB.onCgiStart ", null);
    }
}
