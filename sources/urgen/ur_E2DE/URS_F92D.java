package urgen.ur_E2DE;

import bv4.n0;
import bz.i;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.unit_rc.BaseObjectDef;
import et1.b0;
import et1.d0;
import et1.g;
import et1.h;
import et1.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w6;
import nt0.x1;
import o53.a;
import p53.u0;
import r53.i3;
import rg0.j1;
import su0.p;
import vr.z1;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0007\u00a8\u0006\u000f"}, d2 = {"Lurgen/ur_E2DE/URS_F92D;", "", "", "userName", "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "Loh5/f0;", "UR_FA8B", "UR_48C6", "", "logId", "logString", "UR_34FC", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class URS_F92D {
    public static final URS_F92D INSTANCE = new URS_F92D();

    private URS_F92D() {
    }

    public static final void UR_34FC(int i16, String logString) {
        o.g(logString, "logString");
        g0.INSTANCE.kvStat(i16, logString);
    }

    public static final String UR_48C6(String userName) {
        String strA;
        o.g(userName, "userName");
        if (h.f223817a == null) {
            h.f223817a = new i();
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(userName, true);
        if (d3VarN == null) {
            strA = null;
        } else {
            ((a) ((u0) n0.c(u0.class))).getClass();
            strA = x1.a(d3VarN, userName);
        }
        return strA == null ? "" : strA;
    }

    public static final void UR_FA8B(String userName, BaseObjectDef baseObjectDef) {
        d0 d0Var;
        o.g(userName, "userName");
        int i16 = h0.f223818g;
        b0 b0Var = (b0) baseObjectDef;
        if (b0Var == null) {
            d0Var = null;
        } else {
            if (b0Var instanceof h0) {
            }
            d0Var = new d0(b0Var);
        }
        i iVar = h.f223817a;
        if (iVar == null) {
            iVar = new i();
            h.f223817a = iVar;
        }
        g gVar = new g(d0Var);
        if (((u1) ((i3) j1.s(i3.class))).fa().n(userName, true) != null) {
            gVar.invoke(Boolean.TRUE);
            return;
        }
        Integer num = (Integer) i.f18673a.get(userName);
        if (num == null) {
            num = 0;
        }
        o.d(num);
        if (num.intValue() < 3) {
            i.f18674b.put(userName, gVar);
            ((w6) ((p) ((z1) n0.c(z1.class))).aa()).a(userName, null, iVar);
            return;
        }
        m2.s("EcsGetContactHelper", "Skip getContact of " + userName + ", because 3 attempts to get contact failed.", null);
        gVar.invoke(Boolean.FALSE);
    }
}
