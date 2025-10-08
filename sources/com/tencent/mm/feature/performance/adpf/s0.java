package com.tencent.mm.feature.performance.adpf;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import c70.f3;
import com.tencent.matrix.lifecycle.ImmutableMultiSourceStatefulOwner;
import com.tencent.matrix.lifecycle.StatefulOwnerKt$shadow$1;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.feature.performance.adpf.IAdpfState;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$BindingUI;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$RunThreadsWithLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Batch;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Critical;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Foreground;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Idle;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import dl.x00;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@cv4.b
/* loaded from: classes10.dex */
public final class s0 extends bv4.w implements c70.f {

    /* renamed from: d */
    public static final oh5.g f63537d = oh5.h.a(i.f63481d);

    /* renamed from: e */
    public static final oh5.g f63538e = oh5.h.a(g.f63475d);

    /* renamed from: f */
    public static final oh5.g f63539f = oh5.h.a(e.f63468d);

    public void aa(String stateName, boolean z16) {
        kotlin.jvm.internal.o.g(stateName, "stateName");
        for (x1 x1Var : x1.f63562f.a()) {
            IAdpfState.Companion.getClass();
            c70.g allStates = (c70.g) ((oh5.n) k2.f63496c).getValue();
            x1Var.getClass();
            kotlin.jvm.internal.o.g(allStates, "allStates");
            synchronized (x1Var.f()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(x1Var.e());
                sb6.append(" dispatchStateChanged: ");
                sb6.append(stateName);
                sb6.append('=');
                sb6.append(z16 ? "on" : "off");
                sb6.append(", list=");
                sb6.append(x1Var.f().size());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", sb6.toString(), null);
                if (!x1Var.f().isEmpty()) {
                    s1 s1Var = new s1(x1Var, stateName, allStates, z16);
                    Looper looperMyLooper = Looper.myLooper();
                    oh5.g gVar = a2.f63446a;
                    if (kotlin.jvm.internal.o.b(looperMyLooper, ((Handler) ((oh5.n) gVar).getValue()).getLooper())) {
                        s1Var.invoke();
                    } else {
                        ((Handler) ((oh5.n) gVar).getValue()).post(new v1(s1Var));
                    }
                }
            }
        }
    }

    public final void da() {
        Iterator it = x1.f63562f.a().iterator();
        int iJ = 0;
        while (it.hasNext()) {
            iJ += ((x1) it.next()).j();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "dumpAllCallbacks: " + iJ, null);
        for (x1 x1Var : x1.f63562f.a()) {
            synchronized (x1Var.f()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(x1Var.e());
                sb6.append(" dump: ");
                sb6.append(x1Var.j());
                sb6.append(", list=");
                List listF = x1Var.f();
                ArrayList arrayList = new ArrayList(ph5.d0.q(listF, 10));
                Iterator it5 = listF.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((b) ((c70.e) it5.next())).f63449d.getName());
                }
                sb6.append(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", sb6.toString(), null);
            }
        }
    }

    public void fa(String type) {
        kotlin.jvm.internal.o.g(type, "type");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (ph5.c0.i("ANR", "SIGNAL_ANR", "LAG", "LAG_IDLE_HANDLER", "LAG_TOUCH").contains(type)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "onLagging: ".concat(type), null);
            IAdpfState.Companion.d(IAdpfState.STATE_UI_LAGGING).turnOnSync();
            ((b2) ((oh5.n) f63537d).getValue()).a(30000L, 1800000L);
        }
    }

    public void ga(c70.d callback) {
        Object next;
        Class cls;
        Object objR;
        x1 x1Var;
        ki5.d[] dVarArr;
        kotlin.jvm.internal.o.g(callback, "callback");
        Iterator it = x1.f63562f.a().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((x1) next).b(callback)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        x1 x1Var2 = (x1) next;
        if (x1Var2 != null) {
            throw new IllegalStateException(("AdpfCallback already registered: " + callback.getClass().getName() + ", scheduler=" + x1Var2.e()).toString());
        }
        List list = (List) ((oh5.n) x1.f63564h).getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (callback.getClass().isAnnotationPresent((Class) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException(("AdpfCallback can only be annotated with 1 policy, present: " + arrayList).toString());
        }
        List list2 = (List) ((oh5.n) x1.f63565i).getValue();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (callback.getClass().isAnnotationPresent((Class) obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.contains(AdpfAnno$Callbacks$RunThreadsWithLowEnergy.class) && arrayList2.contains(AdpfAnno$Callbacks$OnLowEnergy.class)) {
            throw new IllegalStateException(("AdpfCallback can only be annotated with 1 low-energy callback, present: " + arrayList2).toString());
        }
        if (callback.getClass().isAnnotationPresent(AdpfAnno$SchedulePolicy$Foreground.class)) {
            Annotation annotation = callback.getClass().getAnnotation(AdpfAnno$SchedulePolicy$Foreground.class);
            kotlin.jvm.internal.o.d(annotation);
            cls = ((AdpfAnno$SchedulePolicy$Foreground) annotation).multiProcessMode() ? l1.class : k1.class;
        } else {
            cls = callback.getClass().isAnnotationPresent(AdpfAnno$SchedulePolicy$Batch.class) ? c1.class : callback.getClass().isAnnotationPresent(AdpfAnno$SchedulePolicy$Idle.class) ? q1.class : callback.getClass().isAnnotationPresent(AdpfAnno$SchedulePolicy$Critical.class) ? j1.class : k1.class;
        }
        if (callback.getClass().isAnnotationPresent(AdpfAnno$Callbacks$BindingUI.class)) {
            List[] listArr = new List[2];
            Annotation annotation2 = callback.getClass().getAnnotation(AdpfAnno$Callbacks$BindingUI.class);
            kotlin.jvm.internal.o.d(annotation2);
            listArr[0] = ph5.z.u0(((AdpfAnno$Callbacks$BindingUI) annotation2).activityNames());
            Annotation annotation3 = callback.getClass().getAnnotation(AdpfAnno$Callbacks$BindingUI.class);
            kotlin.jvm.internal.o.d(annotation3);
            Class<? extends Activity>[] clsArrActivities = ((AdpfAnno$Callbacks$BindingUI) annotation3).activities();
            kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.i0.f292783a;
            int length = clsArrActivities.length;
            if (length == 0) {
                dVarArr = kotlin.jvm.internal.i0.f292784b;
            } else {
                ki5.d[] dVarArr2 = new ki5.d[length];
                for (int i16 = 0; i16 < length; i16++) {
                    dVarArr2[i16] = kotlin.jvm.internal.i0.a(clsArrActivities[i16]);
                }
                dVarArr = dVarArr2;
            }
            ArrayList arrayList3 = new ArrayList(dVarArr.length);
            for (ki5.d dVar : dVarArr) {
                arrayList3.add(ci5.a.b(dVar).getName());
            }
            listArr[1] = arrayList3;
            objR = ph5.d0.r(ph5.c0.i(listArr));
        } else {
            objR = ph5.p0.f327427d;
        }
        Iterator it5 = x1.f63562f.a().iterator();
        while (true) {
            if (!it5.hasNext()) {
                x1Var = (x1) cls.getConstructor(List.class).newInstance(objR);
                List listA = x1.f63562f.a();
                kotlin.jvm.internal.o.d(x1Var);
                listA.add(x1Var);
                break;
            }
            x1Var = (x1) it5.next();
            if (kotlin.jvm.internal.o.b(x1Var.getClass(), cls) && kotlin.jvm.internal.o.b(x1Var.d(), objR)) {
                break;
            }
        }
        synchronized (x1Var.f()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", x1Var.e() + " register: " + callback.getName(), null);
            x1Var.k();
            x1Var.i(callback);
            b bVar = new b(x1Var, callback);
            bVar.j(x1Var.c("Init"));
            x1Var.f().add(bVar);
        }
        da();
    }

    public void ma(String stateName, boolean z16) {
        kotlin.jvm.internal.o.g(stateName, "stateName");
        IAdpfState.IMutableAdpfState iMutableAdpfStateD = IAdpfState.Companion.d(stateName);
        if (z16) {
            iMutableAdpfStateD.turnOnSync();
        } else {
            iMutableAdpfStateD.turnOffSync();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        PowerManager powerManager;
        kotlin.jvm.internal.o.g(context, "context");
        k2 k2Var = IAdpfState.Companion;
        k2Var.b(IAdpfState.STATE_FG);
        k2Var.b(IAdpfState.STATE_FG_MULTIPROCESS);
        k2Var.b(IAdpfState.STATE_ON_VOIP);
        k2Var.b(IAdpfState.STATE_ON_FINDER);
        k2Var.b(IAdpfState.STATE_ON_LIVE);
        k2Var.b(IAdpfState.STATE_ON_LIVE_ANCHOR);
        k2Var.b(IAdpfState.STATE_BATTERY_TEMPERATURE_HIGH);
        k2Var.b(IAdpfState.STATE_BATTERY_TEMPERATURE_HIGH_CRITICAL);
        k2Var.b(IAdpfState.STATE_BATTERY_LOW);
        k2Var.b(IAdpfState.STATE_THERMAL_HIGH);
        k2Var.b(IAdpfState.STATE_THERMAL_HIGH_CRITICAL);
        k2Var.b(IAdpfState.STATE_POWER_SAVE_MODE_ON);
        k2Var.b(IAdpfState.STATE_CPU_LOAD_HIGH);
        k2Var.b(IAdpfState.STATE_CPU_LOAD_HIGH_CRITICAL);
        k2Var.b(IAdpfState.STATE_MEMORY_LOW);
        k2Var.b(IAdpfState.STATE_UI_LAGGING);
        k2Var.b(IAdpfState.STATE_ON_CHARGING);
        k2Var.b(IAdpfState.STATE_BG_SCHEDULE);
        com.tencent.matrix.lifecycle.t0 t0Var = com.tencent.matrix.lifecycle.t0.f34313d;
        k2Var.a(IAdpfState.STATE_COMPOSITE_FG, new ImmutableMultiSourceStatefulOwner(t0Var, k2Var.e(IAdpfState.STATE_FG), k2Var.e(IAdpfState.STATE_FG_MULTIPROCESS)));
        com.tencent.matrix.lifecycle.s0 s0Var = com.tencent.matrix.lifecycle.s0.f34203d;
        k2Var.a(IAdpfState.STATE_COMPOSITE_IDLE_CHARGING, new ImmutableMultiSourceStatefulOwner(s0Var, k2Var.e(IAdpfState.STATE_ON_CHARGING), k2Var.e(IAdpfState.STATE_BG_SCHEDULE)));
        k2Var.a(IAdpfState.STATE_COMPOSITE_ON_VIPS, new ImmutableMultiSourceStatefulOwner(t0Var, k2Var.e(IAdpfState.STATE_ON_VOIP), k2Var.e(IAdpfState.STATE_ON_FINDER), k2Var.e(IAdpfState.STATE_ON_LIVE), k2Var.e(IAdpfState.STATE_ON_LIVE_ANCHOR)));
        k2Var.a(IAdpfState.STATE_COMPOSITE_RESTRICTED, new ImmutableMultiSourceStatefulOwner(t0Var, k2Var.e(IAdpfState.STATE_BATTERY_TEMPERATURE_HIGH), k2Var.e(IAdpfState.STATE_BATTERY_LOW), k2Var.e(IAdpfState.STATE_THERMAL_HIGH), k2Var.e(IAdpfState.STATE_POWER_SAVE_MODE_ON), k2Var.e(IAdpfState.STATE_CPU_LOAD_HIGH), k2Var.e(IAdpfState.STATE_MEMORY_LOW), k2Var.e(IAdpfState.STATE_UI_LAGGING)));
        k2Var.a(IAdpfState.STATE_COMPOSITE_EMERGENCY, new ImmutableMultiSourceStatefulOwner(t0Var, new StatefulOwnerKt$shadow$1(new ImmutableMultiSourceStatefulOwner(s0Var, k2Var.e(IAdpfState.STATE_BATTERY_TEMPERATURE_HIGH), k2Var.e(IAdpfState.STATE_THERMAL_HIGH), k2Var.e(IAdpfState.STATE_CPU_LOAD_HIGH)), false, false), new StatefulOwnerKt$shadow$1(new ImmutableMultiSourceStatefulOwner(t0Var, k2Var.e(IAdpfState.STATE_BATTERY_TEMPERATURE_HIGH_CRITICAL), k2Var.e(IAdpfState.STATE_THERMAL_HIGH_CRITICAL), k2Var.e(IAdpfState.STATE_CPU_LOAD_HIGH_CRITICAL)), false, false)));
        ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new s());
        AppExplicitBackgroundOwner appExplicitBackgroundOwner = AppExplicitBackgroundOwner.INSTANCE;
        appExplicitBackgroundOwner.addLifecycleCallback(new u());
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.feature.performance.adpf.AdpfFeatureService$initListeners$3

            /* renamed from: d, reason: collision with root package name */
            public final oh5.g f63441d = oh5.h.a(v.f63551d);

            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                boolean zDa = ((kb0.r) ((lb0.n) bv4.n0.c(lb0.n.class))).da();
                oh5.g gVar = this.f63441d;
                x00 x00Var = event.f52286g;
                if (zDa) {
                    if (((IAdpfState.IMutableAdpfState) ((oh5.n) gVar).getValue()).active()) {
                        return false;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "on voip launched: %s", Integer.valueOf(x00Var.f214525b));
                    ((IAdpfState.IMutableAdpfState) ((oh5.n) gVar).getValue()).turnOnSync();
                    return false;
                }
                if (!((IAdpfState.IMutableAdpfState) ((oh5.n) gVar).getValue()).active()) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "on voip stopped: %s", Integer.valueOf(x00Var.f214525b));
                ((IAdpfState.IMutableAdpfState) ((oh5.n) gVar).getValue()).turnOffSync();
                return false;
            }
        }.alive();
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        y yVar = new y();
        ((zj.n) f3Var).getClass();
        zj.l lVar = zj.n.f445165d;
        synchronized (zj.l.b(lVar)) {
            zj.l.b(lVar).add(yVar);
        }
        wg.e eVar = wg.t.f391877m;
        if (eVar.b()) {
            oh5.g gVarA = oh5.h.a(p0.f63517d);
            oh5.g gVarA2 = oh5.h.a(h0.f63479d);
            oh5.g gVarA3 = oh5.h.a(g0.f63476d);
            oh5.g gVarA4 = oh5.h.a(f0.f63471d);
            oh5.g gVarA5 = oh5.h.a(q0.f63521d);
            n0 n0Var = new n0(gVarA);
            i0 i0Var = new i0(gVarA4);
            l0 l0Var = new l0(gVarA2, gVarA3);
            o0 o0Var = new o0(gVarA5);
            wg.c cVarC = eVar.a().c();
            n0Var.invoke(Boolean.valueOf(cVarC.d()));
            i0Var.invoke(Integer.valueOf(cVarC.b()));
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            l0Var.invoke(Integer.valueOf(dh.m.l(context2)));
            o0Var.invoke(Boolean.valueOf(cVarC.c()));
            eVar.a().b(new z(i0Var, n0Var, l0Var, o0Var));
        }
        if (Build.VERSION.SDK_INT >= 29 && (powerManager = (PowerManager) a3.f181960a.getSystemService(PowerManager.class)) != null) {
            d0 d0Var = new d0(new kotlin.jvm.internal.h0());
            d0Var.invoke(Integer.valueOf(powerManager.getCurrentThermalStatus()));
            powerManager.addThermalStatusListener(new a0(d0Var));
        }
        f3 f3Var2 = (f3) bv4.n0.c(f3.class);
        e0 e0Var = new e0();
        ((zj.n) f3Var2).getClass();
        synchronized (zj.l.c(lVar)) {
            zj.l.c(lVar).add(e0Var);
        }
        if (p2.f63519a) {
            appExplicitBackgroundOwner.addLifecycleCallback(new o2());
        }
    }
}
