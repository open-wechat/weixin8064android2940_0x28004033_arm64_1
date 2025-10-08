package com.tencent.mm.plugin.exdevice.ui;

import java.util.List;
import wq4.ch3;

/* loaded from: classes7.dex */
public class m6 implements lv1.b {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceRankInfoUI f94025a;

    public m6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94025a = exdeviceRankInfoUI;
    }

    @Override // lv1.b
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        tv1.l lVar = (tv1.l) n1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "onNetSceneEndCallback, errType(%s), errCode(%s), errMsg(%s).", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94025a;
        if (exdeviceRankInfoUI.isFinishing() || exdeviceRankInfoUI.P) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "ExdeviceRankInfoUI has been destroyed.", null);
            return;
        }
        exdeviceRankInfoUI.runOnUiThread(new c6(this));
        if (i16 != 0 || i17 != 0) {
            List list = exdeviceRankInfoUI.C;
            if (list == null || list.size() == 0) {
                exdeviceRankInfoUI.runOnUiThread(new d6(this));
                return;
            }
            return;
        }
        exdeviceRankInfoUI.H = lVar.f367190s;
        exdeviceRankInfoUI.I = lVar.f367191t;
        exdeviceRankInfoUI.K = lVar.f367194w;
        exdeviceRankInfoUI.f93788J = lVar.f367193v;
        exdeviceRankInfoUI.Q = lVar.f367195x;
        exdeviceRankInfoUI.R = ((ch3) lVar.K()).f396412w;
        exdeviceRankInfoUI.S = ((ch3) lVar.K()).f396413x;
        exdeviceRankInfoUI.runOnUiThread(new f6(this));
    }
}
