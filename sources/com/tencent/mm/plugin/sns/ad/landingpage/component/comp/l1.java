package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f153155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f153156e;

    public l1(AdLandingHBCardComponent adLandingHBCardComponent, String str, ImageView imageView) {
        this.f153155d = str;
        this.f153156e = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$6");
        Bitmap avatarByUserName = AdLandingPagesProxy.getInstance().getAvatarByUserName(this.f153155d, false);
        ((rd5.t0) rd5.t0.f344539d).B(new k1(this, avatarByUserName));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$6");
    }
}
