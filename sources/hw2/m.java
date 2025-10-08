package hw2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import gl.g5;

/* loaded from: classes7.dex */
public final class m extends g5 implements dw2.u {
    public static final ht4.e0 C = g5.initAutoDBInfo(m.class);
    public boolean B = true;

    public final String D0() {
        return "username: " + this.field_username;
    }

    public d3 E0() {
        d3 d3Var = new d3();
        if (!this.B) {
            this.field_nickname = this.field_username;
        }
        d3Var.U1(this.field_nickname);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = a3.f181960a;
        String str = this.field_nickname;
        ((w90.e) xVar).getClass();
        d3Var.C2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
        d3Var.c2(this.field_username);
        d3Var.f61774x2 = d3Var.systemRowid;
        return d3Var;
    }

    @Override // gl.g5, ht4.f0
    public ht4.e0 getDBInfo() {
        return C;
    }

    public String toString() {
        return "username: " + this.field_username + " nickname: " + this.field_nickname;
    }

    public String y0() {
        String field_username = this.field_username;
        kotlin.jvm.internal.o.f(field_username, "field_username");
        return field_username;
    }
}
