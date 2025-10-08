package com.tencent.mm.ui.tools;

import android.widget.ListView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b1 implements tw4.o9 {

    /* renamed from: d */
    public final /* synthetic */ CountryCodeUI f197038d;

    public b1(CountryCodeUI countryCodeUI) {
        this.f197038d = countryCodeUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        CountryCodeUI countryCodeUI = this.f197038d;
        if (countryCodeUI.getString(R.string.ibx).equals(str)) {
            countryCodeUI.f196763e.setSelection(0);
            return;
        }
        int iIntValue = Integer.decode(str.substring(0, str.length() - 1)).intValue();
        int[] iArr = countryCodeUI.f196764f.f197475h;
        if (iArr == null) {
            return;
        }
        for (int i16 = 0; i16 < iArr.length; i16++) {
            if (iArr[i16] == iIntValue) {
                ListView listView = countryCodeUI.f196763e;
                listView.setSelection(i16 + listView.getHeaderViewsCount());
                return;
            }
        }
    }
}
