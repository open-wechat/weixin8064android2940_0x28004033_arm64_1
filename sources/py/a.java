package py;

import android.content.Context;
import android.content.Intent;
import b32.a1;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gf5.n6;
import gf5.x5;
import jy.c;
import kotlin.jvm.internal.o;
import oq4.l;
import pp2.f5;

/* loaded from: classes7.dex */
public final class a extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        try {
            n6 n6Var = new n6();
            boolean[] zArr = n6Var.f242660g;
            n6Var.parseFrom(jumpInfo.e().b().f181696a);
            m2.e("ECS_O.NativeHandler.CommonProfile", "nativeParams.accountType:" + n6Var.f242658e, null);
            int i16 = n6Var.f242658e;
            if (i16 == 1 || i16 == 3) {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", zArr[1] ? n6Var.f242657d : "");
                intent.putExtra("force_get_contact", true);
                intent.putExtra("key_use_new_contact_profile", true);
                l.j(a3.f181960a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            } else if (i16 == 2) {
                Intent intent2 = new Intent();
                intent2.putExtra("finder_username", zArr[1] ? n6Var.f242657d : "");
                ((w6) ((f5) n0.c(f5.class))).Rb(26, 2, 32, intent2);
                ((f5) n0.c(f5.class)).getClass();
                a1 a1Var = a1.f11528a;
                Context context2 = a3.f181960a;
                o.f(context2, "getContext(...)");
                a1Var.t(context2, intent2);
            }
            callback.c();
        } catch (Exception e16) {
            m2.e("ECS_O.NativeHandler.CommonProfile", "handle jump CommonProfile error:" + e16, null);
            callback.b("handle jump CommonProfile error");
        }
    }
}
