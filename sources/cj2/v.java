package cj2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import rg0.j1;
import wq4.q11;
import wq4.w71;

/* loaded from: classes2.dex */
public final class v implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f24178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f24179b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f24180c;

    public v(w wVar, d0 d0Var, di5.l lVar) {
        this.f24178a = wVar;
        this.f24179b = d0Var;
        this.f24180c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        w71 w71Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        di5.l lVar = this.f24180c;
        d0 d0Var = this.f24179b;
        w wVar = this.f24178a;
        ReentrantLock reentrantLock = wVar.f24110q;
        Condition condition = wVar.f24111r;
        c0 c0Var = wVar.f24114u;
        reentrantLock.lock();
        try {
            int i16 = fVar.f66520a;
            x xVar = wVar.f24112s;
            int i17 = wVar.f24094a;
            String str = wVar.f24096c;
            if (i16 != 0 || fVar.f66521b != 0) {
                wVar.e(true, "preloadFail");
                m2.e(str, "onCgiBack: tabType=" + i17 + " preload fail! errType=" + fVar.f66520a + " errCode=" + fVar.f66521b + " cache=" + xVar, null);
            } else if (((q11) fVar.f66523d).getList(1).isEmpty()) {
                m2.e(str, "onCgiBack: tabType=" + i17 + " preload fail! list is empty! cache=" + xVar, null);
            } else {
                w.z(wVar, fVar, d0Var);
                w71 w71Var2 = (w71) ((q11) fVar.f66523d).getCustom(4);
                Integer numValueOf = w71Var2 != null ? Integer.valueOf(w71Var2.getInteger(0)) : null;
                q11 q11Var = (q11) fVar.f66523d;
                if (q11Var != null && (w71Var = (w71) q11Var.getCustom(4)) != null) {
                    int integer = w71Var.getInteger(1);
                    bv4.m mVarC = bv4.n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((ap.i) mVarC).f8374h = Integer.valueOf(integer);
                }
                j1.u().d().x(y2.USERINFO_FINDER_LBS_SAMECITY_SWITCH_CONFIG_INT_SYNC, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                m2.j(str, "onCgiBack: tabType=" + i17 + " preload successfully! cityConfig=" + numValueOf + " size=" + ((q11) fVar.f66523d).getList(1).size() + " cache=" + xVar + " expired time/second=" + wVar.C, null);
            }
            wVar.y(d0Var, fVar.f66520a);
            lVar.invoke(e0.f24066g);
            c0Var.f24042a = false;
            c0Var.f24043b = d0Var;
            condition.signalAll();
            reentrantLock.unlock();
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            wVar.y(d0Var, fVar.f66520a);
            lVar.invoke(e0.f24066g);
            c0Var.f24042a = false;
            c0Var.f24043b = d0Var;
            condition.signalAll();
            reentrantLock.unlock();
            throw th6;
        }
    }
}
