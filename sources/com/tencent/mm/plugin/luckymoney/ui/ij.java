package com.tencent.mm.plugin.luckymoney.ui;

import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes10.dex */
public class ij implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138411d;

    public ij(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138411d = luckyMoneyNotHookReceiveUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        wq4.yd ydVarL;
        LinkedList linkedList;
        int type = n1Var.getType();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((type == 697) && (n1Var instanceof du1.b)) {
            du1.b bVar = (du1.b) n1Var;
            if (i16 != 0 || i17 != 0 || (ydVarL = ((du1.h) bVar).L()) == null || (linkedList = ydVarL.f415114g) == null || linkedList.size() <= 0) {
                return;
            }
            String str2 = ((af0) linkedList.get(0)).f394713d;
            LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138411d;
            if (com.tencent.mm.sdk.platformtools.x8.D0(str2, luckyMoneyNotHookReceiveUI.Y.getMd5())) {
                luckyMoneyNotHookReceiveUI.V6(false);
            }
        }
    }
}
