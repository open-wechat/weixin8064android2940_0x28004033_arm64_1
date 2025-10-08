package h64;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import gl.d4;
import nt0.w1;
import nt0.x1;
import r53.i3;

/* loaded from: classes8.dex */
public final class w0 extends s44.o0 {

    /* renamed from: c */
    public final /* synthetic */ x0 f259488c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(String str, x0 x0Var) {
        super(str);
        this.f259488c = x0Var;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        e64.j0 j0Var = this.f351847b;
        boolean z16 = false;
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "11")) {
            return false;
        }
        d3 d3VarG0 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().g0("WeRun-WeChat");
        if (d3VarG0 != null && d3VarG0.u2()) {
            z16 = true;
        }
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra(d4.COL_USERNAME, w1.s());
            intent.putExtra("key_is_latest", true);
            intent.putExtra("rank_id", "#");
            intent.putExtra("key_only_show_latest_rank", true);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            intent.putExtra("app_username", x1.c("gh_43f2581f6fd6"));
            intent.putExtra("device_type", 1);
            oq4.l.j(context, "exdevice", ".ui.ExdeviceRankInfoUI", intent, null);
        } else if (context != null) {
            this.f259488c.getClass();
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", "gh_43f2581f6fd6");
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
        }
        return true;
    }

    @Override // s44.o0
    public boolean j() {
        return false;
    }

    @Override // s44.o0
    public void n() {
    }
}
