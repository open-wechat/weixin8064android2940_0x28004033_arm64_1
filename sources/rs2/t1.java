package rs2;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.app.n2;
import com.tencent.mm.plugin.appbrand.service.e5;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import h21.m3;
import h21.q3;

/* loaded from: classes9.dex */
public class t1 extends e {

    /* renamed from: c */
    public final /* synthetic */ u1 f349161c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var) {
        super(u1Var);
        this.f349161c = u1Var;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        u1 u1Var = (u1) gVar;
        if (d3.a4(u1Var.f349035s) && !i9.HomeNotifyMessage.k(view.getContext(), null)) {
            return true;
        }
        if ((d3.d4(u1Var.f349035s) || d3.h4(u1Var.f349035s)) && !i9.GlobalWeCom.k(view.getContext(), null)) {
            return true;
        }
        a(this.f349161c.g(), u1Var.f349033q);
        if (d3.z3(u1Var.f349035s)) {
            z4 z4Var = (z4) bv4.n0.c(z4.class);
            String str = u1Var.f349035s;
            ((m3) z4Var).getClass();
            ((n2) ((e5) bv4.n0.c(e5.class))).da(context, u1Var.f349035s, null, TextUtils.isEmpty(str) ? "" : q3.d(str), 5, "", null);
        } else {
            Intent intentPutExtra = new Intent().putExtra("Chat_User", u1Var.f349035s).putExtra("finish_direct", true);
            intentPutExtra.putExtra("chat_from_scene", 5);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intentPutExtra, null);
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(u1Var.f349035s, 2);
        }
        return true;
    }
}
