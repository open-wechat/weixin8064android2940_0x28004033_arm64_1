package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.y9;

/* loaded from: classes7.dex */
public final class f6 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ QBFileShareProxyUI f181177a;

    public f6(QBFileShareProxyUI qBFileShareProxyUI) {
        this.f181177a = qBFileShareProxyUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            StringBuilder sb6 = new StringBuilder("sendFileToFriend, send broadcast, filePath: ");
            QBFileShareProxyUI qBFileShareProxyUI = this.f181177a;
            int i17 = QBFileShareProxyUI.f180980n;
            sb6.append(qBFileShareProxyUI.K6());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBFileShareProxyUI", sb6.toString(), null);
            if (com.tencent.mm.sdk.platformtools.a3.q() && ((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
                QBFileShareProxyUI qBFileShareProxyUI2 = this.f181177a;
                js.b0 b0Var = new js.b0((String) ((oh5.n) qBFileShareProxyUI2.f180981e).getValue(), qBFileShareProxyUI2.K6());
                if (sn0.g0.U0.a((String) ((oh5.n) qBFileShareProxyUI2.f180986m).getValue(), qBFileShareProxyUI2.L6())) {
                    nt0.u6 u6Var = new nt0.u6();
                    u6Var.f314487b = qBFileShareProxyUI2.L6();
                    u6Var.f314488c = (String) ((oh5.n) qBFileShareProxyUI2.f180986m).getValue();
                    b0Var.f283268g = u6Var;
                    b0Var.f283266e = "forward_qb_file_msg";
                } else {
                    b0Var.f283266e = "forward_qb_file_path";
                }
                kotlinx.coroutines.flow.j jVarKa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ka(((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Ca(b0Var));
                LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
                if (lifecycleScope != null) {
                    us4.i.d(lifecycleScope, null, new b6(jVarKa, null), 1, null);
                }
            } else {
                Intent intent = new Intent();
                intent.setAction("MINIQB_OPEN_RET");
                intent.putExtra("op_type", "SEND_TO_FRIENDS");
                intent.putExtra("file_path", this.f181177a.K6());
                intent.putExtra("file_name", (String) ((oh5.n) this.f181177a.f180982f).getValue());
                intent.putExtra("file_ext", (String) ((oh5.n) this.f181177a.f180984h).getValue());
                intent.putExtra("forward_msgid", this.f181177a.L6());
                intent.putExtra("to_user", (String) ((oh5.n) this.f181177a.f180981e).getValue());
                intent.putExtra("send_text", str);
                intent.putExtra("forward_msg_talker", (String) ((oh5.n) this.f181177a.f180986m).getValue());
                intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
                this.f181177a.getContext().sendBroadcast(intent, y9.a());
            }
            ((rd5.t0) rd5.t0.f344539d).B(new e6(this.f181177a));
        }
    }
}
