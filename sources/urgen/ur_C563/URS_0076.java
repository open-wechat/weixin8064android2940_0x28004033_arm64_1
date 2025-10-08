package urgen.ur_C563;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.unit_rc.BaseObjectDef;
import di5.l;
import dz0.w6;
import gf5.j3;
import gf5.m50;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.f5;
import pp2.z8;
import rd5.t0;
import u01.a0;
import u01.m;
import u01.r0;
import u01.s0;
import u01.u;
import u01.u0;
import u01.v;
import u01.v0;
import u01.y;
import u01.z;
import wq4.ok2;
import z20.f;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001f\u0010 J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u001a\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001a\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007J$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007\u00a8\u0006!"}, d2 = {"Lurgen/ur_C563/URS_0076;", "", "", "businessType", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "finderCommonReddotSyncResponse", "Loh5/f0;", "UR_B585", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "UR_E0C2", "UR_1C71", "UR_2D67", "UR_FCE5", "UR_F76D", "UR_D2C7", "UR_D4B1", "request", "", "UR_A982", "UR_D5FC", "UR_6F7E", "UR_17BF", "UR_66E1", "UR_B621", "UR_A8C7", "action", "UR_875D", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class URS_0076 {
    public static final URS_0076 INSTANCE = new URS_0076();

    private URS_0076() {
    }

    public static final void UR_17BF(int i16, BaseObjectDef baseObjectDef) {
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        ((t0) t0.f344539d).g(new u0(i16, lVarA));
    }

    public static final void UR_1C71(String path, BaseObjectDef baseObjectDef) {
        v vVar;
        o.g(path, "path");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            vVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            vVar = new v(mVar);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        m2.j("MicroMsg.ReddotNativeHandlerJavaStatic", "disposeReddot path: ".concat(path), null);
        Iterator it = v0.f368756a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.g(path)) {
                fVar.a(path);
                if (vVar != null) {
                    vVar.invoke();
                    return;
                }
                return;
            }
        }
        m2.s("MicroMsg.ReddotNativeHandlerJavaStatic", "disposeReddot path(" + path + ") not supported by any handler", null);
        if (vVar != null) {
            vVar.invoke();
        }
    }

    public static final void UR_2D67(String path, BaseObjectDef baseObjectDef) {
        o.g(path, "path");
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        m2.j("MicroMsg.ReddotNativeHandlerJavaStatic", "getReddotCtrlInfo path: ".concat(path), null);
        Iterator it = v0.f368756a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.g(path)) {
                if (lVarA != null) {
                    byte[] bArrD = fVar.d(path);
                    if (bArrD == null) {
                        bArrD = new byte[0];
                    }
                    ((u) lVarA).invoke(bArrD);
                    return;
                }
                return;
            }
        }
        m2.s("MicroMsg.ReddotNativeHandlerJavaStatic", "getReddotCtrlInfo path(" + path + ") not supported by any handler", null);
        if (lVarA != null) {
            ((u) lVarA).invoke(new byte[0]);
        }
    }

    public static final void UR_66E1(int i16, BaseObjectDef baseObjectDef) {
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        ((t0) t0.f344539d).g(new s0(i16, lVarA));
    }

    public static final void UR_6F7E(int i16, BaseObjectDef baseObjectDef) {
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        ((t0) t0.f344539d).g(new u01.t0(i16, lVarA));
    }

    public static final void UR_875D(int i16, byte[] bArr, BaseObjectDef baseObjectDef) {
        if (bArr != null) {
        }
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        if (lVarA == null) {
            return;
        }
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        if (i16 != 1) {
            ((u) lVarA).invoke(new byte[0]);
            return;
        }
        LinkedList linkedListC = z8VarKe.C("AffSync");
        m50 m50Var = new m50();
        if (linkedListC != null) {
            try {
                Iterator it = linkedListC.iterator();
                while (it.hasNext()) {
                    m50Var.f242221d.add(g.b(((ok2) it.next()).toByteArray()));
                    m50Var.f242222e[1] = true;
                }
            } catch (Throwable unused) {
                ((u) lVarA).invoke(new byte[0]);
                return;
            }
        }
        byte[] byteArray = m50Var.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        ((u) lVarA).invoke(byteArray);
    }

    public static final void UR_A8C7(String path) {
        o.g(path, "path");
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
    }

    public static final boolean UR_A982(int businessType, byte[] request) {
        j3 j3Var = request != null ? (j3) u01.l.a(request, new j3()) : null;
        Iterator it = v0.f368756a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.f(businessType)) {
                return fVar.b(businessType, j3Var);
            }
        }
        return false;
    }

    public static final void UR_B585(int i16, int i17, byte[] finderCommonReddotSyncResponse) {
        o.g(finderCommonReddotSyncResponse, "finderCommonReddotSyncResponse");
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        m2.j("MicroMsg.ReddotNativeHandlerJavaStatic", "onReddotSyncResponse businessType: " + i16 + ", scene: " + i17 + ", response: " + finderCommonReddotSyncResponse, null);
        Iterator it = v0.f368756a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.f(i16)) {
                fVar.h(i16, i17, finderCommonReddotSyncResponse);
                return;
            }
        }
    }

    public static final byte[] UR_B621(int businessType) {
        return v0.b(businessType);
    }

    public static final byte[] UR_D2C7(int businessType) {
        return v0.a(businessType);
    }

    public static final byte[] UR_D4B1(int businessType) {
        return v0.c(businessType);
    }

    public static final void UR_D5FC(int i16, BaseObjectDef baseObjectDef) {
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        ((t0) t0.f344539d).g(new r0(i16, lVarA));
    }

    public static final void UR_E0C2(String path, BaseObjectDef baseObjectDef) {
        o.g(path, "path");
        l lVarA = a0.f368705e.a((m) baseObjectDef);
        CopyOnWriteArraySet copyOnWriteArraySet = v0.f368756a;
        m2.j("MicroMsg.ReddotNativeHandlerJavaStatic", "getFinderTipsShowInfo path: ".concat(path), null);
        Iterator it = v0.f368756a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar.g(path)) {
                if (lVarA != null) {
                    byte[] bArrK = fVar.k(path);
                    if (bArrK == null) {
                        bArrK = new byte[0];
                    }
                    ((u) lVarA).invoke(bArrK);
                    return;
                }
                return;
            }
        }
        m2.s("MicroMsg.ReddotNativeHandlerJavaStatic", "getFinderTipsShowInfo path(" + path + ") not supported by any handler", null);
        if (lVarA != null) {
            ((u) lVarA).invoke(new byte[0]);
        }
    }

    public static final void UR_F76D(String path, BaseObjectDef baseObjectDef) {
        y yVar;
        f fVar;
        o.g(path, "path");
        z zVar = a0.f368705e;
        m mVar = (m) baseObjectDef;
        if (mVar == null) {
            yVar = null;
        } else {
            if (mVar instanceof a0) {
            }
            yVar = new y(mVar);
        }
        Iterator it = v0.f368756a.iterator();
        do {
            if (!it.hasNext()) {
                m2.s("MicroMsg.ReddotNativeHandlerJavaStatic", "generateShowInfoReportJson path(" + path + ") not supported by any handler", null);
                if (yVar != null) {
                    yVar.invoke("");
                    return;
                }
                return;
            }
            fVar = (f) it.next();
        } while (!fVar.g(path));
        if (yVar != null) {
            String strJ = fVar.j(path);
            yVar.invoke(strJ != null ? strJ : "");
        }
    }

    public static final byte[] UR_FCE5(int businessType) {
        return v0.d(businessType);
    }
}
