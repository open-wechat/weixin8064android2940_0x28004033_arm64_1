package com.tencent.mm.plugin.address.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class f3 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70175d;

    public f3(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70175d = walletSelectAddrUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        WalletSelectAddrUI walletSelectAddrUI = this.f70175d;
        int headerViewsCount = i16 - walletSelectAddrUI.f70125m.getHeaderViewsCount();
        if (headerViewsCount >= ((LinkedList) walletSelectAddrUI.f70120e).size()) {
            return true;
        }
        o55.r rVar = new o55.r(walletSelectAddrUI.getContext(), view);
        rVar.C = true;
        rVar.f316751y = new v2(walletSelectAddrUI);
        rVar.f316750x = new y2(walletSelectAddrUI, headerViewsCount);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i17 = iArr[0];
        rVar.n((i17 + view.getWidth()) / 2, iArr[1]);
        return true;
    }
}
