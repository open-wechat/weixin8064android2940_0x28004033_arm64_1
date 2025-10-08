package tv2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class m0 implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f367258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f367259b;

    public m0(u0 u0Var, int i16) {
        this.f367259b = u0Var;
        this.f367258a = i16;
    }

    @Override // tv2.s0
    public void a(t0 t0Var) {
        u0 u0Var = this.f367259b;
        u0Var.getClass();
        rn0.q qVar = new rn0.q();
        qVar.f347435i = 5;
        qVar.f347423f = t0Var.f367274a;
        String string = t0Var.f367275b;
        boolean zK0 = x8.K0(string);
        Context context = u0Var.f367281a;
        if (zK0) {
            string = context.getString(R.string.fpd);
        }
        qVar.f347427g = string;
        qVar.f347439j = t0Var.f367277d;
        qVar.f347499y = t0Var.f367276c;
        String strT = rn0.q.t(qVar, null, null);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_content", strT);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("src_username", context.getString(R.string.fpd));
        intent.putExtra("src_displayname", context.getString(R.string.fpd));
        oq4.l.v(context, ".ui.transmit.MsgRetransmitUI", intent, this.f367258a);
    }
}
