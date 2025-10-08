package com.tencent.mm.mj_template.sns.compose.widget;

import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.mapsdk.internal.km;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public final class h5 implements y4 {
    @Override // com.tencent.mm.mj_template.sns.compose.widget.y4
    public j5 a(MJTemplateInfo mjTemplateInfo) {
        kotlin.jvm.internal.o.g(mjTemplateInfo, "mjTemplateInfo");
        ByteBuffer sessionBuffer = mjTemplateInfo.getSessionBuffer();
        com.tencent.mm.protobuf.g gVarB = sessionBuffer != null ? com.tencent.mm.protobuf.g.b(sessionBuffer.array()) : null;
        i5 i5Var = j5.f65901m;
        String templateID = mjTemplateInfo.getTemplateID();
        kotlin.jvm.internal.o.f(templateID, "getTemplateID(...)");
        String displayName = mjTemplateInfo.getDisplayName();
        kotlin.jvm.internal.o.f(displayName, "getDisplayName(...)");
        String thumbnailURL = mjTemplateInfo.getThumbnailURL();
        kotlin.jvm.internal.o.f(thumbnailURL, "getThumbnailURL(...)");
        return new j5(templateID, displayName, thumbnailURL, mjTemplateInfo.getMinimumiOSSDKVersion(), mjTemplateInfo.getMinimumAndroidSDKVersion(), gVarB, null, mjTemplateInfo.getAIModelType(), null, km.f31538e, null);
    }
}
