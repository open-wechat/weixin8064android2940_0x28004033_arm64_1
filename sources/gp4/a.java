package gp4;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.d;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.storage.i8;
import ct4.z;
import kotlin.jvm.internal.o;
import ms.b;

/* loaded from: classes7.dex */
public abstract class a {
    public static final i8 a(z zVar) {
        o.g(zVar, "<this>");
        return (i8) zVar.i("file_msg_info");
    }

    public static final void b(i8 i8Var, b bVar) {
        o.g(i8Var, "<this>");
        i8Var.C1(5);
        ms.a.e(i8Var.getMsgId(), bVar);
        ((u1) n0.c(u1.class)).Ka().vb(i8Var.getMsgId(), i8Var, true);
    }

    public static final boolean c(z zVar, d appAttachInfo, boolean z16) {
        o.g(zVar, "<this>");
        o.g(appAttachInfo, "appAttachInfo");
        zVar.l("file_app_attach_info", appAttachInfo);
        if (z16) {
            return l5.aa().update(appAttachInfo, new String[0]);
        }
        return true;
    }

    public static final void d(z zVar, bn4.b appMsg) {
        o.g(zVar, "<this>");
        o.g(appMsg, "appMsg");
        zVar.l("file_app_msg", appMsg);
    }

    public static final void e(z zVar, i8 i8Var, boolean z16) {
        o.g(zVar, "<this>");
        if (i8Var != null) {
            zVar.l("file_msg_info", i8Var);
            if (z16) {
                ((u1) n0.c(u1.class)).Ka().vb(i8Var.getMsgId(), i8Var, true);
            }
        }
    }
}
