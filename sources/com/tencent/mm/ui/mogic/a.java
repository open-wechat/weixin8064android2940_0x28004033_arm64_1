package com.tencent.mm.ui.mogic;

import android.os.Parcel;
import c4.s;
import com.tencent.mm.ui.mogic.WxViewPager;

/* loaded from: classes12.dex */
public class a implements s {
    @Override // c4.s
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new WxViewPager.SavedState(parcel, classLoader);
    }

    @Override // c4.s
    public Object[] newArray(int i16) {
        return new WxViewPager.SavedState[i16];
    }
}
