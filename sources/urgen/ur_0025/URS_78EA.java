package urgen.ur_0025;

import b94.a5;
import b94.j0;
import b94.l0;
import b94.l3;
import b94.m0;
import b94.n3;
import b94.n4;
import b94.q4;
import b94.r0;
import b94.s0;
import b94.u0;
import b94.v0;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import di5.l;
import do5.n;
import f74.d3;
import f74.k8;
import gf5.j20;
import gf5.kb0;
import gf5.qb0;
import gf5.qz;
import ht.a;
import jt.o0;
import k74.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mf1.h;
import pa0.a4;
import vj.f9;
import vj.i9;
import vt.b;
import wt.a0;
import wt.z;
import yz.q;
import z74.b0;
import zz.u;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b,\u0010-J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\"\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\"\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\"\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u0019\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\"\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\tH\u0007J\u0018\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\tH\u0007J\b\u0010&\u001a\u00020\"H\u0007J/\u0010*\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'2\u0006\u0010)\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007\u00a2\u0006\u0004\b*\u0010+\u00a8\u0006."}, d2 = {"Lurgen/ur_0025/URS_78EA;", "", "", "sourceId", "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "Loh5/f0;", "UR_1451", "UR_A7BF", "", "itemData", "", "isLike", "UR_3FA6", "", "action", "UR_1A50", "tingBypassBuffer", "addOrRevert", "UR_06B3", "event", "paramsJson", "UR_CEA5", "localFilePath", "UR_4946", "UR_EB4E", "preloadMiniProgramType", "preloadScene", "UR_B9C4", "UR_FF43", "show", "UR_33D4", "tingItem", "UR_D81E", "", "control", WxaLiteAppInfo.KEY_EXTRA_DATA, "UR_7FB8", "UR_F0A1", "", "listenId", "music", "UR_2EDB", "([Ljava/lang/String;ZLcom/tencent/unit_rc/BaseObjectDef;)V", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class URS_78EA {
    public static final URS_78EA INSTANCE = new URS_78EA();

    private URS_78EA() {
    }

    public static final void UR_06B3(byte[] tingBypassBuffer, boolean z16, BaseObjectDef baseObjectDef) {
        l0 l0Var;
        o.g(tingBypassBuffer, "tingBypassBuffer");
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) baseObjectDef;
        if (j0Var == null) {
            l0Var = null;
        } else {
            if (j0Var instanceof v0) {
            }
            l0Var = new l0(j0Var);
        }
        q4.a(tingBypassBuffer, z16, l0Var);
    }

    public static final void UR_1451(String sourceId, BaseObjectDef baseObjectDef) {
        o.g(sourceId, "sourceId");
        q4.d(sourceId, v0.f13516r.a((j0) baseObjectDef));
    }

    public static final void UR_1A50(byte[] itemData, long j16, BaseObjectDef baseObjectDef) {
        o.g(itemData, "itemData");
        q4.e(itemData, j16, v0.f13516r.b((j0) baseObjectDef));
    }

    public static final void UR_2EDB(String[] listenId, boolean music, BaseObjectDef callback) {
        s0 s0Var;
        o.g(listenId, "listenId");
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) callback;
        if (j0Var == null) {
            s0Var = null;
        } else {
            if (j0Var instanceof v0) {
            }
            s0Var = new s0(j0Var);
        }
        q4.b(listenId, music, s0Var);
    }

    public static final void UR_33D4(boolean z16, BaseObjectDef baseObjectDef) {
        v0.f13516r.b((j0) baseObjectDef);
        ((a4) ((f9) n0.c(f9.class))).sa(z16);
    }

    public static final void UR_3FA6(byte[] itemData, boolean z16, BaseObjectDef baseObjectDef) {
        o.g(itemData, "itemData");
        v0.f13516r.b((j0) baseObjectDef);
    }

    public static final void UR_4946(String localFilePath, BaseObjectDef baseObjectDef) {
        b94.n0 n0Var;
        o.g(localFilePath, "localFilePath");
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) baseObjectDef;
        if (j0Var == null) {
            n0Var = null;
        } else {
            if (j0Var instanceof v0) {
            }
            n0Var = new b94.n0(j0Var);
        }
        q4.h(localFilePath, n0Var);
    }

    public static final boolean UR_7FB8(int control, byte[] extraData) {
        o.g(extraData, "extraData");
        qb0 qb0Var = new qb0();
        qb0Var.parseFrom(extraData);
        if (control == 3) {
            a0 a0VarFa = ((b) ((z) n0.c(z.class))).fa();
            if (a0VarFa != null) {
                a0.r0(a0VarFa, 0, null, 3, null);
            }
        } else if (control == 6) {
            qz qzVar = new qz();
            qzVar.f243832q = 1005;
            boolean[] zArr = qzVar.f243837v;
            zArr[12] = true;
            qzVar.f243822d = (qb0Var.f243658g[2] ? qb0Var.f243656e : new kb0()).d().getListenId();
            zArr[2] = true;
            qzVar.f243823e = null;
            zArr[4] = true;
            qzVar.f243824f = false;
            zArr[3] = true;
            qzVar.f243825g = false;
            zArr[5] = true;
            qzVar.f243826h = 4;
            zArr[6] = true;
            qzVar.f243828m = "";
            zArr[8] = true;
            l3 l3VarA = n3.f13480d.a();
            j20 j20Var = l3VarA != null ? (j20) a5.d(UR_5769.UR_DB48(((n3) l3VarA).getCppPointer(), qzVar.f243832q), new j20()) : null;
            if (j20Var != null) {
                qzVar.f243833r = j20Var;
                zArr[13] = true;
            } else {
                m2.e("FlutterTingInteractPlugin", "clientInfoData parse error!", null);
            }
            new e(qzVar).j().i(n4.f13481a);
        } else if (control == 1) {
            d3 d3VarO = ((k8) ((i9) n0.c(i9.class))).sa().o();
            if (d3VarO != null) {
                ((n) ((b0) d3VarO).F()).o0();
            }
        } else {
            if (control != 7) {
                return false;
            }
            d3 d3VarO2 = ((k8) ((i9) n0.c(i9.class))).sa().o();
            if (d3VarO2 != null) {
                urgen.ur_2BA9.UR_C8FE.UR_709D(((n) ((b0) d3VarO2).F()).getCppPointer(), 0);
            }
        }
        return true;
    }

    public static final void UR_A7BF(String sourceId, BaseObjectDef baseObjectDef) {
        o.g(sourceId, "sourceId");
        l lVarA = v0.f13516r.a((j0) baseObjectDef);
        ((q) ((u) n0.c(u.class))).aa(sourceId);
        if (lVarA != null) {
            ((m0) lVarA).invoke(Boolean.TRUE);
        }
    }

    public static final void UR_B9C4(long j16, long j17, BaseObjectDef baseObjectDef) {
        q4.g(j16, j17, v0.f13516r.b((j0) baseObjectDef));
    }

    public static final void UR_CEA5(long j16, String paramsJson, BaseObjectDef baseObjectDef) {
        o.g(paramsJson, "paramsJson");
        q4.f(j16, paramsJson, v0.f13516r.b((j0) baseObjectDef));
    }

    public static final void UR_D81E(byte[] tingItem) {
        o.g(tingItem, "tingItem");
    }

    public static final void UR_EB4E(BaseObjectDef baseObjectDef) {
        r0 r0Var;
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) baseObjectDef;
        if (j0Var == null) {
            r0Var = null;
        } else {
            if (j0Var instanceof v0) {
            }
            r0Var = new r0(j0Var);
        }
        q4.c(r0Var);
    }

    public static final int UR_F0A1() {
        if (q4.f13490a == null) {
            q4.f13490a = ((a) ((o0) n0.c(o0.class))).aa();
        }
        jt.u0 u0Var = q4.f13490a;
        if (u0Var != null) {
            h hVar = (h) u0Var;
            double dG = hVar.g(3);
            double dF = hVar.f(3);
            if (dF > 0.0d) {
                return (int) ((dG / dF) * 100);
            }
        }
        return -1;
    }

    public static final void UR_FF43(BaseObjectDef baseObjectDef) {
        l lVarA = v0.f13516r.a((j0) baseObjectDef);
        if (lVarA != null) {
            ((a4) ((f9) n0.c(f9.class))).getClass();
            ((m0) lVarA).invoke(Boolean.valueOf(w84.b.f389852a));
        }
    }
}
