package rf0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f344873a;

    public a(e eVar) {
        this.f344873a = eVar;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        boolean z16;
        synchronized (this.f344873a) {
            e eVar = e.f344876f;
            synchronized (eVar) {
                z16 = eVar.f344880d;
            }
            if (!z16) {
                m2.j("Kara.DiscoveryReddotEnv", "clear init", null);
                eVar.e();
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
