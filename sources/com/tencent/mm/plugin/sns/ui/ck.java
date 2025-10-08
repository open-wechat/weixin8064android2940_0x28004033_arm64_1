package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMSlideDelView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class ck implements tw4.c6 {
    public ck(bk bkVar) {
    }

    @Override // tw4.c6
    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("hasMenuShowed", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
        boolean z16 = ((HashSet) tw4.c6.f367594a).size() > 0;
        SnsMethodCalculate.markEndTimeMs("hasMenuShowed", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
        return z16;
    }

    @Override // tw4.c6
    public void b() {
        SnsMethodCalculate.markStartTimeMs("closeMenuWithoutAnim", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
        Set set = tw4.c6.f367594a;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            MMSlideDelView mMSlideDelView = (MMSlideDelView) it.next();
            if (mMSlideDelView != null) {
                mMSlideDelView.c();
            }
        }
        ((HashSet) set).clear();
        SnsMethodCalculate.markEndTimeMs("closeMenuWithoutAnim", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
    }

    @Override // tw4.c6
    public void c() {
        SnsMethodCalculate.markStartTimeMs("closeMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
        Set set = tw4.c6.f367594a;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            MMSlideDelView mMSlideDelView = (MMSlideDelView) it.next();
            if (mMSlideDelView != null) {
                mMSlideDelView.d();
            }
        }
        ((HashSet) set).clear();
        SnsMethodCalculate.markEndTimeMs("closeMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
    }

    @Override // tw4.c6
    public void d(MMSlideDelView mMSlideDelView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onMenuShow", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
        Set set = tw4.c6.f367594a;
        if (z16) {
            ((HashSet) set).add(mMSlideDelView);
        } else {
            ((HashSet) set).remove(mMSlideDelView);
        }
        SnsMethodCalculate.markEndTimeMs("onMenuShow", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$1");
    }
}
