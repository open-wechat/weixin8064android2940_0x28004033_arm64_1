package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.os.Process;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.PssInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class r extends f {

    /* renamed from: e */
    public boolean f34280e;

    /* renamed from: f */
    public final Application f34281f;

    public r(Application app) {
        kotlin.jvm.internal.o.g(app, "app");
        this.f34281f = app;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public MemInfo N4() {
        String strA = v.a(v.f34296f);
        MemInfo memInfo = new MemInfo(null, null, null, null, null, new PssInfo(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null), new PssInfo(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null), null, com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, null);
        try {
            return MemInfo.f34508p.b();
        } catch (Throwable th6) {
            vi.j.d(strA, th6, "", new Object[0]);
            return memInfo;
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public void Y7(String scene, String targetProcess, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(targetProcess, "targetProcess");
        String strA = v.a(v.f34296f);
        try {
            ArrayList arrayList = v.f34294d;
            Integer numValueOf = Integer.valueOf(i16);
            Boolean boolValueOf = Boolean.valueOf(z16);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                di5.r rVar = (di5.r) it.next();
                String strB = d0.f34247k.b();
                try {
                    rVar.E(scene, targetProcess, numValueOf, boolValueOf);
                } catch (Throwable th6) {
                    vi.j.d(strB, th6, "", new Object[0]);
                }
            }
        } catch (Throwable th7) {
            vi.j.d(strA, th7, "", new Object[0]);
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public void o2(String scene, String targetProcess, int i16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(targetProcess, "targetProcess");
        v vVar = v.f34296f;
        String strA = v.a(vVar);
        try {
            d0 d0Var = d0.f34247k;
            vi.j.a(d0Var.b(), "receive kill target: " + i16 + '-' + targetProcess, new Object[0]);
            boolean zB = v.b(vVar, v.f34293c, scene, targetProcess, Integer.valueOf(i16));
            if (kotlin.jvm.internal.o.b(targetProcess, vi.m.b(this.f34281f)) && Process.myPid() == i16) {
                Application context = this.f34281f;
                String statefulName = (6 & 2) != 0 ? "" : null;
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(statefulName, "statefulName");
                int iMyPid = Process.myPid();
                String strB = vi.m.b(context);
                kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(context)");
                ProcessToken processToken = new ProcessToken(iMyPid, strB, statefulName, false);
                if (!zB || !this.f34280e) {
                    com.tencent.matrix.lifecycle.q0.f34198f.a().postDelayed(new q(this, processToken), TimeUnit.SECONDS.toMillis(10L));
                    return;
                }
                this.f34280e = true;
                d0Var.getClass();
                j jVar = d0.f34242f;
                if (jVar != null) {
                    jVar.C3(processToken);
                }
                vi.j.b(d0Var.b(), "rescued once !!!", new Object[0]);
            }
        } catch (Throwable th6) {
            vi.j.d(strA, th6, "", new Object[0]);
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public void y4(String scene, String stateName, boolean z16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(stateName, "stateName");
        v vVar = v.f34296f;
        String strA = v.a(vVar);
        try {
            vi.j.c(v.a(vVar), "subordinate received state " + stateName + ", " + z16, new Object[0]);
            if (z16) {
                DispatcherStateOwner.Companion.getClass();
                DispatcherStateOwner dispatcherStateOwner = (DispatcherStateOwner) DispatcherStateOwner.dispatchOwners.get(stateName);
                if (dispatcherStateOwner != null) {
                    dispatcherStateOwner.dispatchOn();
                }
            } else {
                DispatcherStateOwner.Companion.getClass();
                DispatcherStateOwner dispatcherStateOwner2 = (DispatcherStateOwner) DispatcherStateOwner.dispatchOwners.get(stateName);
                if (dispatcherStateOwner2 != null) {
                    dispatcherStateOwner2.dispatchOff();
                }
            }
        } catch (Throwable th6) {
            vi.j.d(strA, th6, "", new Object[0]);
        }
    }
}
