package b84;

import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.dc0;
import gf5.dm;
import gf5.fk;
import gf5.kb0;
import gf5.sl;
import gf5.t7;
import java.util.LinkedList;
import ph5.n0;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a */
    public static final c f13069a = new c();

    public final String a(kb0 kb0Var) {
        LinkedList linkedList;
        fk fkVar;
        LinkedList linkedList2;
        t7 t7Var;
        dc0 dc0VarE = kb0Var.e();
        g gVar = dc0VarE != null ? dc0VarE.f239300w[3] ? dc0VarE.f239286f : g.f181695b : null;
        if (gVar == null) {
            return null;
        }
        try {
            sl from = new sl().parseFrom(gVar.g());
            from.getClass();
            dm dmVar = from.f244325k2[4] ? from.f244318g : new dm();
            if (dmVar == null || (linkedList = dmVar.f239359e) == null || (fkVar = (fk) n0.X(linkedList)) == null || (linkedList2 = fkVar.T) == null || (t7Var = (t7) n0.X(linkedList2)) == null) {
                return null;
            }
            return t7Var.f244545g[3] ? t7Var.f244544f : "";
        } catch (Exception e16) {
            m2.j("MicroMsg.TingPlayerCoreGenerator", "getFinderSpecAudioUrl Error: " + e16.getLocalizedMessage(), null);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(gf5.kb0 r6) {
        /*
            r5 = this;
            gf5.fz r0 = r6.d()
            int r0 = r0.f240146e
            r1 = 1
            r2 = 3
            if (r0 == r1) goto L5d
            r3 = 2
            if (r0 == r3) goto L57
            if (r0 == r2) goto L5d
            r4 = 4
            if (r0 == r4) goto L38
            r1 = 5
            if (r0 == r1) goto L36
            r1 = 7
            if (r0 == r1) goto L34
            switch(r0) {
                case 100: goto L5d;
                case 101: goto L1c;
                case 102: goto L5d;
                case 103: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L5d
        L1c:
            gf5.fz r0 = r6.d()
            gf5.f30 r0 = r0.m()
            boolean r0 = r0.f239822g
            if (r0 == 0) goto L29
            goto L5d
        L29:
            gf5.fz r6 = r6.d()
            gf5.f30 r6 = r6.m()
            boolean r6 = r6.f239821f
            goto L5d
        L34:
            r2 = r3
            goto L5d
        L36:
            r2 = r1
            goto L5d
        L38:
            java.lang.String r0 = r5.a(r6)
            gf5.cc0 r6 = r6.c()
            int r6 = r6.f238927m
            if (r6 != r1) goto L34
            r6 = 0
            if (r0 == 0) goto L53
            int r0 = r0.length()
            if (r0 <= 0) goto L4f
            r0 = r1
            goto L50
        L4f:
            r0 = r6
        L50:
            if (r0 != r1) goto L53
            goto L54
        L53:
            r1 = r6
        L54:
            if (r1 == 0) goto L34
            goto L5d
        L57:
            gf5.dc0 r6 = r6.e()
            boolean r6 = r6.f239289i
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: b84.c.b(gf5.kb0):int");
    }
}
