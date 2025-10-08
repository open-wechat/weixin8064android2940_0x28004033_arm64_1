package com.tencent.mm.ui.tools;

import android.widget.ListView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class a1 implements tw4.o9 {

    /* renamed from: d */
    public final /* synthetic */ CountryCodeUI f197018d;

    public a1(CountryCodeUI countryCodeUI) {
        this.f197018d = countryCodeUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        char cCharAt = str.charAt(0);
        CountryCodeUI countryCodeUI = this.f197018d;
        if (countryCodeUI.getString(R.string.ibx).equals(str)) {
            countryCodeUI.f196763e.setSelection(0);
            return;
        }
        int[] iArr = countryCodeUI.f196764f.f197475h;
        if (iArr == null) {
            return;
        }
        for (int i16 = 0; i16 < iArr.length; i16++) {
            if (iArr[i16] == cCharAt) {
                ListView listView = countryCodeUI.f196763e;
                listView.setSelection(i16 + listView.getHeaderViewsCount());
                return;
            }
        }
    }
}
