package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;

/* loaded from: classes7.dex */
public class x3 implements lv1.b {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceProfileUI f94175a;

    public x3(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94175a = exdeviceProfileUI;
    }

    @Override // lv1.b
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceProfileUI", "on NetSceneAddFollow end,errType:" + i16 + "  errCode:" + i17 + "  errMsg:" + str, null);
        if (i16 == 0 && i17 == 0) {
            Intent intent = new Intent();
            intent.putExtra("KeyNeedUpdateRank", true);
            ExdeviceProfileUI exdeviceProfileUI = this.f94175a;
            exdeviceProfileUI.setResult(-1, intent);
            exdeviceProfileUI.finish();
        }
    }
}
