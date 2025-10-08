package com.tencent.mm.plugin.profile.half_screen;

import android.app.Activity;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class t {
    public t(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(kotlin.jvm.internal.h0 h0Var, WeakReference weakReference, di5.l lVar, List list, String str, com.tencent.mm.modelbase.f fVar) {
        Object[] objArr = new Object[4];
        objArr[0] = fVar != null ? Integer.valueOf(fVar.f66520a) : null;
        objArr[1] = fVar != null ? Integer.valueOf(fVar.f66521b) : null;
        objArr[2] = fVar != null ? fVar.f66522c : null;
        objArr[3] = h0Var.f292782d;
        m2.j("MicroMsg.ModImageDescriptionUI", "onSceneEnd: errType=%d, errCode=%d, errMsg=%s, loading: %s", objArr);
        s65.a1.f(new m(h0Var));
        if (fVar == null || fVar.f66520a != 0 || fVar.f66521b != 0) {
            Activity activity = (Activity) weakReference.get();
            if (activity == null) {
                return;
            }
            s65.a1.f(new n(activity));
            lVar.invoke(Boolean.FALSE);
            return;
        }
        n1 n1Var = fVar.f66524e;
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        m2.j("MicroMsg.ModImageDescriptionUI", "scene type: " + numValueOf, null);
        if (numValueOf != null && numValueOf.intValue() == 575) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                rf3.h hVar = (rf3.h) it.next();
                String str2 = hVar.f344946h;
                pv0.o oVarH = pv0.o.h();
                w6.c(str2, oVarH != null ? oVarH.d(str, hVar.f344944f) : null);
            }
            lVar.invoke(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean b(java.lang.ref.WeakReference r11, com.tencent.mm.sdk.coroutines.LifecycleScope r12, com.tencent.mm.storage.d3 r13, java.util.List r14, di5.l r15) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.half_screen.t.b(java.lang.ref.WeakReference, com.tencent.mm.sdk.coroutines.LifecycleScope, com.tencent.mm.storage.d3, java.util.List, di5.l):java.lang.Boolean");
    }
}
