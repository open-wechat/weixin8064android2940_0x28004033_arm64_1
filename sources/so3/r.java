package so3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import oh5.f0;
import qr.c1;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public final class r extends bv4.w implements c1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f357755d = "MicroMsg.SecData.SecDataService";

    public com.tencent.mm.protobuf.f aa(int i16, String str) {
        if (str == null) {
            return null;
        }
        String str2 = i16 + '_' + str;
        HashMap map = to3.c.f366428a;
        return (com.tencent.mm.protobuf.f) to3.c.f366428a.get(str2);
    }

    public void da(int i16, String str, Class cls, qo3.q qVar) {
        f0 f0Var;
        requireAccountInitialized();
        if (str != null) {
            ah0.v.N("SecDBTag", new i(i16, str, this, cls, qVar));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ah0.v.N("SecDBTag", new j(qVar));
        }
    }

    public void fa(int i16, String str, Class cls, qo3.q qVar) {
        requireAccountInitialized();
        f0 f0Var = null;
        m2.j(this.f357755d, "getWithoutClear subType:" + i16 + " id:" + str, null);
        if (str != null) {
            ah0.v.N("SecDBTag", new k(i16, str, this, cls, qVar));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            ah0.v.N("SecDBTag", new l(qVar));
        }
    }

    public void ga(int i16, String str, qo3.q qVar) {
        f0 f0Var;
        requireAccountInitialized();
        if (str != null) {
            ah0.v.N("SecDBTag", new n(i16, str, qVar));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ah0.v.N("SecDBTag", new o(qVar));
        }
    }

    public void ma(int i16, String str, com.tencent.mm.protobuf.f fVar) {
        if (str != null) {
            String str2 = i16 + '_' + str;
            HashMap map = to3.c.f366428a;
            HashMap map2 = to3.c.f366428a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProtoBuf");
            map2.put(str2, fVar);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_SEC_DATA_DB_VERSION_INT;
            Object objM = r2VarD.m(y2Var, 0);
            String str = j1.u().h() + "secdata/";
            String str2 = str + "SecData.db";
            if (!kotlin.jvm.internal.o.b(objM, 2)) {
                m2.j(this.f357755d, "diff version, delete old db;", null);
                w6.f(str);
            }
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(to3.a.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(to3.a.class);
            }
            if (((to3.a) c1VarA).B3(str2)) {
                j1.u().d().x(y2Var, 2);
            }
            ah0.v.N("SecDBTag", new m(this));
        } catch (Exception e16) {
            m2.n(this.f357755d, e16, "create sec data db", new Object[0]);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        HashMap map = to3.c.f366428a;
        to3.c.f366428a.clear();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
    }

    public void sa(int i16, String str, com.tencent.mm.protobuf.f fVar, qo3.q qVar) {
        f0 f0Var;
        requireAccountInitialized();
        if (str != null) {
            ah0.v.N("SecDBTag", new p(i16, str, this, str, fVar, 259200000L, qVar));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ah0.v.N("SecDBTag", new q(qVar, fVar));
        }
    }
}
