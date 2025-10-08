package w30;

import ah0.v;
import android.content.Context;
import com.tencent.mm.plugin.messenger.foundation.u1;
import r53.i3;
import rg0.j1;
import s53.d0;
import s53.e0;
import s53.z;
import ug0.g;
import ug0.o;

/* loaded from: classes7.dex */
public final class c extends g implements z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((u1) ((i3) j1.s(i3.class))).Ka().s0(this, null);
    }

    @Override // ug0.g
    public void G3() {
        ((u1) ((i3) j1.s(i3.class))).Ka().cb(this);
    }

    @Override // s53.z
    public void T0(e0 e0Var, d0 d0Var) {
        v.N("MsgImgReceiveReportFSC", new b(d0Var));
    }
}
