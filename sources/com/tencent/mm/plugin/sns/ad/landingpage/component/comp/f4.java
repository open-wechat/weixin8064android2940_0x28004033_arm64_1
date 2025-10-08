package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f153080d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f153081e;

    /* renamed from: f */
    public final /* synthetic */ h4 f153082f;

    public f4(h4 h4Var, String str, ImageView imageView) {
        this.f153082f = h4Var;
        this.f153080d = str;
        this.f153081e = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent$3");
        Bitmap avatarByUserName = AdLandingPagesProxy.getInstance().getAvatarByUserName(this.f153080d, false);
        ((rd5.t0) rd5.t0.f344539d).B(new e4(this, avatarByUserName));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent$3");
    }
}
