package ki3;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class q3 implements com.tencent.mm.plugin.mmsight.ui.x {

    /* renamed from: a */
    public final /* synthetic */ r3 f290210a;

    public q3(r3 r3Var) {
        this.f290210a = r3Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.x
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButtonPlugin", "onProgressFinish", null);
        this.f290210a.l(z16);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.x
    public void b(ArrayList subProgress) {
        kotlin.jvm.internal.o.g(subProgress, "subProgress");
        di5.l lVar = this.f290210a.f290238v;
        if (lVar != null) {
            lVar.invoke(subProgress);
        }
    }
}
