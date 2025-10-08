package nh;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public class u1 implements vd5.g {

    /* renamed from: a */
    public final /* synthetic */ v1 f311398a;

    public u1(v1 v1Var) {
        this.f311398a = v1Var;
    }

    @Override // zd5.a
    public void a(de5.l lVar) {
        this.f311398a.f311415a.a(lVar);
    }

    @Override // zd5.a
    public void b(de5.l lVar) {
        this.f311398a.f311415a.b(lVar);
    }

    @Override // zd5.a
    public void c(de5.l lVar) {
        v1 v1Var = this.f311398a;
        v1Var.f311415a.c(lVar);
        v1Var.f311416b.w(i(lVar), lVar.hashCode());
    }

    @Override // zd5.a
    public void d(de5.l lVar) {
        v1 v1Var = this.f311398a;
        v1Var.f311415a.d(lVar);
        v1Var.f311416b.x(i(lVar), lVar.hashCode());
    }

    @Override // zd5.a
    public void e(de5.l lVar, long j16, long j17) {
        v1 v1Var = this.f311398a;
        v1Var.f311415a.e(lVar, j16, j17);
        v1Var.f311416b.w(i(lVar), lVar.hashCode());
    }

    @Override // zd5.a
    public void f(de5.l lVar) {
        this.f311398a.f311415a.f(lVar);
    }

    @Override // zd5.a
    public void g(de5.l lVar) {
        v1 v1Var = this.f311398a;
        v1Var.f311415a.g(lVar);
        y1 y1Var = v1Var.f311416b;
        lVar.hashCode();
        y1Var.getClass();
    }

    @Override // de5.a
    public boolean h(String str) {
        return this.f311398a.f311415a.h(str);
    }

    public final String i(de5.l lVar) {
        yg.f fVar = (yg.f) ((ConcurrentHashMap) this.f311398a.f311416b.f436381c).get(Integer.valueOf(lVar.hashCode()));
        if (fVar != null) {
            return fVar.f436365e;
        }
        Object obj = lVar.f210811o;
        if (obj instanceof sd5.g) {
            obj = ((sd5.g) obj).f354962d;
            if (!(obj instanceof kotlinx.coroutines.m1)) {
                String name = obj.getClass().getName();
                l("ERR2", name);
                return "ERR2-".concat(name);
            }
        }
        if (obj == null || !(obj instanceof kotlinx.coroutines.m1)) {
            return lVar.getKey();
        }
        String strK = k(obj);
        if (strK != null) {
            return strK;
        }
        String name2 = obj.getClass().getName();
        l("ERR1", name2);
        return "ERR1-".concat(name2);
    }

    @Override // vd5.g
    public void j() {
        this.f311398a.f311415a.j();
    }

    public final String k(Object obj) {
        vh5.e callerFrame;
        if ((obj instanceof vh5.e) && (callerFrame = ((vh5.e) obj).getCallerFrame()) != null) {
            return k(callerFrame);
        }
        if (obj instanceof Continuation) {
            return obj.getClass().getName();
        }
        return null;
    }

    public final String l(String str, String str2) {
        if (str2.contains(".DispatchedContinuation") && nl.o.k(10)) {
            Throwable th6 = new Throwable();
            String string = "";
            for (StackTraceElement stackTraceElement : th6.getStackTrace()) {
                if (!stackTraceElement.getClassName().contains(y1.class.getName())) {
                    string = stackTraceElement.toString();
                }
            }
            zn.a.a(1, "statTask", th6, null, "coroutineName", str, str2, string);
        }
        return str2;
    }
}
