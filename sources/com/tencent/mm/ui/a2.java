package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f185523d;

    /* renamed from: e */
    public final /* synthetic */ CheckCanSubscribeBizUI f185524e;

    public a2(CheckCanSubscribeBizUI checkCanSubscribeBizUI, String str) {
        this.f185524e = checkCanSubscribeBizUI;
        this.f185523d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckCanSubscribeBizUI checkCanSubscribeBizUI = this.f185524e;
        if (checkCanSubscribeBizUI.f185017f.equals(this.f185523d)) {
            checkCanSubscribeBizUI.f185024p = true;
            if (checkCanSubscribeBizUI.f185025q) {
                return;
            }
            CheckCanSubscribeBizUI.K6(checkCanSubscribeBizUI);
        }
    }
}
