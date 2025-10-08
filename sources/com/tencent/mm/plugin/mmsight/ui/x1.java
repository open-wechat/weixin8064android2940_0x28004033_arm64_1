package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class x1 implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140646d;

    public x1(a2 a2Var) {
        this.f140646d = a2Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        a2 a2Var = this.f140646d;
        int i16 = a2Var.f140471d;
        if (i16 > 0) {
            a2Var.f140475h.a(i16, true);
        } else {
            a2Var.f140475h.a(0.0d, true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
