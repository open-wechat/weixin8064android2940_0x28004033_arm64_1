package gw2;

import bv4.n0;
import com.tencent.mm.modelimage.n2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.z2;
import dv0.n1;
import dv0.t1;
import kotlin.jvm.internal.o;
import ql1.n;
import qt1.q;
import uv.e0;

/* loaded from: classes7.dex */
public final class e extends ql1.a implements n {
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
            o.f(emojiInfo, "getEmojiInfo(...)");
            n1Var.f216387a = ((tv.c) e0Var).aa(3, str, str2, str3, emojiInfo, t1Var.f216436g, t1Var.f216430a);
        }
        return n1Var;
    }

    @Override // ql1.l
    public boolean o(t1 t1Var) {
        if (d3.T3(null)) {
            return true;
        }
        o.d(t1Var);
        return d3.T3(t1Var.f216431b) || r(t1Var);
    }

    @Override // ql1.a
    public boolean r(t1 params) {
        o.g(params, "params");
        if (!(params instanceof n2)) {
            return false;
        }
        String str = ((n2) params).f66998o;
        String str2 = z2.f184811a;
        return str != null && str.endsWith("gamelifesess");
    }

    @Override // ql1.a
    public int t() {
        return 3;
    }

    @Override // ql1.a
    public String u(String sessionId) {
        o.g(sessionId, "sessionId");
        return ((ow2.e) ((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).da(sessionId)).y0();
    }

    @Override // ql1.a
    public String v(String sessionId) {
        o.g(sessionId, "sessionId");
        return ((ow2.e) ((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).da(sessionId)).E0();
    }
}
