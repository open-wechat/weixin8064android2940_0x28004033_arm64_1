package pl1;

import com.tencent.mm.modelimage.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import nt0.kc;
import wq4.fp;

/* loaded from: classes7.dex */
public class c extends a {

    /* renamed from: i */
    public final int f328125i;

    /* renamed from: m */
    public final String f328126m;

    /* renamed from: n */
    public final String f328127n;

    /* renamed from: o */
    public final String f328128o;

    /* renamed from: p */
    public final g f328129p;

    static {
        String str = z.f182616a;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(int r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.tencent.mm.modelimage.g r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl1.c.<init>(int, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.modelimage.g):void");
    }

    @Override // pl1.a
    public void L(int i16, int i17, String str, fp resp) {
        o.g(resp, "resp");
        m2.e("Byp.CgiBypSendImage", "[onSendFailed] bizType=" + this.f328125i + " sessionId=" + this.f328126m + " toUsername=" + this.f328128o + " fromUsername=" + this.f328127n + " errCode:" + i17 + " errMsg:" + str, null);
        this.f328129p.f66917u.a(resp.f399271d, kc.e(), i16, i17, "");
    }

    @Override // pl1.a
    public void M(fp resp) {
        o.g(resp, "resp");
        m2.j("Byp.CgiBypSendImage", "[onSendSuccessfully] bizType=" + this.f328125i + " msgSvrId=" + resp.f399271d + "  sessionId=" + this.f328126m + " toUsername=" + this.f328128o + " fromUsername=" + this.f328127n, null);
        this.f328129p.f66917u.a(resp.f399271d, kc.e(), 0, 0, "");
    }
}
