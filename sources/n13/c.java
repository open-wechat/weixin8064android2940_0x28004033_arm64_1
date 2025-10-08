package n13;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.fq4;
import wq4.gq4;
import wq4.yf5;

/* loaded from: classes4.dex */
public class c extends b {
    public c(String str, String str2, byte[] bArr) {
        fq4 fq4Var = new fq4();
        fq4Var.f399298d = str;
        fq4Var.f399299e = str2;
        fq4Var.f399300f = com.tencent.mm.protobuf.g.b(bArr);
        this.f308199b = fq4Var;
    }

    @Override // n13.b
    public yf5 b() {
        return new gq4();
    }

    @Override // n13.b
    public int c() {
        return 2701;
    }

    @Override // n13.b
    public String d() {
        return "/cgi-bin/mmbiz-bin/wxahb/openwxaapphb";
    }

    @Override // n13.b
    public void e() {
        m2.j("MicroMsg.CgiOpenWxaHB", "CgiOpenWxaHB.onCgiEnd ", null);
    }

    @Override // n13.b
    public void f() {
        m2.j("MicroMsg.CgiOpenWxaHB", "CgiOpenWxaHB.onCgiStart ", null);
    }
}
