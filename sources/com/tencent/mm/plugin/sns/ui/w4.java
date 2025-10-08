package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.vending.base.Vending;

/* loaded from: classes4.dex */
public interface w4 {
    void a2(String str);

    int getCount();

    SnsInfo getItem(int i16);

    vs l1(int i16);

    void notifyDataSetChanged();

    Vending s1();
}
