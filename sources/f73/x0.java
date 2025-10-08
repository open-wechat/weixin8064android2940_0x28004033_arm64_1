package f73;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import sf2.j5;

/* loaded from: classes14.dex */
public final class x0 implements s64.a {

    /* renamed from: a */
    public final /* synthetic */ a1 f226575a;

    public x0(a1 a1Var) {
        this.f226575a = a1Var;
    }

    @Override // s64.a
    public void a(String mediaId, int i16, dm.n nVar) {
        j5 j5Var;
        s0 s0Var;
        j5 j5Var2;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        if (i16 != 0) {
            return;
        }
        boolean z16 = nVar instanceof dj2.m;
        a1 a1Var = this.f226575a;
        if (!z16) {
            if (!(nVar instanceof dj2.i)) {
                m2.e("FinderStreamVideoLoadStrategyMonitor", "onStart invalid task appear mediaId:".concat(mediaId), null);
                return;
            }
            dj2.i iVar = (dj2.i) nVar;
            a1Var.getClass();
            StringBuilder sb6 = new StringBuilder("onOnlinePlayTaskStart ");
            int i17 = iVar.V1;
            p0 p0VarF = a1Var.f(iVar.U1);
            StringBuilder sb7 = new StringBuilder();
            sb7.append((p0VarF == null || (j5Var = p0VarF.f226491a) == null) ? null : j42.w.c(j5Var, i17));
            sb7.append(iVar.O1);
            sb6.append(sb7.toString());
            sb6.append('}');
            m2.j("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
            return;
        }
        dj2.m mVar = (dj2.m) nVar;
        a1Var.getClass();
        p0 p0VarF2 = a1Var.f(mVar.W1);
        if (p0VarF2 != null) {
            int i18 = mVar.f211932b2;
            o0 o0Var = p0VarF2.f226492b;
            o0Var.f226471d = i18;
            j5 j5Var3 = p0VarF2.f226491a;
            o0Var.a(j42.w.h(j5Var3, false, 1, null));
            o0Var.f226473f = mVar.V1.g();
            r0 r0Var = p0VarF2.f226493c;
            r0Var.getClass();
            String str = mVar.Z1;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            r0Var.f226540a = str;
            r0 r0Var2 = p0VarF2.f226493c;
            String field_fullpath = mVar.field_fullpath;
            kotlin.jvm.internal.o.f(field_fullpath, "field_fullpath");
            r0Var2.getClass();
            r0Var2.f226541b = field_fullpath;
            dj2.k kVar = mVar.f211933c2;
            if (kVar == dj2.k.f211924e) {
                s0 s0Var2 = p0VarF2.f226497g;
                s0Var2.f226552a = true;
                long j16 = mVar.f214971x;
                t0 t0Var = s0Var2.f226555d;
                t0Var.f226557a = j16;
                t0Var.f226558b = mVar.M1;
            } else if (kVar == dj2.k.f211925f && (s0Var = p0VarF2.f226498h) != null) {
                s0Var.f226552a = true;
                long j17 = mVar.f214971x;
                t0 t0Var2 = s0Var.f226555d;
                t0Var2.f226557a = j17;
                t0Var2.f226558b = mVar.M1;
            }
            a1Var.f226354i.add(new v0(j5Var3, mediaId, mVar));
            StringBuilder sb8 = new StringBuilder("onPreloadStart ");
            int i19 = mVar.f211932b2;
            p0 p0VarF3 = a1Var.f(mVar.W1);
            StringBuilder sb9 = new StringBuilder();
            sb9.append((p0VarF3 == null || (j5Var2 = p0VarF3.f226491a) == null) ? null : j42.w.c(j5Var2, i19));
            sb9.append(mVar.k());
            sb8.append(sb9.toString());
            sb8.append(" stage:");
            sb8.append(mVar.f211933c2);
            m2.j("FinderStreamVideoLoadStrategyMonitor", sb8.toString(), null);
        }
    }

    @Override // s64.a
    public void b(String mediaId, int i16, dm.n task, dm.g gVar) {
        Object objPrevious;
        Object objPrevious2;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        if (i16 != 0) {
            return;
        }
        boolean z16 = gVar instanceof dm.c;
        a1 a1Var = this.f226575a;
        if (!z16) {
            if (!(gVar instanceof dm.b)) {
                m2.e("FinderStreamVideoLoadStrategyMonitor", "onComplete invalid task appear mediaId:".concat(mediaId), null);
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = a1Var.f226354i;
            ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (kotlin.jvm.internal.o.b(((v0) objPrevious).f226568b, mediaId)) {
                        break;
                    }
                }
            }
            v0 v0Var = (v0) objPrevious;
            if (v0Var == null) {
                return;
            }
            StringBuilder sb6 = new StringBuilder("onOnlinePlayTaskComplete ");
            dj2.i iVar = task instanceof dj2.i ? (dj2.i) task : null;
            sb6.append(a1Var.d(iVar != null ? iVar.V1 : -999, v0Var.f226567a));
            sb6.append(" stage:");
            sb6.append(v0Var.f226569c.f211933c2);
            m2.s("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = a1Var.f226354i;
        ListIterator listIterator2 = copyOnWriteArrayList2.listIterator(copyOnWriteArrayList2.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                objPrevious2 = null;
                break;
            } else {
                objPrevious2 = listIterator2.previous();
                if (kotlin.jvm.internal.o.b(((v0) objPrevious2).f226568b, mediaId)) {
                    break;
                }
            }
        }
        v0 v0Var2 = (v0) objPrevious2;
        if (v0Var2 != null && (task instanceof dj2.m)) {
            dj2.m mVar = (dj2.m) task;
            dj2.k kVar = mVar.f211933c2;
            dj2.k kVar2 = dj2.k.f211924e;
            j5 j5Var = v0Var2.f226567a;
            if (kVar == kVar2) {
                p0 p0VarF = a1Var.f(j5Var.getItemId());
                s0 s0Var = p0VarF != null ? p0VarF.f226497g : null;
                if (s0Var != null) {
                    s0Var.f226553b = true;
                }
            } else if (kVar == dj2.k.f211925f) {
                p0 p0VarF2 = a1Var.f(j5Var.getItemId());
                s0 s0Var2 = p0VarF2 != null ? p0VarF2.f226498h : null;
                if (s0Var2 != null) {
                    s0Var2.f226553b = true;
                }
            }
            m2.s("FinderStreamVideoLoadStrategyMonitor", "onPreloadComplete " + a1Var.d(mVar.f211932b2, j5Var) + " stage:" + v0Var2.f226569c.f211933c2, null);
        }
    }

    @Override // s64.a
    public void c(String mediaId, int i16, dm.g gVar) {
        Object objPrevious;
        Object objPrevious2;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        if (i16 == 0 || i16 == -21007 || i16 == -21008) {
            boolean z16 = gVar instanceof dm.c;
            a1 a1Var = this.f226575a;
            if (z16) {
                CopyOnWriteArrayList copyOnWriteArrayList = a1Var.f226354i;
                ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious2 = null;
                        break;
                    } else {
                        objPrevious2 = listIterator.previous();
                        if (kotlin.jvm.internal.o.b(((v0) objPrevious2).f226568b, mediaId)) {
                            break;
                        }
                    }
                }
                v0 v0Var = (v0) objPrevious2;
                if (v0Var == null) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder("onPreloadStop ");
                dj2.m mVar = v0Var.f226569c;
                sb6.append(a1Var.d(mVar.f211932b2, v0Var.f226567a));
                sb6.append(" stage:");
                sb6.append(mVar.f211933c2);
                m2.j("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
                return;
            }
            if (!(gVar instanceof dm.b)) {
                m2.e("FinderStreamVideoLoadStrategyMonitor", "onStop invalid task appear mediaId:".concat(mediaId), null);
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = a1Var.f226354i;
            ListIterator listIterator2 = copyOnWriteArrayList2.listIterator(copyOnWriteArrayList2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator2.previous();
                    if (kotlin.jvm.internal.o.b(((v0) objPrevious).f226568b, mediaId)) {
                        break;
                    }
                }
            }
            v0 v0Var2 = (v0) objPrevious;
            if (v0Var2 == null) {
                return;
            }
            StringBuilder sb7 = new StringBuilder("onOnlinePlayTaskStop ");
            dj2.m mVar2 = v0Var2.f226569c;
            sb7.append(a1Var.d(mVar2.f211932b2, v0Var2.f226567a));
            sb7.append(" stage:");
            sb7.append(mVar2.f211933c2);
            m2.j("FinderStreamVideoLoadStrategyMonitor", sb7.toString(), null);
        }
    }

    @Override // s64.a
    public void f(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }
}
