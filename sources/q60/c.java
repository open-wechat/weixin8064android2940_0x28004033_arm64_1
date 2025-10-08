package q60;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.feature.openim.impl.SpamInfo;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.repairer.config.openim.RepairerConfigOpenIMSearchStrategy;
import java.util.Objects;
import kotlin.jvm.internal.o;
import oq4.l;
import ox0.e0;
import rg0.j1;
import v55.c1;
import wk5.n0;
import wq4.ok5;
import wq4.qk5;

/* loaded from: classes7.dex */
public final class c implements u0 {

    /* renamed from: d */
    public final /* synthetic */ e0 f333458d;

    /* renamed from: e */
    public final /* synthetic */ d f333459e;

    public c(e0 e0Var, d dVar) {
        this.f333458d = e0Var;
        this.f333459e = dVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String str2;
        e0 e0Var = this.f333458d;
        if (o.b(n1Var, e0Var)) {
            s1 s1VarD = j1.d();
            e0Var.getClass();
            s1VarD.s(r41.e.CTRL_INDEX, this);
            Object objC = c1.f378898a.c(new RepairerConfigOpenIMSearchStrategy());
            if (o.b(objC, 1)) {
                i17 = -1;
            } else if (o.b(objC, 2)) {
                qk5 qk5Var = e0Var != null ? e0Var.f322864i : null;
                if (qk5Var != null) {
                    qk5Var.f408367f = "\u6d4b\u8bd5\u6d4b\u8bd5\u6d4b\u8bd5\u6d4b\u8bd5\u6d4b\u8bd5\u6d4b\u8bd5\u6d4b\u8bd5";
                }
            }
            Objects.toString(e0Var);
            if (e0Var != null) {
                qk5 qk5Var2 = e0Var.f322864i;
            }
            Objects.toString(objC);
            d dVar = this.f333459e;
            if (i16 == 0 && i17 == 0) {
                qk5 qk5Var3 = e0Var.f322864i;
                if (qk5Var3 != null) {
                    ok5 ok5Var = e0Var.f322862g;
                    String str3 = qk5Var3.f408367f;
                    String str4 = ok5Var.f406625d;
                    if (str4 == null || n0.K(str4)) {
                        str2 = "openImSearchItem.UserName is null";
                    } else {
                        Intent intent = new Intent();
                        intent.putExtra("Contact_User", ok5Var.f406625d);
                        intent.putExtra("AntispamTicket", ok5Var.f406635q);
                        intent.putExtra("key_add_contact_openim_appid", ok5Var.f406632n);
                        intent.putExtra("key_add_contact_openim_finder_username", ok5Var.f406636r);
                        intent.putExtra("Contact_Nick", ok5Var.f406626e);
                        intent.putExtra("Contact_PyInitial", ok5Var.f406627f);
                        intent.putExtra("Contact_QuanPin", ok5Var.f406628g);
                        intent.putExtra("Contact_Sex", ok5Var.f406629h);
                        intent.putExtra("key_add_contact_custom_detail_visible", ok5Var.f406634p.f400930d);
                        intent.putExtra("key_add_contact_custom_detail", ok5Var.f406634p.f400931e);
                        a.a(2, str3 == null || n0.K(str3) ? 1 : 3, dVar.f333461b);
                        intent.putExtra("KSpamInfo", new SpamInfo(dVar.f333461b, str3, dVar.f333462c));
                        if (dVar.f333464e) {
                            j15.c cVar = new j15.c();
                            cVar.d(intent);
                            cVar.f276078a.f276079a = dVar.f333460a;
                            cVar.a("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                            cVar.c(true);
                            cVar.f();
                        } else {
                            l.j(dVar.f333460a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                            Context context = dVar.f333460a;
                            if (context instanceof Activity) {
                                ((Activity) context).overridePendingTransition(R.anim.ea, R.anim.e6);
                            }
                        }
                        str2 = null;
                        str = null;
                    }
                } else {
                    str2 = "rsp is null";
                }
                str = null;
            } else {
                a.a(2, 2, dVar.f333461b);
                String str5 = "errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str;
                if (i16 == 4) {
                    if (!(str == null || n0.K(str))) {
                        str2 = str5;
                    }
                }
                str2 = str5;
                str = null;
            }
            if (str2 == null) {
                dVar.c(true, null, str);
            } else {
                dVar.c(false, str2, str);
            }
        }
    }
}
