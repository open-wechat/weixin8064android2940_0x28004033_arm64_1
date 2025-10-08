package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class h4 implements lv1.b {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceProfileUI f93930a;

    public h4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f93930a = exdeviceProfileUI;
    }

    @Override // lv1.b
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        tv1.j jVar = (tv1.j) n1Var;
        ExdeviceProfileUI exdeviceProfileUI = this.f93930a;
        if (exdeviceProfileUI.isFinishing() || exdeviceProfileUI.f93778z) {
            int i18 = ExdeviceProfileUI.N;
            exdeviceProfileUI.runOnUiThread(new v4(exdeviceProfileUI));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceProfileUI", "ExdeviceProfileUI has been destroyed.", null);
            return;
        }
        if (i16 == 0 && i17 == 0 && jVar != null) {
            exdeviceProfileUI.runOnUiThread(new v3(this, jVar));
            exdeviceProfileUI.f93766n = jVar.f367174p;
            exdeviceProfileUI.f93774v = jVar.f367173o;
            exdeviceProfileUI.f93775w = jVar.f367176r;
            exdeviceProfileUI.f93777y = jVar.f367177s;
            exdeviceProfileUI.B = jVar.f367178t;
            exdeviceProfileUI.C = jVar.f367170i;
            exdeviceProfileUI.runOnUiThread(new w3(this));
            if (!exdeviceProfileUI.f93776x) {
                exdeviceProfileUI.runOnUiThread(new y3(exdeviceProfileUI));
            }
            exdeviceProfileUI.runOnUiThread(new v4(exdeviceProfileUI));
        }
    }
}
