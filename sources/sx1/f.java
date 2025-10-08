package sx1;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import mx1.k;
import rz.m;
import tx1.c0;
import tx1.p0;
import tx1.q;
import tx1.t;
import ux1.y;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a */
    public WeakReference f359478a;

    /* renamed from: b */
    public fx1.d f359479b;

    /* renamed from: c */
    public vx1.g f359480c;

    /* renamed from: d */
    public vx1.g f359481d;

    /* renamed from: e */
    public vx1.g f359482e;

    public final void a(FragmentActivity activity, Fragment fragment, long j16, int i16) {
        p0 p0Var;
        p0 p0Var2;
        p0 p0Var3;
        String name = fragment.getClass().getName();
        String strH = fx1.b.h(name);
        vx1.g gVar = this.f359480c;
        if (gVar != null) {
            if (gVar == null) {
                o.o("statyTimeStatic");
                throw null;
            }
            if (o.b(gVar.f387079b, strH)) {
                vx1.g gVar2 = this.f359480c;
                if (gVar2 == null) {
                    o.o("statyTimeStatic");
                    throw null;
                }
                gVar2.f387082e = System.currentTimeMillis();
                vx1.g gVar3 = this.f359480c;
                if (gVar3 == null) {
                    o.o("statyTimeStatic");
                    throw null;
                }
                gVar3.f387080c = gVar3.f387082e - gVar3.f387081d;
                gVar3.f387083f = fx1.b.e();
                vx1.g gVar4 = this.f359480c;
                if (gVar4 == null) {
                    o.o("statyTimeStatic");
                    throw null;
                }
                gVar4.f387084g = "143";
                gVar4.f387091n = ay1.c.g().f10301g;
                vx1.g gVar5 = this.f359480c;
                if (gVar5 == null) {
                    o.o("statyTimeStatic");
                    throw null;
                }
                gVar5.f387093p = ay1.c.g().f10302h;
                vx1.e eVar = vx1.f.f387077a;
                vx1.g gVar6 = this.f359480c;
                if (gVar6 == null) {
                    o.o("statyTimeStatic");
                    throw null;
                }
                eVar.a(gVar6);
            }
        }
        if (d(name)) {
            y yVar = y.f376797a;
            o.g(activity, "activity");
            px1.g gVar7 = y.f376805i;
            gVar7.getClass();
            String name2 = fragment.getClass().getName();
            int iHashCode = name2.hashCode();
            if (iHashCode != -1817116115) {
                if (iHashCode != 839202232) {
                    if (iHashCode == 1218751173 && name2.equals("com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment") && (p0Var3 = gVar7.f331670a) != null) {
                        ((q) p0Var3).d();
                    }
                } else if (name2.equals("com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment") && (p0Var2 = gVar7.f331671b) != null) {
                    ((t) p0Var2).d();
                }
            } else if (name2.equals("com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment") && (p0Var = gVar7.f331672c) != null) {
                ((c0) p0Var).d();
            }
        } else if (o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderLbsTabFragment", name)) {
            y.l(activity, fragment, j16, i16);
        }
        fx1.d dVar = this.f359479b;
        if (dVar != null) {
            ((k) dVar).e(activity, name, fragment.hashCode(), j16, true);
        }
    }

    public final void b(FragmentActivity activity, Fragment fragment, long j16, int i16) {
        this.f359478a = new WeakReference(fragment);
        String name = fragment.getClass().getName();
        vx1.g gVar = new vx1.g(null, null, 0L, 0L, 0L, null, null, 0, false, null, null, null, false, 0, false, 0, 0, null, 262143, null);
        this.f359480c = gVar;
        gVar.f387078a = by1.g.aa().ya();
        vx1.g gVar2 = this.f359480c;
        if (gVar2 == null) {
            o.o("statyTimeStatic");
            throw null;
        }
        gVar2.f387079b = fx1.b.h(name);
        vx1.g gVar3 = this.f359480c;
        if (gVar3 == null) {
            o.o("statyTimeStatic");
            throw null;
        }
        gVar3.f387081d = System.currentTimeMillis();
        vx1.g gVar4 = this.f359480c;
        if (gVar4 == null) {
            o.o("statyTimeStatic");
            throw null;
        }
        gVar4.f387084g = "143";
        ux1.j[] jVarArr = ux1.j.f376747d;
        gVar4.f387085h = 0;
        vx1.g gVar5 = this.f359481d;
        if (gVar5 != null) {
            if (gVar5 == null) {
                o.o("statyTimeStaticHome");
                throw null;
            }
            gVar5.f387087j = m.f350841a;
        }
        if (d(name)) {
            y yVar = y.f376797a;
            o.g(activity, "activity");
            px1.g gVar6 = y.f376805i;
            gVar6.getClass();
            String name2 = fragment.getClass().getName();
            int iHashCode = name2.hashCode();
            if (iHashCode != -1817116115) {
                if (iHashCode != 839202232) {
                    if (iHashCode == 1218751173 && name2.equals("com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment")) {
                        if (gVar6.f331670a == null) {
                            gVar6.f331670a = new q(activity);
                        }
                        p0 p0Var = gVar6.f331670a;
                        if (p0Var != null) {
                            ((q) p0Var).c();
                        }
                    }
                } else if (name2.equals("com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment")) {
                    if (gVar6.f331671b == null) {
                        gVar6.f331671b = new t(activity);
                    }
                    p0 p0Var2 = gVar6.f331671b;
                    if (p0Var2 != null) {
                        ((t) p0Var2).c();
                    }
                }
            } else if (name2.equals("com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment")) {
                if (gVar6.f331672c == null) {
                    gVar6.f331672c = new c0(activity);
                }
                p0 p0Var3 = gVar6.f331672c;
                if (p0Var3 != null) {
                    ((c0) p0Var3).c();
                }
            }
        } else if (o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderLbsTabFragment", name)) {
            y.h(activity, fragment, j16, i16);
        }
        fx1.d dVar = this.f359479b;
        if (dVar != null) {
            ((k) dVar).f(activity, fragment, name, fragment.hashCode(), j16, true);
        }
    }

    public final Fragment c(Activity activity) {
        Fragment fragmentA = y.a();
        if (fragmentA != null) {
            return fragmentA;
        }
        ux1.h hVar = y.f376802f;
        hVar.getClass();
        String name = activity != null ? activity.getClass().getName() : null;
        if (name != null && (o.b(name, "com.tencent.mm.plugin.finder.ui.FinderHomeUI") || o.b(name, "com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI") || o.b(name, "com.tencent.mm.plugin.finder.ui.FinderConversationUI"))) {
            return hVar.b(null, -1);
        }
        return null;
    }

    public final boolean d(String str) {
        return o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment", str) || o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment", str) || o.b("com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment", str);
    }

    public final void e(FragmentActivity activity, long j16, boolean z16) {
        o.g(activity, "activity");
        Fragment fragmentC = c(activity);
        if (fragmentC == null) {
            return;
        }
        if (z16) {
            b(activity, fragmentC, j16, 0);
        } else {
            a(activity, fragmentC, j16, 1);
        }
    }
}
