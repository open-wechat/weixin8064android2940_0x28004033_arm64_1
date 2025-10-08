package com.tencent.mm.plugin.ipcall.ui;

import java.util.HashMap;
import tw4.o9;

/* loaded from: classes10.dex */
public class f1 implements o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134328d;

    public f1(IPCallContactUI iPCallContactUI) {
        this.f134328d = iPCallContactUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        boolean zEquals = "\u2191".equals(str);
        IPCallContactUI iPCallContactUI = this.f134328d;
        if (zEquals) {
            iPCallContactUI.f134081g.setSelection(0);
            return;
        }
        HashMap map = iPCallContactUI.f134082h.f134574r;
        int iIntValue = map.containsKey(str) ? ((Integer) map.get(str)).intValue() : -1;
        if (iIntValue != -1) {
            iPCallContactUI.f134081g.setSelection(iIntValue);
        }
    }
}
