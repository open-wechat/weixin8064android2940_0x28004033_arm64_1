package com.tencent.mm.plugin.ipcall.ui;

import android.widget.ListView;

/* loaded from: classes10.dex */
public class m1 implements j1 {

    /* renamed from: a */
    public final /* synthetic */ IPCallCountryCodeSelectUI f134464a;

    public m1(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI) {
        this.f134464a = iPCallCountryCodeSelectUI;
    }

    public void a(String str) {
        char cCharAt = str.charAt(0);
        boolean zEquals = "\u2191".equals(str);
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI = this.f134464a;
        if (zEquals) {
            iPCallCountryCodeSelectUI.f134108e.setSelection(0);
            return;
        }
        int[] iArr = iPCallCountryCodeSelectUI.f134109f.f134372h;
        if (iArr == null) {
            return;
        }
        for (int i16 = 0; i16 < iArr.length; i16++) {
            if (iArr[i16] == cCharAt) {
                ListView listView = iPCallCountryCodeSelectUI.f134108e;
                listView.setSelection(i16 + listView.getHeaderViewsCount());
                return;
            }
        }
    }
}
