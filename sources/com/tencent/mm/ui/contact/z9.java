package com.tencent.mm.ui.contact;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f194334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194335e;

    public z9(SelectContactUI selectContactUI, String str) {
        this.f194335e = selectContactUI;
        this.f194334d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = this.f194334d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(string);
        SelectContactUI selectContactUI = this.f194335e;
        if (zK0) {
            string = selectContactUI.getString(R.string.htw);
        }
        tw4.e1.x(selectContactUI, string, "", selectContactUI.getString(R.string.l_e), new y9(this));
    }
}
