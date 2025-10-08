package com.tencent.mm.plugin.flash.action;

import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f128971d;

    /* renamed from: e */
    public final /* synthetic */ int f128972e;

    /* renamed from: f */
    public final /* synthetic */ s f128973f;

    public p(s sVar, int i16, int i17) {
        this.f128973f = sVar;
        this.f128971d = i16;
        this.f128972e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f128973f;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) sVar.f128982b.f128874i.getLayoutParams();
        int i16 = this.f128971d;
        layoutParams.width = i16;
        int i17 = this.f128972e;
        layoutParams.height = i17;
        int i18 = (i17 - i16) / 2;
        if (sVar.f128982b.f128871f.getVisibility() == 0) {
            layoutParams.topMargin = ((int) sVar.f128982b.f128870e.getCircleMarginY()) - i18;
        } else {
            layoutParams.topMargin = is4.a.h(sVar.f128982b.getContext(), R.dimen.wr) - i18;
        }
        sVar.f128982b.f128874i.setLayoutParams(layoutParams);
        sVar.f128982b.f128875m.setVisibility(8);
    }
}
