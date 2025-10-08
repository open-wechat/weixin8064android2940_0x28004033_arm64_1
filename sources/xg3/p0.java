package xg3;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f423502a;

    public p0() {
        String str = (String) rg0.j1.u().d().l(282625, "");
        try {
            o0 o0Var = new o0();
            this.f423502a = o0Var;
            o0Var.parseFrom(Base64.decode(str, 0));
        } catch (Exception e16) {
            m2.n("MicroMsg.ShareMailInfoMgr", e16, "", new Object[0]);
            m2.s("MicroMsg.ShareMailInfoMgr", "parse from config fail", null);
            this.f423502a = new o0();
        }
    }
}
