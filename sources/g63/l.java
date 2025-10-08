package g63;

import com.tencent.mm.sdk.platformtools.m2;
import v55.c1;

/* loaded from: classes8.dex */
public final class l extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final /* synthetic */ q f236217a;

    public l(q qVar) {
        this.f236217a = qVar;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        boolean z16 = c1.f378898a.g(new vr4.a()) == 1;
        m2.j("PluginMMEcFeatureService", "hy: old ec init force refresh from config " + z16, null);
        q qVar = this.f236217a;
        qVar.f236230d.post(new o(z16 ^ true, qVar, "onEnterForeground"));
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
