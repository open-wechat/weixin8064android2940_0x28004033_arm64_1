package ug0;

import android.content.Context;
import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import androidx.lifecycle.y;
import bv4.w;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import ph5.d0;

/* loaded from: classes9.dex */
public abstract class o extends w implements m1, y {

    /* renamed from: f */
    public p f372763f;

    /* renamed from: g */
    public r f372764g;

    /* renamed from: d */
    public final oh5.g f372761d = oh5.h.a(n.f372760d);

    /* renamed from: e */
    public final oh5.g f372762e = oh5.h.a(new m(this));

    /* renamed from: h */
    public final HashSet f372765h = new HashSet();

    /* renamed from: i */
    public final Boolean[] f372766i = {Boolean.FALSE};

    public void Ba() {
    }

    public String aa() {
        return "MicroMsg.Mvvm.MvvmPlugin";
    }

    public final ft4.f da() {
        requireAccountInitialized();
        p pVar = this.f372763f;
        ft4.f fVar = pVar != null ? pVar.f372767f : null;
        if (fVar instanceof ft4.f) {
            return fVar;
        }
        return null;
    }

    public final LifecycleScope fa() {
        requireAccountInitialized();
        r rVar = this.f372764g;
        if (rVar != null) {
            return (LifecycleScope) ((oh5.n) rVar.f372770f).getValue();
        }
        return null;
    }

    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
    }

    @Override // androidx.lifecycle.y
    public final androidx.lifecycle.o getLifecycle() {
        return (s) ((oh5.n) this.f372762e).getValue();
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public final l1 getViewModel() {
        return (l1) ((oh5.n) this.f372761d).getValue();
    }

    public void ma(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // bv4.w
    public final void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(aa(), "onAccountInitialized start", null);
        ya(context);
        HashSet hashSet = this.f372765h;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((g) it.next()).F3(context);
        }
        m2.j(aa(), "onAccountInitialized before end", null);
        ma(context);
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ((g) it5.next()).D3(context);
        }
        m2.j(aa(), "onAccountInitialized init end", null);
        ((s) ((oh5.n) this.f372762e).getValue()).d();
        sa(context);
        Iterator it6 = hashSet.iterator();
        while (it6.hasNext()) {
            ((g) it6.next()).E3(context);
        }
        m2.j(aa(), "onAccountInitialized after end", null);
    }

    @Override // bv4.w
    public final void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f372766i[0].booleanValue()) {
            synchronized (this.f372766i) {
                if (this.f372766i[0].booleanValue()) {
                    Iterator it = this.f372765h.iterator();
                    while (it.hasNext()) {
                        ((g) it.next()).G3();
                    }
                    this.f372765h.clear();
                    Ba();
                    getViewModel().a();
                    ((s) ((oh5.n) this.f372762e).getValue()).e();
                    m2.j(aa(), "onAccountRelease", null);
                    this.f372766i[0] = Boolean.FALSE;
                }
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!this.f372766i[0].booleanValue()) {
            synchronized (this.f372766i) {
                if (!this.f372766i[0].booleanValue()) {
                    HashSet<Class> hashSet = new HashSet();
                    ga(hashSet);
                    String strAa = aa();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("create component:");
                    ArrayList arrayList = new ArrayList(d0.q(hashSet, 10));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Class) it.next()).getName());
                    }
                    sb6.append(arrayList);
                    m2.j(strAa, sb6.toString(), null);
                    for (Class modelClass : hashSet) {
                        kotlin.jvm.internal.o.g(modelClass, "modelClass");
                        if (!g.class.isAssignableFrom(modelClass)) {
                            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
                        }
                        c1 c1VarA = new j1(getViewModel(), new e(this)).a(modelClass);
                        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                        g gVar = (g) c1VarA;
                        this.f372765h.add(gVar);
                        if (gVar instanceof p) {
                            this.f372763f = (p) gVar;
                        }
                        if (gVar instanceof r) {
                            this.f372764g = (r) gVar;
                        }
                    }
                    this.f372766i[0] = Boolean.TRUE;
                }
            }
        }
        m2.j(aa(), "doCreate start", null);
        Iterator it5 = this.f372765h.iterator();
        while (it5.hasNext()) {
            ((g) it5.next()).getClass();
        }
        m2.j(aa(), "doCreate before end", null);
        Iterator it6 = this.f372765h.iterator();
        while (it6.hasNext()) {
            ((g) it6.next()).A3(context);
        }
        m2.j(aa(), "doCreate end", null);
        Iterator it7 = this.f372765h.iterator();
        while (it7.hasNext()) {
            ((g) it7.next()).getClass();
        }
        m2.j(aa(), "doCreate after end", null);
    }

    public void sa(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public void ya(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }
}
