package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public class za implements i3 {

    /* renamed from: a */
    public final /* synthetic */ ShowVideoUI f197572a;

    public za(ShowVideoUI showVideoUI) {
        this.f197572a = showVideoUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        new com.tencent.mm.sdk.platformtools.q3().post(new ya(this));
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
