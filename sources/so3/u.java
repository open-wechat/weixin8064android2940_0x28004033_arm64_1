package so3;

import com.tencent.mm.app.k2;

/* loaded from: classes6.dex */
public final class u extends k2 {

    /* renamed from: d */
    public final /* synthetic */ y f357762d;

    public u(y yVar) {
        this.f357762d = yVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        y yVar = this.f357762d;
        if (!yVar.f357767d.isEmpty()) {
            wo3.f fVar = yVar.f357768e;
            fVar.f394121b.removeCallbacks(fVar.f394122c);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        y yVar = this.f357762d;
        if (!yVar.f357767d.isEmpty()) {
            yVar.f357768e.a();
        }
    }
}
