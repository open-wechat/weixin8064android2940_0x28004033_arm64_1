package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;

/* loaded from: classes4.dex */
public abstract class l {

    /* renamed from: a */
    public final String f161320a;

    /* renamed from: b */
    public final androidx.lifecycle.y f161321b;

    /* renamed from: c */
    public final View f161322c;

    /* renamed from: d */
    public final String f161323d;

    /* renamed from: e */
    public final String f161324e;

    /* renamed from: f */
    public kotlinx.coroutines.x0 f161325f;

    /* renamed from: g */
    public Object f161326g;

    /* renamed from: h */
    public boolean f161327h;

    /* renamed from: i */
    public boolean f161328i;

    /* renamed from: j */
    public List f161329j;

    /* renamed from: k */
    public boolean f161330k;

    /* renamed from: l */
    public boolean f161331l;

    /* renamed from: m */
    public final List f161332m;

    /* renamed from: n */
    public final kotlinx.coroutines.flow.i2 f161333n;

    public l(String str, androidx.lifecycle.y yVar, View view) {
        this.f161320a = str;
        this.f161321b = yVar;
        this.f161322c = view;
        StringBuilder sb6 = new StringBuilder("SnsAd.");
        sb6.append(str == null ? "component" : str);
        sb6.append('.');
        sb6.append(hashCode());
        String string = sb6.toString();
        this.f161323d = string;
        this.f161324e = string + ".dynamicad.living";
        this.f161327h = true;
        this.f161332m = new ArrayList();
        this.f161333n = h3.a(Boolean.FALSE);
    }

    public static final /* synthetic */ List b(l lVar) {
        SnsMethodCalculate.markStartTimeMs("access$getOnPreDrawListenerList$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        List list = lVar.f161332m;
        SnsMethodCalculate.markEndTimeMs("access$getOnPreDrawListenerList$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return list;
    }

    public final void c(f listener) {
        kotlinx.coroutines.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("addSafeOnPreDrawListener", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        kotlin.jvm.internal.o.g(listener, "listener");
        com.tencent.mm.sdk.platformtools.m2.j(this.f161323d, "addSafeOnPreDrawListener " + l(this.f161326g), null);
        ((ArrayList) this.f161332m).add(listener);
        Object obj = this.f161326g;
        SnsMethodCalculate.markStartTimeMs("triggerPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        View view = this.f161322c;
        if (view != null && (x0Var = this.f161325f) != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new j(this, view, obj, obj, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("triggerPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        if (view != null) {
            view.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("addSafeOnPreDrawListener", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public abstract void d(Object obj, boolean z16);

    public final void e(Object obj) {
        SnsMethodCalculate.markStartTimeMs("bindSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        List<l> list = this.f161329j;
        if (list != null) {
            for (l lVar : list) {
                StringBuilder sb6 = new StringBuilder("bindSubComponents ");
                sb6.append(lVar != null ? lVar.f161320a : null);
                sb6.append(" model = ");
                sb6.append(l(obj));
                com.tencent.mm.sdk.platformtools.m2.j(this.f161323d, sb6.toString(), null);
                lVar.f(obj);
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public final void f(Object obj) {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.o lifecycle2;
        SnsMethodCalculate.markStartTimeMs("bindView", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        if (obj == null) {
            SnsMethodCalculate.markEndTimeMs("bindView", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            return;
        }
        androidx.lifecycle.y yVar = this.f161321b;
        androidx.lifecycle.n nVarB = (yVar == null || (lifecycle2 = yVar.getLifecycle()) == null) ? null : lifecycle2.b();
        androidx.lifecycle.n nVar = androidx.lifecycle.n.DESTROYED;
        String str = this.f161323d;
        if (nVarB == nVar) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "bind view on DESTROYED!", null);
            SnsMethodCalculate.markEndTimeMs("bindView", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            return;
        }
        boolean zN = n(obj);
        com.tencent.mm.sdk.platformtools.m2.j(str, "componentExist " + zN + " name = " + this.f161320a + " model = " + l(obj), null);
        Object obj2 = this.f161326g;
        if (!zN) {
            SnsMethodCalculate.markStartTimeMs("resetSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            List list = this.f161329j;
            if (list != null) {
                Iterator it = new ph5.j1(list).iterator();
                while (true) {
                    ph5.i1 i1Var = (ph5.i1) it;
                    if (!i1Var.hasNext()) {
                        break;
                    }
                    l lVar = (l) i1Var.next();
                    lVar.s(lVar.f161326g);
                }
            }
            List list2 = this.f161329j;
            if (list2 != null) {
                ((ArrayList) list2).clear();
            }
            SnsMethodCalculate.markEndTimeMs("resetSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            s(obj2);
            SnsMethodCalculate.markEndTimeMs("bindView", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            return;
        }
        boolean zO = obj2 == null ? false : o(obj2, obj);
        boolean z16 = this.f161328i;
        View view = this.f161322c;
        boolean z17 = (z16 || view == null) ? false : true;
        if (!zO || z17 || view == null || this.f161327h) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "try bind isSameContent=" + zO + ", hasBindAfterDetach=" + this.f161328i + ", model=" + l(obj) + ", isReset=" + this.f161327h, null);
            kotlinx.coroutines.x0 x0Var = this.f161325f;
            if (x0Var != null) {
                kotlinx.coroutines.y0.c(x0Var, null);
            }
            this.f161325f = kotlinx.coroutines.y0.b();
            this.f161326g = obj;
            final g gVar = new g(this, obj);
            if (view != null) {
                if (view.isAttachedToWindow()) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "onViewAttachedToWindow in bind!: model = " + l(obj) + " v = " + view, null);
                    ((g3) this.f161333n).i(Boolean.TRUE);
                    SnsMethodCalculate.markStartTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                    SnsMethodCalculate.markEndTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                }
                if (!(!this.f161331l)) {
                    view = null;
                }
                if (view != null) {
                    this.f161331l = true;
                    view.addOnAttachStateChangeListener(gVar);
                }
            }
            if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
                if (!((this.f161330k || lifecycle.b() == nVar) ? false : true)) {
                    lifecycle = null;
                }
                if (lifecycle != null) {
                    this.f161330k = true;
                    lifecycle.a(new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$6
                        @Override // androidx.lifecycle.v
                        public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                            Object objI;
                            SnsMethodCalculate.markStartTimeMs("onStateChanged", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$6");
                            kotlin.jvm.internal.o.g(source, "source");
                            kotlin.jvm.internal.o.g(event, "event");
                            androidx.lifecycle.m mVar = androidx.lifecycle.m.ON_DESTROY;
                            l lVar2 = this.f160929d;
                            if (event == mVar) {
                                com.tencent.mm.sdk.platformtools.m2.j(lVar2.j(), "onStateChanged() ON_DESTROY", null);
                                SnsMethodCalculate.markStartTimeMs("access$setObserverHasSet$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                lVar2.f161330k = false;
                                SnsMethodCalculate.markEndTimeMs("access$setObserverHasSet$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                Object objI2 = lVar2.i();
                                SnsMethodCalculate.markStartTimeMs("access$resetComponent", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                lVar2.s(objI2);
                                SnsMethodCalculate.markEndTimeMs("access$resetComponent", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                SnsMethodCalculate.markStartTimeMs("getLifecycleOwner", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                SnsMethodCalculate.markEndTimeMs("getLifecycleOwner", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                lVar2.f161321b.getLifecycle().c(this);
                                View viewM = lVar2.m();
                                if (viewM != null) {
                                    viewM.removeOnAttachStateChangeListener(gVar);
                                }
                                ((ArrayList) l.b(lVar2)).clear();
                                kotlinx.coroutines.x0 x0VarH = lVar2.h();
                                if (x0VarH != null) {
                                    kotlinx.coroutines.y0.c(x0VarH, null);
                                }
                                SnsMethodCalculate.markStartTimeMs("setItemScope", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                                lVar2.f161325f = null;
                                SnsMethodCalculate.markEndTimeMs("setItemScope", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
                            }
                            if (event == androidx.lifecycle.m.ON_RESUME && (objI = lVar2.i()) != null) {
                                lVar2.r(objI);
                            }
                            SnsMethodCalculate.markEndTimeMs("onStateChanged", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$bindView$6");
                        }
                    });
                }
            }
            s(obj2);
            com.tencent.mm.sdk.platformtools.m2.j(str, "bindComponentModel model = " + l(obj), null);
            d(obj, zO);
            this.f161327h = false;
            this.f161328i = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "not bind!!  isSameContent = " + zO + " ,hasBindAfterDetach = " + this.f161328i + " model = " + l(obj) + " isReset=" + this.f161327h, null);
        }
        q(obj);
        SnsMethodCalculate.markEndTimeMs("bindView", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l g(String str) {
        SnsMethodCalculate.markStartTimeMs("findSubComponentByName", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        List list = this.f161329j;
        l lVar = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((l) next).f161320a, str)) {
                    lVar = next;
                    break;
                }
            }
            lVar = lVar;
        }
        SnsMethodCalculate.markEndTimeMs("findSubComponentByName", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return lVar;
    }

    public final kotlinx.coroutines.x0 h() {
        SnsMethodCalculate.markStartTimeMs("getItemScope", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        kotlinx.coroutines.x0 x0Var = this.f161325f;
        SnsMethodCalculate.markEndTimeMs("getItemScope", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return x0Var;
    }

    public final Object i() {
        SnsMethodCalculate.markStartTimeMs("getModel", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        Object obj = this.f161326g;
        SnsMethodCalculate.markEndTimeMs("getModel", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return obj;
    }

    public final String j() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return this.f161323d;
    }

    public final String k() {
        SnsMethodCalculate.markStartTimeMs("getTAG_LIVING", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("getTAG_LIVING", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return this.f161324e;
    }

    public final String l(Object obj) {
        String string;
        SnsMethodCalculate.markStartTimeMs("getToId", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        if (obj instanceof SnsInfo) {
            string = pw3.x0.t0(((SnsInfo) obj).field_snsId);
            kotlin.jvm.internal.o.d(string);
        } else {
            StringBuilder sb6 = new StringBuilder("other_");
            sb6.append(obj != null ? Integer.valueOf(obj.hashCode()) : null);
            string = sb6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("getToId", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return string;
    }

    public final View m() {
        SnsMethodCalculate.markStartTimeMs("getViewContainer", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("getViewContainer", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return this.f161322c;
    }

    public abstract boolean n(Object obj);

    public abstract boolean o(Object obj, Object obj2);

    public void p(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public void q(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("onEveryFillItem", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public void r(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public final void s(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponent", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        if (!this.f161327h) {
            t();
            u(obj);
            this.f161327h = true;
        }
        SnsMethodCalculate.markEndTimeMs("resetComponent", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public void t() {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public final void v(List list) {
        SnsMethodCalculate.markStartTimeMs("setSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("setSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            return;
        }
        if (this.f161329j == null) {
            this.f161329j = new ArrayList();
        }
        List list2 = this.f161329j;
        if (list2 != null) {
            list2.clear();
        }
        List list3 = this.f161329j;
        if (list3 != null) {
            list3.addAll(list);
        }
        SnsMethodCalculate.markEndTimeMs("setSubComponents", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
    }

    public final Object w(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("waitForPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        c(new k(this, rVar));
        Object objI = rVar.i();
        if (objI == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("waitForPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            return objI;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("waitForPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
        return f0Var;
    }
}
