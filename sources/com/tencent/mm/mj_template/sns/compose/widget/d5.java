package com.tencent.mm.mj_template.sns.compose.widget;

import com.tencent.maas.model.MJTemplateInfo;

/* loaded from: classes6.dex */
public final class d5 extends j5 {

    /* renamed from: q, reason: collision with root package name */
    public static final y4 f65826q = new c5();

    /* renamed from: p, reason: collision with root package name */
    public final MJTemplateInfo f65827p;

    /* JADX WARN: Illegal instructions before constructor call */
    public d5(MJTemplateInfo mjTemplateInfo) {
        kotlin.jvm.internal.o.g(mjTemplateInfo, "mjTemplateInfo");
        String templateID = mjTemplateInfo.getTemplateID();
        kotlin.jvm.internal.o.f(templateID, "getTemplateID(...)");
        String displayName = mjTemplateInfo.getDisplayName();
        kotlin.jvm.internal.o.f(displayName, "getDisplayName(...)");
        String thumbnailURL = mjTemplateInfo.getThumbnailURL();
        kotlin.jvm.internal.o.f(thumbnailURL, "getThumbnailURL(...)");
        super(templateID, displayName, thumbnailURL, mjTemplateInfo.getMinimumiOSSDKVersion(), mjTemplateInfo.getMinimumAndroidSDKVersion(), null, null, mjTemplateInfo.getAIModelType(), null, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, null);
        this.f65827p = mjTemplateInfo;
    }
}
