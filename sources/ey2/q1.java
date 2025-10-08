package ey2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.gl3;

/* loaded from: classes4.dex */
public class q1 implements c7 {

    /* renamed from: a */
    public final /* synthetic */ gl3 f224572a;

    /* renamed from: b */
    public final /* synthetic */ Context f224573b;

    public q1(s1 s1Var, gl3 gl3Var, Context context) {
        this.f224572a = gl3Var;
        this.f224573b = context;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "click oper text", null);
        gl3 gl3Var = this.f224572a;
        if (x8.K0(gl3Var.f400024i.f399146f)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(this.f224573b, gl3Var.f400024i.f399146f, false);
    }
}
