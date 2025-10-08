package wj1;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.z2;
import dv0.n1;
import dv0.t1;
import nt0.g9;
import qt1.q;
import rj1.z0;
import uv.e0;

/* loaded from: classes7.dex */
public final class a extends ql1.a implements ql1.n {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ql1.a, ql1.l
    public n1 b(t1 t1Var) {
        n1 n1Var = new n1();
        if (t1Var instanceof q) {
            String str = t1Var.f216431b;
            t1Var.f216431b = v(str);
            t1Var.f216432c = u(str);
            e0 e0Var = (e0) n0.c(e0.class);
            String str2 = t1Var.f216432c;
            String str3 = t1Var.f216431b;
            EmojiInfo emojiInfo = ((nt1.a) ((q) t1Var)).f314577o;
            kotlin.jvm.internal.o.f(emojiInfo, "getEmojiInfo(...)");
            n1Var.f216387a = ((tv.c) e0Var).aa(16, str, str2, str3, emojiInfo, t1Var.f216436g, t1Var.f216430a);
        }
        return n1Var;
    }

    @Override // ql1.l
    public boolean o(t1 t1Var) {
        kotlin.jvm.internal.o.d(t1Var);
        return d3.D3(t1Var.f216431b) || r(t1Var);
    }

    @Override // ql1.a
    public boolean r(t1 params) {
        kotlin.jvm.internal.o.g(params, "params");
        if (!(params instanceof n2)) {
            return false;
        }
        String str = ((n2) params).f66998o;
        String str2 = z2.f184811a;
        return str != null && str.endsWith("bizfansmsg");
    }

    @Override // ql1.a
    public int t() {
        return 16;
    }

    @Override // ql1.a
    public String u(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        String str = z0.ga().x0(sessionId).field_senderUserName;
        return str == null ? "" : str;
    }

    @Override // ql1.a
    public String v(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return z0.ga().G0(sessionId);
    }

    @Override // ql1.a
    public void w(String str, int i16, int i17, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        String strJ = null;
        m2.j("BizFans.BizFansCreateSendMsgInterceptor", "biz fans cgi callback, errCode: " + i17 + ", errMsg: " + str2, null);
        if (i17 == 0) {
            return;
        }
        switch (i17) {
            case 1001:
                strJ = a3.j(R.string.n4k);
                break;
            case 1002:
                strJ = a3.j(R.string.n4m);
                break;
            case 1003:
                strJ = a3.j(R.string.n4h);
                break;
            case 1004:
                strJ = a3.j(R.string.n4i);
                break;
            case 1005:
                strJ = a3.j(R.string.n4g);
                break;
            case 1006:
                strJ = a3.j(R.string.n4j);
                break;
            case 1007:
                strJ = a3.j(R.string.n4d);
                break;
            case 1008:
                strJ = a3.j(R.string.n4e);
                break;
            case 1009:
                strJ = a3.j(R.string.n4f);
                break;
            case 1010:
                strJ = a3.j(R.string.n4l);
                break;
        }
        if (strJ == null || strJ.length() == 0) {
            return;
        }
        i8 i8Var = new i8();
        i8Var.h1(g9.o(str));
        i8Var.G1(str);
        i8Var.g1(strJ);
        i8Var.setType(10000);
        i8Var.C1(6);
        i8Var.p1(2);
        g9.x(i8Var);
    }
}
