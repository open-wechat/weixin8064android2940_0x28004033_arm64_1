package com.tencent.mm.plugin.collect.reward.ui;

import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class n0 implements fp1.b {

    /* renamed from: a */
    public final /* synthetic */ fp1.i f90904a;

    /* renamed from: b */
    public final /* synthetic */ QrRewardSetMoneyUI f90905b;

    public n0(QrRewardSetMoneyUI qrRewardSetMoneyUI, fp1.i iVar) {
        this.f90905b = qrRewardSetMoneyUI;
        this.f90904a = iVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        fp1.i iVar = this.f90904a;
        String str2 = iVar.f232580n.f416386f;
        int i18 = QrRewardSetMoneyUI.f90852y;
        QrRewardSetMoneyUI qrRewardSetMoneyUI = this.f90905b;
        qrRewardSetMoneyUI.getClass();
        qrRewardSetMoneyUI.f90864s = iVar.f232580n.f416390m;
        Intent intent = new Intent();
        intent.putExtra("key_desc", iVar.f232580n.f416390m);
        intent.putExtra("key_photo_url", iVar.f232580n.f416386f);
        intent.putExtra("key_photo_aeskey", iVar.f232580n.f416387g);
        intent.putExtra("key_photo_width", iVar.f232580n.f416391n);
        intent.putExtra("key_icon_width", iVar.f232580n.f416388h);
        intent.putExtra("key_return_from_first", qrRewardSetMoneyUI.f90866u);
        if (!x8.K0(iVar.f232580n.f416392o)) {
            intent.putExtra("key_photo_url_v2", iVar.f232580n.f416392o);
        }
        qrRewardSetMoneyUI.setResult(-1, intent);
        qrRewardSetMoneyUI.finish();
    }
}
