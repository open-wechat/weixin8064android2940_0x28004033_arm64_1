package x44;

import b54.i0;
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
import s44.y0;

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
            String str2 = t1Var.f216432c;
            String str3 = t1Var.f216431b;
            EmojiInfo emojiInfo = ((nt1.a) ((q) t1Var)).f314577o;
            o.f(emojiInfo, "getEmojiInfo(...)");
            n1Var.f216387a = new pl1.b(4, str, str2, str3, emojiInfo, t1Var.f216436g, t1Var.f216430a);
        }
        return n1Var;
    }

    @Override // ql1.l
    public boolean o(t1 t1Var) {
        o.d(t1Var);
        return d3.x4(t1Var.f216431b) || r(t1Var);
    }

    @Override // ql1.a
    public boolean r(t1 params) {
        o.g(params, "params");
        if (!(params instanceof n2)) {
            return false;
        }
        String str = ((n2) params).f66998o;
        String str2 = z2.f184811a;
        return str != null && str.endsWith("statussquaremsg");
    }

    @Override // ql1.a
    public int t() {
        return 4;
    }

    @Override // ql1.a
    public String u(String sessionId) {
        o.g(sessionId, "sessionId");
        ((i0) ((y0) n0.c(y0.class))).getClass();
        String strA = tf1.a.a();
        o.f(strA, "username(...)");
        return strA;
    }

    @Override // ql1.a
    public String v(String sessionId) {
        o.g(sessionId, "sessionId");
        return ((i0) ((y0) n0.c(y0.class))).aa(sessionId);
    }
}
