package ir0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class f0 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f272107d;

    /* renamed from: e, reason: collision with root package name */
    public final List f272108e;

    /* renamed from: f, reason: collision with root package name */
    public final i f272109f;

    /* renamed from: g, reason: collision with root package name */
    public final j f272110g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f272111h;

    public f0(x0 scope, List tabs, i dataProvider, j jVar) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(tabs, "tabs");
        kotlin.jvm.internal.o.g(dataProvider, "dataProvider");
        this.f272107d = scope;
        this.f272108e = tabs;
        this.f272109f = dataProvider;
        this.f272110g = jVar;
        this.f272111h = new LinkedHashMap();
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object any) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(any, "any");
        d0 d0Var = ((e0) any).f272100a;
        synchronized (d0Var) {
            try {
                Result.Companion companion = Result.INSTANCE;
                q2 q2Var = d0Var.f272094m;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                d0Var.f272094m = null;
                Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        container.removeView(d0Var);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f272108e.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object any) {
        d0 d0Var;
        kotlin.jvm.internal.o.g(any, "any");
        e0 e0Var = any instanceof e0 ? (e0) any : null;
        if (e0Var == null || (d0Var = e0Var.f272100a) == null) {
            return -2;
        }
        long tabID = d0Var.getTabID();
        Iterator it = this.f272108e.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((hi3.q) it.next()).f261971a == tabID) {
                break;
            }
            i16++;
        }
        Integer numValueOf = Integer.valueOf(i16);
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        if (num != null) {
            return num.intValue();
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        return ((hi3.q) this.f272108e.get(i16)).f261972b;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        e0 e0Var = (e0) ((LinkedHashMap) this.f272111h).get(Long.valueOf(((hi3.q) this.f272108e.get(i16)).f261971a));
        if (e0Var == null) {
            Context context = container.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            e0Var = new e0(new d0(context, this.f272107d, (hi3.q) this.f272108e.get(i16), this.f272109f, this.f272110g));
            this.f272111h.put(Long.valueOf(((hi3.q) this.f272108e.get(i16)).f261971a), e0Var);
        }
        container.addView(e0Var.f272100a);
        d0 d0Var = e0Var.f272100a;
        synchronized (d0Var) {
            d0Var.f272091g.setVisibility(0);
            d0Var.f272092h.setVisibility(8);
            d0Var.f272094m = kotlinx.coroutines.l.d(d0Var.f272088d, null, null, new w(d0Var, null), 3, null);
        }
        return e0Var;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object any) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(any, "any");
        return kotlin.jvm.internal.o.b(view, ((e0) any).f272100a);
    }
}
