package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public interface m4 {
    void A1(String str, int i16);

    void B0();

    void b6(String str, String str2);

    void o3(boolean z16, String str, int i16);

    default void s2(String str, List list) {
        SnsMethodCalculate.markStartTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$IGalleryTitleM");
        SnsMethodCalculate.markEndTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$IGalleryTitleM");
    }
}
