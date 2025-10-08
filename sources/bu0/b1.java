package bu0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import r53.d3;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public class b1 extends bv4.w implements e2, d3 {

    /* renamed from: d */
    public volatile com.tencent.mm.storage.v f17796d;

    /* renamed from: e */
    public volatile com.tencent.mm.storage.w f17797e;

    public String aa() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("brandicon/");
        return sb6.toString();
    }

    public com.tencent.mm.storage.w da() {
        if (this.f17797e == null) {
            synchronized (this) {
                this.f17797e = new com.tencent.mm.storage.w(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga());
            }
        }
        return this.f17797e;
    }

    public com.tencent.mm.storage.v fa(s53.e0 e0Var) {
        if (this.f17796d == null) {
            synchronized (this) {
                if (this.f17796d == null) {
                    if (e0Var == null) {
                        e0Var = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka();
                    }
                    this.f17796d = new com.tencent.mm.storage.v(e0Var);
                }
            }
        }
        return this.f17796d;
    }

    public void ga(i8 i8Var, p3 p3Var) {
        if (p3Var == null || i8Var == null || i8Var.y0() == -1 || !p3Var.g2(8388608)) {
            return;
        }
        cu0.h hVarG0 = x2.ya().G0(i8Var.y0());
        String strG0 = p3Var.G0();
        if (x8.K0(i8Var.D0())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizConversationStorage", "BizChatUserId is null:%s %s", hVarG0.field_bizChatServId, hVarG0.field_chatName);
            return;
        }
        cu0.a0 a0VarX0 = x2.Ba().x0(i8Var.D0());
        String str = a0VarX0 != null ? a0VarX0.field_userName : null;
        boolean zEquals = i8Var.D0().equals(x2.Ba().G0(i8Var.V0()));
        if (a0VarX0 != null && zEquals) {
            p3Var.v1(a3.f181960a.getString(R.string.w1) + ":" + strG0);
        } else if (a0VarX0 != null && !x8.K0(a0VarX0.field_userName)) {
            p3Var.v1(a0VarX0.field_userName + ":" + strG0);
        }
        if (hVarG0.G0()) {
            return;
        }
        if (!zEquals && str != null && str.length() > 0 && !str.equals(hVarG0.field_chatName)) {
            hVarG0.field_chatName = str;
            x2.ya().d1(hVarG0);
            return;
        }
        cu0.a0 a0VarX02 = x2.Ba().x0(hVarG0.field_bizChatServId);
        String str2 = a0VarX02 != null ? a0VarX02.field_userName : null;
        if (str2 == null || str2.length() <= 0 || str2.equals(hVarG0.field_chatName)) {
            return;
        }
        hVarG0.field_chatName = str2;
        x2.ya().d1(hVarG0);
    }
}
