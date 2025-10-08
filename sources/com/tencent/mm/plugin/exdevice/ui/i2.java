package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class i2 implements tw4.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93956a;

    public i2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f93956a = exdeviceDeviceProfileUI;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        String string = charSequence != null ? charSequence.toString() : "";
        ExdeviceDeviceProfileUI exdeviceDeviceProfileUI = this.f93956a;
        if (exdeviceDeviceProfileUI.f93727w) {
            exdeviceDeviceProfileUI.f93722r = string;
            exdeviceDeviceProfileUI.runOnUiThread(new h2(this));
            zv1.b bVarS0 = com.tencent.mm.plugin.exdevice.model.l3.ya().S0(exdeviceDeviceProfileUI.f93718n, exdeviceDeviceProfileUI.f93719o);
            if (bVarS0 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceDeviceProfileUI", "hard device info is null.(deviceId:%s, deviceType:%s)", exdeviceDeviceProfileUI.f93718n, exdeviceDeviceProfileUI.f93719o);
                return false;
            }
            bVarS0.f248198y = exdeviceDeviceProfileUI.f93722r;
            bVarS0.f248193t = true;
            com.tencent.mm.plugin.exdevice.model.l3.ya().update(bVarS0, new String[0]);
        } else {
            com.tencent.mm.plugin.exdevice.model.s2 s2Var = new com.tencent.mm.plugin.exdevice.model.s2(exdeviceDeviceProfileUI.f93718n, exdeviceDeviceProfileUI.f93719o, string, 0);
            exdeviceDeviceProfileUI.runOnUiThread(new e2(exdeviceDeviceProfileUI, s2Var));
            rg0.j1.n().f345592b.a(1263, exdeviceDeviceProfileUI);
            rg0.j1.n().f345592b.g(s2Var);
        }
        return true;
    }
}
