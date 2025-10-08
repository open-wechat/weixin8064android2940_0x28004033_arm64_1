package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMPageControlView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class AdLandingControlView extends MMPageControlView {
    public AdLandingControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.base.MMPageControlView
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("generatePageControl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingControlView");
        removeAllViews();
        int i17 = this.f185916e;
        if (i16 >= i17) {
            SnsMethodCalculate.markEndTimeMs("generatePageControl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingControlView");
            return;
        }
        for (int i18 = 0; i18 < i17; i18++) {
            this.f185918g = null;
            Map map = this.f185917f;
            if (i16 == i18) {
                if (((HashMap) map).size() > i18) {
                    this.f185918g = (ImageView) ((HashMap) map).get(Integer.valueOf(i18));
                }
                if (this.f185918g == null) {
                    this.f185918g = (ImageView) View.inflate(this.f185915d, this.f185919h, null).findViewById(R.id.jmn);
                    ((HashMap) map).put(Integer.valueOf(i18), this.f185918g);
                }
                this.f185918g.setSelected(true);
            } else {
                if (((HashMap) map).size() > i18) {
                    this.f185918g = (ImageView) ((HashMap) map).get(Integer.valueOf(i18));
                }
                if (this.f185918g == null) {
                    this.f185918g = (ImageView) View.inflate(this.f185915d, this.f185919h, null).findViewById(R.id.jmn);
                    ((HashMap) map).put(Integer.valueOf(i18), this.f185918g);
                }
                this.f185918g.setSelected(false);
            }
            addView(this.f185918g);
        }
        SnsMethodCalculate.markEndTimeMs("generatePageControl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingControlView");
    }
}
