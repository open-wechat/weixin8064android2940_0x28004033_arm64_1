package urgen.ur_0025;

import b94.c0;
import b94.d0;
import b94.e2;
import b94.k2;
import b94.l3;
import b94.n1;
import b94.o1;
import b94.p1;
import b94.s1;
import b94.t1;
import b94.t2;
import b94.x0;
import b94.y0;
import com.tencent.live.TXLivePluginDef;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.WeakPtr;
import g74.a;
import gf5.bc0;
import h84.l;
import i84.m;
import j84.i;
import k84.j;
import kotlin.Metadata;
import l84.v;
import m84.r;
import n84.b;
import n84.d;
import n84.e;
import n84.f;
import n84.o;
import n84.t;
import o84.k;
import oh5.n;
import t84.c;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007\u00a8\u0006\r"}, d2 = {"Lurgen/ur_0025/URS_73DF;", "", "()V", "UR_0832", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_5F0B", "UR_7C3B", "UR_7D86", TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, "", "UR_D7F3", "UR_DB60", "UR_FB8A", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class URS_73DF {
    public static final URS_73DF INSTANCE = new URS_73DF();

    private URS_73DF() {
    }

    public static final BaseObjectDef UR_0832() {
        e2 e2VarF;
        k kVar = new k();
        a aVar = a.f236592i;
        l lVar = new l(aVar, null);
        m mVar = new m(aVar);
        n1 n1VarA = p1.f13486e.a(bc0.FinderAudio, "finderAudio", kVar, lVar, mVar);
        lVar.g0(n1VarA);
        mVar.g0(n1VarA);
        t1.f13502a = lVar;
        l3 l3Var = n1VarA != null ? (l3) UR_882D.UR_F14F(((p1) n1VarA).getCppPointer()) : null;
        if (l3Var != null && (e2VarF = kVar.F()) != null) {
            UR_C8FE.UR_13AB(((k2) e2VarF).getCppPointer(), l3Var);
        }
        return n1VarA;
    }

    public static final BaseObjectDef UR_5F0B() {
        return p1.f13486e.a(bc0.TingMusic, "TingMusic", new c(), null, null);
    }

    public static final BaseObjectDef UR_7C3B() {
        bc0 bc0Var = bc0.QuickPlay;
        d dVar = d.f309407a;
        o oVar = new o(bc0Var, dVar);
        l lVar = new l(dVar.m(), dVar);
        m mVar = new m(dVar.m());
        n1 n1VarA = p1.f13486e.a(bc0Var, "QuickPlay", oVar, lVar, mVar);
        lVar.g0(n1VarA);
        mVar.g0(n1VarA);
        return n1VarA;
    }

    public static final BaseObjectDef UR_7D86(int identifier) {
        e2 e2VarF;
        bc0 bc0VarA = bc0.a(identifier);
        kotlin.jvm.internal.o.d(bc0VarA);
        int iOrdinal = bc0VarA.ordinal();
        g84.c cVar = n84.c.f309406a;
        g84.c cVar2 = e.f309408a;
        g84.c cVar3 = t.f309424a;
        g84.c cVar4 = d.f309407a;
        g84.c cVar5 = b.f309405a;
        g84.c cVar6 = f.f309409a;
        g84.c cVar7 = n84.a.f309404a;
        g84.c cVar8 = iOrdinal != 0 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 7 ? iOrdinal != 8 ? iOrdinal != 9 ? cVar : cVar2 : cVar3 : cVar4 : cVar5 : cVar6 : cVar7;
        if (cVar8.p() != t2.f13508m) {
            o oVar = new o(bc0VarA, cVar8);
            l lVar = new l(cVar8.m(), cVar8);
            m mVar = new m(cVar8.m());
            n1 n1VarA = p1.f13486e.a(bc0VarA, bc0VarA.name(), oVar, lVar, mVar);
            lVar.g0(n1VarA);
            mVar.g0(n1VarA);
            if (cVar8.o()) {
                l3 l3Var = n1VarA != null ? (l3) UR_882D.UR_F14F(((p1) n1VarA).getCppPointer()) : null;
                if (l3Var != null && (e2VarF = oVar.F()) != null) {
                    UR_C8FE.UR_13AB(((k2) e2VarF).getCppPointer(), l3Var);
                }
            }
            return n1VarA;
        }
        int iOrdinal2 = bc0VarA.ordinal();
        if (iOrdinal2 == 0) {
            cVar = cVar7;
        } else if (iOrdinal2 == 3) {
            cVar = cVar6;
        } else if (iOrdinal2 == 4) {
            cVar = cVar5;
        } else if (iOrdinal2 == 7) {
            cVar = cVar4;
        } else if (iOrdinal2 == 8) {
            cVar = cVar3;
        } else if (iOrdinal2 == 9) {
            cVar = cVar2;
        }
        s1 s1Var = new s1();
        s1Var.q(bc0VarA);
        s1Var.a1(bc0VarA.name());
        s1Var.J0(cVar.p());
        o1 o1Var = p1.f13486e;
        n1 n1Var = (n1) UR_882D.UR_C4D2(s1Var);
        WeakPtr weakPtr = new WeakPtr(n1Var);
        j jVar = new j(cVar, weakPtr);
        if (n1Var != null) {
            UR_882D.UR_9C0B(((p1) n1Var).getCppPointer(), jVar);
        }
        i iVar = new i(cVar, weakPtr);
        if (n1Var != null) {
            UR_882D.UR_4F23(((p1) n1Var).getCppPointer(), iVar);
        }
        v vVar = new v(cVar, weakPtr);
        if (n1Var == null) {
            return n1Var;
        }
        UR_882D.UR_99D2(((p1) n1Var).getCppPointer(), vVar);
        return n1Var;
    }

    public static final BaseObjectDef UR_D7F3() {
        e2 e2VarO0;
        e2 e2VarO02;
        x0 x0VarU1;
        r rVar = new r();
        a aVar = a.f236590g;
        l lVar = new l(aVar, null);
        m mVar = new m(aVar);
        n1 n1VarA = p1.f13486e.a(bc0.TingChatRoom, "chatRoom", rVar, lVar, mVar);
        lVar.g0(n1VarA);
        mVar.g0(n1VarA);
        if (n1VarA != null && (e2VarO02 = ((p1) n1VarA).o0()) != null && (x0VarU1 = ((k2) e2VarO02).u1()) != null) {
            ((y0) x0VarU1).g0(mVar);
        }
        if (n1VarA != null && (e2VarO0 = ((p1) n1VarA).o0()) != null) {
            k2 k2Var = (k2) e2VarO0;
            UR_C8FE.UR_45D3(k2Var.getCppPointer());
            c0 c0VarT1 = k2Var.t1();
            if (c0VarT1 != null) {
                UR_5D5A.UR_C203(((d0) c0VarT1).getCppPointer(), (m84.t) ((n) m84.t.f303583e).getValue());
            }
        }
        t1.f13502a = lVar;
        return n1VarA;
    }

    public static final BaseObjectDef UR_DB60() {
        e2 e2VarO0;
        x0 x0VarU1;
        bc0 bc0Var = bc0.TingMusic;
        t tVar = t.f309424a;
        u84.c cVar = new u84.c(tVar);
        l lVar = new l(tVar.m(), null, 2, null);
        m mVar = new m(tVar.m());
        n1 n1VarA = p1.f13486e.a(bc0Var, "TingMusic", cVar, lVar, mVar);
        lVar.g0(n1VarA);
        mVar.g0(n1VarA);
        if (n1VarA != null && (e2VarO0 = ((p1) n1VarA).o0()) != null && (x0VarU1 = ((k2) e2VarO0).u1()) != null) {
            ((y0) x0VarU1).g0(mVar);
        }
        t1.f13502a = lVar;
        return n1VarA;
    }

    public static final BaseObjectDef UR_FB8A() {
        e2 e2VarO0;
        x0 x0VarU1;
        p84.b bVar = new p84.b();
        a aVar = a.f236589f;
        l lVar = new l(aVar, null);
        m mVar = new m(aVar);
        n1 n1VarA = p1.f13486e.a(bc0.AudioRadio, "radioChannel", bVar, lVar, mVar);
        lVar.g0(n1VarA);
        mVar.g0(n1VarA);
        if (n1VarA != null && (e2VarO0 = ((p1) n1VarA).o0()) != null && (x0VarU1 = ((k2) e2VarO0).u1()) != null) {
            ((y0) x0VarU1).g0(mVar);
        }
        t1.f13502a = lVar;
        return n1VarA;
    }
}
