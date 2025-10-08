package com.tencent.mm.magicbrush.plugin.scl.jsapi;

import bv4.n0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import nk0.a0;
import nk0.x;
import nk0.z;
import oh5.f0;
import pk0.e0;
import pk0.j0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/b;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/MBJsApiSetCanvasStatus$IPCData;", "Loh5/f0;", "<init>", "()V", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
final class b implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        f0 f0Var;
        MBJsApiSetCanvasStatus$IPCData mBJsApiSetCanvasStatus$IPCData = (MBJsApiSetCanvasStatus$IPCData) obj;
        if (mBJsApiSetCanvasStatus$IPCData != null) {
            x xVarDa = ((z) ((ok0.r) n0.c(ok0.r.class))).da(mBJsApiSetCanvasStatus$IPCData.f64653d);
            if (xVarDa != null) {
                StringBuilder sb6 = new StringBuilder("bindWithCanvasId ");
                sb6.append(xVarDa);
                sb6.append(' ');
                int i16 = mBJsApiSetCanvasStatus$IPCData.f64654e;
                sb6.append(i16);
                m2.j("MicroMsg.MagicSclFrameSet.SCL", sb6.toString(), null);
                Integer numValueOf = Integer.valueOf(i16);
                CopyOnWriteArraySet copyOnWriteArraySet = xVarDa.f312498e;
                copyOnWriteArraySet.add(numValueOf);
                pk0.f0 f0Var2 = xVarDa.f312496c;
                if (f0Var2 != null) {
                    j0 j0Var = f0Var2.f327880i;
                    m2.j(j0Var.O(), "notifyCanvasAndFrameSet " + xVarDa + " ids:" + a0.a(copyOnWriteArraySet) + " canvasViews size:" + j0Var.f327890m.f327920a.size(), null);
                    zs4.b.g(new e0(copyOnWriteArraySet, j0Var, xVarDa));
                }
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.s("MBJsApiSetCanvasStatus", "frameSet not found!", null);
            }
        }
    }
}
