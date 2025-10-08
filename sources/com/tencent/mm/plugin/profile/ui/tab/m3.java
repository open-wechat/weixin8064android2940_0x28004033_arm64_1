package com.tencent.mm.plugin.profile.ui.tab;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145289d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(1);
        this.f145289d = contactWidgetTabBizInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145289d;
        if (iIntValue < ((ArrayList) contactWidgetTabBizInfo.f145161x).size()) {
            ViewPager viewPager = contactWidgetTabBizInfo.f145165z;
            if (viewPager == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            viewPager.setCurrentItem(iIntValue, false);
            hg3.q.f261494a.a(contactWidgetTabBizInfo.f145148m, iIntValue, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactWidgetTabBizInfo.g());
        }
        return oh5.f0.f319900a;
    }
}
