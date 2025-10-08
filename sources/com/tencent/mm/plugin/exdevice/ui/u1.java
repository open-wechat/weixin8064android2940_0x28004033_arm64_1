package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes4.dex */
public class u1 implements lv1.b {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceConnectedRouterActivateStateUI f94142a;

    public u1(ExdeviceConnectedRouterActivateStateUI exdeviceConnectedRouterActivateStateUI) {
        this.f94142a = exdeviceConnectedRouterActivateStateUI;
    }

    @Override // lv1.b
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ExdeviceConnectedRouterActivateStateUI exdeviceConnectedRouterActivateStateUI = this.f94142a;
        try {
            if (exdeviceConnectedRouterActivateStateUI.isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConnectedRouterActivateStateUi", "ExdeviceConnectedRouter destroyed.", null);
            } else {
                exdeviceConnectedRouterActivateStateUI.runOnUiThread(new t1(this, i17, i16));
            }
        } catch (Exception e16) {
            e16.toString();
        }
    }
}
