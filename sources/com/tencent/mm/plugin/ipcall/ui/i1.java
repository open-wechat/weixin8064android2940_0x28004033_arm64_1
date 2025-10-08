package com.tencent.mm.plugin.ipcall.ui;

import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f134381d;

    /* renamed from: e */
    public final /* synthetic */ int f134382e;

    /* renamed from: f */
    public final /* synthetic */ IPCallCountryCodeScrollbar f134383f;

    public i1(IPCallCountryCodeScrollbar iPCallCountryCodeScrollbar, int i16, int i17) {
        this.f134383f = iPCallCountryCodeScrollbar;
        this.f134381d = i16;
        this.f134382e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iMeasureText;
        IPCallCountryCodeScrollbar iPCallCountryCodeScrollbar = this.f134383f;
        String[] strArr = iPCallCountryCodeScrollbar.f134099f;
        if (strArr.length > 0 && (iMeasureText = ((int) iPCallCountryCodeScrollbar.f134107q.measureText(strArr[strArr.length - 1])) + is4.a.b(iPCallCountryCodeScrollbar.getContext(), 8)) > this.f134381d) {
            ViewGroup.LayoutParams layoutParams = iPCallCountryCodeScrollbar.getLayoutParams();
            layoutParams.width = iMeasureText;
            layoutParams.height = this.f134382e;
            iPCallCountryCodeScrollbar.setLayoutParams(layoutParams);
        }
    }
}
