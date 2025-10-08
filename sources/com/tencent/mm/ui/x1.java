package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f199131d;

    public x1(y1 y1Var) {
        this.f199131d = y1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckCanSubscribeBizUI", "getContactCallBack fail run", null);
        y1 y1Var = this.f199131d;
        CheckCanSubscribeBizUI checkCanSubscribeBizUI = y1Var.f199204a;
        checkCanSubscribeBizUI.f185029u = true;
        if (checkCanSubscribeBizUI.f185025q || checkCanSubscribeBizUI.isDestroyed()) {
            return;
        }
        CheckCanSubscribeBizUI.K6(y1Var.f199204a);
    }
}
