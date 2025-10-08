package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes7.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f151511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f151512b;

    public e(com.tencent.mm.ui.base.preference.r rVar, String str) {
        this.f151512b = rVar;
        this.f151511a = oh5.h.a(new d(rVar, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    @Override // com.tencent.mm.plugin.setting.ui.setting.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.graphics.drawable.Drawable r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 8
            if (r6 != 0) goto L29
            com.tencent.mm.ui.base.preference.IconPreference r6 = r5.c()
            if (r6 == 0) goto L19
            r6.M = r0
            android.widget.ImageView r2 = r6.N
            if (r2 == 0) goto L19
            r2.setLayerPaint(r0)
            android.widget.ImageView r6 = r6.N
            r6.setImageDrawable(r0)
        L19:
            com.tencent.mm.ui.base.preference.IconPreference r6 = r5.c()
            if (r6 == 0) goto L65
            r6.L = r1
            android.widget.ImageView r6 = r6.N
            if (r6 == 0) goto L65
            r6.setVisibility(r1)
            goto L65
        L29:
            com.tencent.mm.ui.base.preference.IconPreference r2 = r5.c()
            r3 = 0
            if (r2 == 0) goto L3f
            android.view.ViewGroup r4 = r2.f186163w1
            if (r4 != 0) goto L37
            int r2 = r2.f186159s1
            goto L3b
        L37:
            int r2 = r4.getVisibility()
        L3b:
            if (r2 != r1) goto L3f
            r1 = 1
            goto L40
        L3f:
            r1 = r3
        L40:
            if (r1 == 0) goto L65
            com.tencent.mm.ui.base.preference.IconPreference r1 = r5.c()
            if (r1 == 0) goto L56
            r1.M = r6
            android.widget.ImageView r2 = r1.N
            if (r2 == 0) goto L56
            r2.setLayerPaint(r0)
            android.widget.ImageView r0 = r1.N
            r0.setImageDrawable(r6)
        L56:
            com.tencent.mm.ui.base.preference.IconPreference r6 = r5.c()
            if (r6 == 0) goto L65
            r6.L = r3
            android.widget.ImageView r6 = r6.N
            if (r6 == 0) goto L65
            r6.setVisibility(r3)
        L65:
            com.tencent.mm.ui.base.preference.r r6 = r5.f151512b
            if (r6 == 0) goto L6e
            com.tencent.mm.ui.base.preference.h0 r6 = (com.tencent.mm.ui.base.preference.h0) r6
            r6.notifyDataSetChanged()
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.e.a(android.graphics.drawable.Drawable):void");
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.b
    public void b(String str, Integer num) {
        TextView textView;
        StringBuilder sb6 = new StringBuilder("onSummaryAvailable screen = ");
        com.tencent.mm.ui.base.preference.r rVar = this.f151512b;
        sb6.append(rVar);
        sb6.append(" summary = ");
        sb6.append(str);
        sb6.append(", textColor = ");
        sb6.append(num);
        com.tencent.mm.sdk.platformtools.m2.j("MainTabSettings", sb6.toString(), null);
        IconPreference iconPreferenceC = c();
        if (iconPreferenceC != null) {
            iconPreferenceC.P(str);
        }
        IconPreference iconPreferenceC2 = c();
        TextView textView2 = iconPreferenceC2 != null ? iconPreferenceC2.K : null;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (num != null) {
            IconPreference iconPreferenceC3 = c();
            if (iconPreferenceC3 != null) {
                iconPreferenceC3.f186198y = num.intValue();
            }
            IconPreference iconPreferenceC4 = c();
            if (iconPreferenceC4 != null && (textView = iconPreferenceC4.K) != null) {
                textView.setTextColor(num.intValue());
            }
        }
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }

    public final IconPreference c() {
        return (IconPreference) ((oh5.n) this.f151511a).getValue();
    }
}
