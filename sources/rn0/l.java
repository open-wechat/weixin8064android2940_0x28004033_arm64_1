package rn0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class l extends h {

    /* renamed from: b */
    public String f347351b;

    /* renamed from: c */
    public String f347352c;

    /* renamed from: d */
    public String f347353d;

    @Override // rn0.h
    public h a() {
        l lVar = new l();
        lVar.f347351b = this.f347351b;
        lVar.f347352c = this.f347352c;
        lVar.f347353d = this.f347353d;
        return lVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q content, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        kotlin.jvm.internal.o.g(content, "content");
        String str2 = this.f347353d;
        if (!(str2 == null || wk5.n0.K(str2))) {
            sb6.append("<platform_signature>");
            sb6.append(x8.p(this.f347353d));
            sb6.append("</platform_signature>");
        }
        String str3 = this.f347351b;
        if (!(str3 == null || wk5.n0.K(str3))) {
            sb6.append("<thumbdatahash>");
            sb6.append(x8.p(this.f347351b));
            sb6.append("</thumbdatahash>");
        }
        String str4 = this.f347352c;
        if (str4 == null || wk5.n0.K(str4)) {
            return;
        }
        sb6.append("<hdalbumthumbfilehash>");
        sb6.append(x8.p(this.f347352c));
        sb6.append("</hdalbumthumbfilehash>");
    }

    @Override // rn0.h
    public void d(Map values, q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        this.f347353d = (String) values.get(".msg.appmsg.platform_signature");
        this.f347351b = (String) values.get(".msg.appmsg.thumbdatahash");
        this.f347352c = (String) values.get(".msg.appmsg.hdalbumthumbfilehash");
    }
}
