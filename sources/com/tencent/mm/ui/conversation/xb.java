package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes7.dex */
public class xb implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingCheckUnProcessWalletConvUI f195302d;

    public xb(SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI) {
        this.f195302d = settingCheckUnProcessWalletConvUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI = this.f195302d;
        com.tencent.mm.storage.p3 item = settingCheckUnProcessWalletConvUI.f194504g.getItem(i16 - settingCheckUnProcessWalletConvUI.f194502e.getHeaderViewsCount());
        if (item == null) {
            return true;
        }
        String strL1 = item.l1();
        o55.r rVar = new o55.r(settingCheckUnProcessWalletConvUI);
        rVar.f316747u = new ub(this);
        SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI2 = this.f195302d;
        wb wbVar = new wb(this, strL1, item);
        int[] iArr = settingCheckUnProcessWalletConvUI2.f194505h;
        rVar.g(view, i16, j16, settingCheckUnProcessWalletConvUI2, wbVar, iArr[0], iArr[1]);
        return true;
    }
}
