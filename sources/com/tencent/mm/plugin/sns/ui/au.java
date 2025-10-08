package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes4.dex */
public class au implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ cu f158036d;

    public au(cu cuVar) {
        this.f158036d = cuVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int count;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI$2$1");
        cu cuVar = this.f158036d;
        SnsInfoFlip snsInfoFlip = cuVar.f158331d.f157061p;
        snsInfoFlip.getClass();
        SnsMethodCalculate.markStartTimeMs("removeSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMViewPager mMViewPager = snsInfoFlip.W;
        if (mMViewPager == null || snsInfoFlip.f157425p0 == null) {
            SnsMethodCalculate.markEndTimeMs("removeSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            count = -1;
        } else {
            int currentItem = mMViewPager.getCurrentItem();
            if (currentItem >= 0 && snsInfoFlip.f157435x1.size() > currentItem) {
                snsInfoFlip.f157435x1.remove(currentItem);
                snsInfoFlip.f157425p0.notifyDataSetChanged();
                snsInfoFlip.Z();
            }
            count = snsInfoFlip.f157425p0.getCount();
            SnsMethodCalculate.markEndTimeMs("removeSelectItem", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        }
        if (count == 0) {
            cuVar.f158331d.g7();
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI$2$1");
    }
}
