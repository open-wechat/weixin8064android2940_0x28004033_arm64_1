package rq2;

import a10.s0;
import bv4.n0;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.FlutterMemoryHost;
import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes11.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f348576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar) {
        super(1);
        this.f348576d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o oVar = this.f348576d;
        boolean z16 = zBooleanValue && oVar.f348585d;
        m2.j(oVar.f348591j, "releaseGPUResource, allImageFree:" + zBooleanValue + " recreateGpuContext:" + oVar.f348585d, null);
        bd0.q qVar = oVar.f348582a;
        FlutterEngine flutterEngine = qVar.f14398e;
        if (flutterEngine != null) {
            flutterEngine.releaseGPUResource(z16);
        }
        if (oVar.f348587f && ProcessExplicitBackgroundOwner.INSTANCE.isBackground()) {
            ((s0) ((b10.y) n0.c(b10.y.class))).Ca(false);
        } else if (oVar.f348588g) {
            ((s0) ((b10.y) n0.c(b10.y.class))).Ca(true);
        }
        h hVar = new h(oVar, z16);
        bd0.z zVar = qVar.f14406m;
        zVar.getClass();
        if (zVar.f14451d == null) {
            hVar.invoke(null);
        }
        FlutterMemoryHost flutterMemoryHost = zVar.f14451d;
        if (flutterMemoryHost != null) {
            flutterMemoryHost.getMemInfo(new bd0.y(hVar));
        }
        return oh5.f0.f319900a;
    }
}
