package fk2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderMultiTaskRouterUI;
import com.tencent.mm.plugin.finder.ui.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.a8;
import java.util.ArrayList;
import java.util.Set;
import pp2.i9;

/* loaded from: classes2.dex */
public final class u1 implements rj {

    /* renamed from: a, reason: collision with root package name */
    public s1 f230655a = s1.f230612s;

    /* renamed from: b, reason: collision with root package name */
    public boolean f230656b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f230657c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.service.l3 f230658d;

    public u1(AppCompatActivity appCompatActivity, com.tencent.mm.plugin.finder.service.l3 l3Var) {
        this.f230657c = appCompatActivity;
        this.f230658d = l3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(String lifecycle) {
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        int iHashCode = lifecycle.hashCode();
        boolean z16 = false;
        AppCompatActivity finder = this.f230657c;
        switch (iHashCode) {
            case -1340212393:
                if (lifecycle.equals("onPause")) {
                    this.f230655a = s1.f230612s;
                    this.f230656b = false;
                    break;
                }
                break;
            case -918269635:
                if (lifecycle.equals("onNewIntent")) {
                    this.f230655a = s1.f230614u;
                    break;
                }
                break;
            case 94292548:
                if (lifecycle.equals("onScreenOff")) {
                    this.f230655a = s1.f230615v;
                    break;
                }
                break;
            case 1046116283:
                if (lifecycle.equals("onCreate")) {
                    this.f230655a = (finder.getIntent().getFlags() & 1048576) > 0 ? s1.f230612s : s1.f230613t;
                    break;
                }
                break;
            case 1463983852:
                if (lifecycle.equals("onResume") && !this.f230656b) {
                    this.f230656b = true;
                    com.tencent.mm.plugin.finder.service.l3 l3Var = this.f230658d;
                    int size = l3Var.f118685r.size();
                    Set set = l3Var.f118685r;
                    if (size == 2) {
                        kotlin.jvm.internal.o.f(set, "<get-foregroundFinderActivity>(...)");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : set) {
                            if (obj instanceof FinderMultiTaskRouterUI) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            z16 = true;
                        }
                    }
                    if (set.size() == 1 || z16 || (kotlin.jvm.internal.o.b(finder.getClass(), FinderHomeAffinityUI.class) && this.f230655a == s1.f230614u)) {
                        if (z16) {
                            this.f230655a = s1.f230616w;
                        }
                        v1 v1Var = v1.f230666a;
                        v1Var.a(s1.f230611r);
                        v1Var.a(this.f230655a);
                        if (this.f230655a == s1.f230612s) {
                            kotlin.jvm.internal.o.g(finder, "finder");
                            ((a8) ((i9) bv4.n0.c(i9.class))).Pa(3, null);
                            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(finder, "special_enter_source", Integer.valueOf(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ga()));
                            if (((Number) ((o32.g) ((oh5.n) a20.f119280wb).getValue()).p()).intValue() == 1) {
                                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", "switch multi task sessionId " + ((jz) d05.z.f207384a.a(finder).a(jz.class)).f126833p, null);
                                ah0.v.T(50L, new t1(finder));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
