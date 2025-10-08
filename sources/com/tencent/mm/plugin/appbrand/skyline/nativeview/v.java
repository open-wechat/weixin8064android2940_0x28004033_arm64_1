package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0004\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class v<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final v f83757d = new v();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ga1.e eVar;
        ga1.g gVarB;
        Bundle bundle = (Bundle) obj;
        k0 k0Var = k0.f83707a;
        k0Var.c();
        int i16 = bundle.getInt(d4.COL_ID);
        String string = bundle.getString("processName", "");
        String string2 = bundle.getString("viewType", "");
        String string3 = bundle.getString("params", "");
        Surface surface = (Surface) bundle.getParcelable("surface");
        m2.j("SkylineNativeViewManager", "createSkylineNativeView id:" + i16 + " processName:" + string + " viewType:" + string2 + " surface:" + surface + " params:" + string3, null);
        kotlin.jvm.internal.o.d(string2);
        synchronized (k0Var) {
            t tVar = (t) k0.f83708b.get(string2);
            eVar = tVar != null ? tVar.f83752b : null;
        }
        if (eVar != null) {
            kotlin.jvm.internal.o.d(string3);
            kotlin.jvm.internal.o.d(string);
            gVarB = eVar.b(i16, string3, surface, new s(string, i16));
        } else {
            gVarB = null;
        }
        m2.j("SkylineNativeViewManager", "createSkylineNativeView factory:" + eVar + " receiver:" + gVarB, null);
        if (gVarB != null) {
            synchronized (k0Var) {
                k0.f83710d.put(Integer.valueOf(i16), gVarB);
            }
        }
    }
}
