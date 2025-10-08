package gs;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.l8;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import p53.o1;
import p53.p1;
import p53.t0;

@cv4.b
/* loaded from: classes7.dex */
public final class e extends ug0.o implements hs.y {

    /* renamed from: m */
    public static final oh5.g f255544m;

    static {
        new c(null);
        f255544m = oh5.h.a(b.f255537d);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ca(com.tencent.mm.storage.i8 r11, ym4.j r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof gs.d
            if (r0 == 0) goto L13
            r0 = r13
            gs.d r0 = (gs.d) r0
            int r1 = r0.f255542f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f255542f = r1
            goto L18
        L13:
            gs.d r0 = new gs.d
            r0.<init>(r10, r13)
        L18:
            r7 = r0
            java.lang.Object r13 = r7.f255540d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f255542f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r13)
            goto L65
        L28:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L30:
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = 2
            java.lang.Class[] r13 = new java.lang.Class[r13]
            r1 = 0
            java.lang.Class<os.c> r3 = os.c.class
            r13[r1] = r3
            java.lang.Class<os.a> r1 = os.a.class
            r13[r2] = r1
            java.util.List r13 = ph5.c0.i(r13)
            ct4.z r3 = new ct4.z
            r3.<init>()
            java.lang.String r1 = "MsgInfo"
            r3.l(r1, r11)
            java.lang.String r11 = "AppMsgObj"
            r3.l(r11, r12)
            ct4.k r1 = ct4.r.f205992o
            java.lang.String r4 = "SendAppMsg"
            r5 = 0
            r8 = 8
            r9 = 0
            r7.f255542f = r2
            r2 = r13
            java.lang.Object r13 = ct4.k.b(r1, r2, r3, r4, r5, r7, r8, r9)
            if (r13 != r0) goto L65
            return r0
        L65:
            ct4.x r13 = (ct4.x) r13
            ct4.z r11 = r13.f206005b
            java.lang.String r12 = "AppMsgResponse"
            java.lang.Object r11 = r11.d(r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: gs.e.Ca(com.tencent.mm.storage.i8, ym4.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public int Fa(i8 msgInfo, com.tencent.mm.pluginsdk.model.app.d dVar) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        int i16 = msgInfo.Z;
        if (i16 != 0) {
            return i16;
        }
        l8 l8VarE = o1.f324448a.e(msgInfo.V0(), msgInfo.getMsgId());
        return l8VarE != null ? l8VarE.f183604d : msgInfo.Z;
    }

    public void Ia(i8 i8Var, boolean z16) {
        if ((i8Var != null ? v55.n.a(i8Var) : null) == v55.m.f378940m) {
            ((mh3.z) ((a80.k) n0.c(a80.k.class))).Ma(i8Var, z16);
        }
        if (i8Var != null) {
            if (!sn0.g0.U0.c(v55.n.a(i8Var))) {
                m2.j("MicroMsg.AppMsg.AppMsgFeatureService", "c2c path is close", null);
                return;
            }
            String strPa = ((y40.b) ((t0) n0.c(t0.class))).Pa(i8Var, i8Var.I0(), false);
            if (w6.k(strPa)) {
                v55.w wVar = v55.w.f378984i;
                String strA = v55.u.a(i8Var, wVar, false, true, 2, null);
                if (kotlin.jvm.internal.o.b(strA, strPa)) {
                    return;
                }
                boolean zY = w6.y(strPa, strA, true);
                w6.h(strPa);
                lx.b bVarIa = ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strA, i8Var.getType(), null, null);
                m2.j("MicroMsg.AppMsg.AppMsgFeatureService", "appMsgCheckDup:%s ret:%s hitCache:%s copyResult:%s replaceResult:%s", strA, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
                v55.t.f378974a.c(v55.q.d(v55.p.f378948i.a(i8Var, wVar), false), true);
                m2.j("MicroMsg.AppMsg.AppMsgFeatureService", "move old appmsg thumb to c2c file success: " + zY + ", src[" + strPa + "] -> dst[" + strA + "], talker: " + i8Var.V0() + ", localId: " + i8Var.getMsgId() + ", svrId: " + i8Var.P0(), null);
            }
        }
    }

    public kotlinx.coroutines.flow.j Ka(i73.k task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (!(task instanceof zs.a)) {
            throw new UnsupportedOperationException("sendAsync only support BaseSendAppMsgTask Type");
        }
        if (task instanceof js.a0) {
            oh5.g gVar = ys.e0.f439014m;
            e eVar = (e) n0.c(e.class);
            kotlin.jvm.internal.o.d(eVar);
            if (!ug0.g.class.isAssignableFrom(ys.e0.class)) {
                throw new IllegalArgumentException(eVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
            }
            c1 c1VarA = new j1(eVar.getViewModel(), new ug0.e(eVar)).a(ys.e0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ys.e0 e0Var = (ys.e0) ((ug0.g) c1VarA);
            js.a0 a0Var = (js.a0) task;
            h2 h2VarB = q2.b(0, 0, null, 7, null);
            a0Var.f268040g = h2VarB;
            us4.i.d((SequenceLifecycleScope) ((oh5.n) e0Var.f439018i).getValue(), null, new ys.a0(a0Var, e0Var, null), 1, null);
            return h2VarB;
        }
        oh5.g gVar2 = ys.k.f439035i;
        e eVar2 = (e) n0.c(e.class);
        kotlin.jvm.internal.o.d(eVar2);
        if (!ug0.g.class.isAssignableFrom(ys.k.class)) {
            throw new IllegalArgumentException(eVar2.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA2 = new j1(eVar2.getViewModel(), new ug0.e(eVar2)).a(ys.k.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        ys.k kVar = (ys.k) ((ug0.g) c1VarA2);
        zs.a aVar = (zs.a) task;
        h2 h2VarB2 = q2.b(0, 0, null, 7, null);
        aVar.f268040g = h2VarB2;
        us4.i.d((SequenceLifecycleScope) ((oh5.n) kVar.f439038h).getValue(), null, new ys.i(aVar, kVar, null), 1, null);
        return h2VarB2;
    }

    public void Ma(i8 msgInfo, com.tencent.mm.pluginsdk.model.app.d dVar, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        if (!sn0.g0.U0.g()) {
            msgInfo.Z = i16;
            msgInfo.f253154r = true;
            return;
        }
        l8 l8VarD = o1.f324448a.d(msgInfo);
        l8VarD.f183604d = i16;
        p1.a(l8VarD, msgInfo);
        msgInfo.Z = 0;
        msgInfo.f253154r = true;
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(gt.d.class);
        set.add(is.f.class);
        set.add(ys.k.class);
        set.add(ys.e0.class);
    }
}
