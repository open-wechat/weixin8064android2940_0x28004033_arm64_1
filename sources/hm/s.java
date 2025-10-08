package hm;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.v9;
import r53.v2;
import r53.w2;
import r53.x2;
import r53.y2;
import wq4.h9;
import wq4.i9;
import wq4.sw;
import wq4.tw;
import wq4.ww;
import wq4.xw;

@cv4.b
/* loaded from: classes4.dex */
public final class s extends bv4.w implements y2, v9 {
    public void aa(Context context, w2 param, x2 x2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(param, "param");
        h9 h9Var = new h9();
        h9Var.f400619d = param.f342445d;
        h9Var.f400620e = param.f342451m;
        h9Var.f400621f = param.f342453o;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6892;
        lVar.f66576c = "/cgi-bin/micromsg-bin/appunbindchatroom";
        lVar.f66574a = h9Var;
        lVar.f66575b = new i9();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ah0.v.V(new g(h0Var, context));
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new i(h0Var, param, context, x2Var));
    }

    public void da(Context context, w2 param, v2 v2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(param, "param");
        MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
        if (mMFragmentActivity == null) {
            m2.e("MicroMsg.ChatRoomOpenService", "context is not MMActivity", null);
            return;
        }
        sw swVar = new sw();
        swVar.f410239d = param.f342445d;
        swVar.f410242g = param.f342448g;
        swVar.f410240e = param.f342446e;
        swVar.f410241f = param.f342447f;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1023;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/checkappbindchatroom";
        lVar.f66574a = swVar;
        lVar.f66575b = new tw();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ah0.v.V(new j(h0Var, context));
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new n(param, mMFragmentActivity, context, v2Var, h0Var, this));
    }

    public void fa(Context context, w2 param) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(param, "param");
        ww wwVar = new ww();
        wwVar.f413786d = param.f342445d;
        wwVar.f413789g = param.f342448g;
        wwVar.f413787e = param.f342446e;
        wwVar.f413788f = param.f342447f;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1969;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/checkappjoinchatroom";
        lVar.f66574a = wwVar;
        lVar.f66575b = new xw();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ah0.v.V(new o(h0Var, context));
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new q(h0Var, context));
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
    }
}
