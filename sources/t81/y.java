package t81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class y implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362348d;

    public y(z zVar) {
        this.f362348d = zVar;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        p003if.f fVar;
        z zVar = this.f362348d;
        if (str.equalsIgnoreCase(zVar.f362353d)) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "onRunningStateChanged, state: " + bVar, null);
            if (bVar == r11.b.BACKGROUND) {
                p003if.f fVar2 = zVar.f362351b;
                if (fVar2 != null) {
                    fVar2.getClass();
                    fVar2.Q(new p003if.s(fVar2));
                    return;
                }
                return;
            }
            if (bVar != r11.b.FOREGROUND || (fVar = zVar.f362351b) == null) {
                return;
            }
            fVar.getClass();
            fVar.Q(new p003if.r(fVar));
        }
    }
}
