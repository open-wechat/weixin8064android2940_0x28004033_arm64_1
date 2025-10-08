package com.tencent.mm.ui.contact;

import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class l implements tw4.o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194064d;

    public l(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194064d = addressUIFragment;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        String str2;
        AddressUI.AddressUIFragment addressUIFragment = this.f194064d;
        int i16 = 0;
        if (addressUIFragment.getString(R.string.ibx).equals(str)) {
            addressUIFragment.f193377o.setSelection(0);
            return;
        }
        String[] strArr = addressUIFragment.f193379q.C;
        if (strArr == null) {
            return;
        }
        if ("\u2191".equals(str)) {
            addressUIFragment.f193377o.setSelection(0);
            return;
        }
        if ("\u2606".equals(str)) {
            ListView listView = addressUIFragment.f193377o;
            listView.setSelection(listView.getHeaderViewsCount());
            return;
        }
        while (i16 < strArr.length && (str2 = strArr[i16]) != null) {
            if (str2.equals(str)) {
                e eVar = addressUIFragment.f193379q;
                int[] iArr = eVar.B;
                if (iArr != null && i16 >= 0 && i16 < iArr.length) {
                    i16 = iArr[i16];
                }
                int i17 = i16 + eVar.I;
                ListView listView2 = addressUIFragment.f193377o;
                listView2.setSelection(i17 + listView2.getHeaderViewsCount());
                return;
            }
            i16++;
        }
    }
}
