package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class y1 implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ CheckCanSubscribeBizUI f199204a;

    public y1(CheckCanSubscribeBizUI checkCanSubscribeBizUI) {
        this.f199204a = checkCanSubscribeBizUI;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "hasConcerned  getContactCallBack  succ:" + z16, null);
        if (z16) {
            return;
        }
        new com.tencent.mm.sdk.platformtools.q3().post(new x1(this));
    }
}
