package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.repairer.group.RepairerGroupChatting;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigImageGalleryZoomOptimizationReportRate;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigImageGalleryZoomOptimizationReportRate extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ImageGalleryZoomOptimizationReportRate";
    }

    @Override // ur4.g
    public String c() {
        return "ImageGallery - \u5927\u56fe\u653e\u5927\u4f18\u5316\u4e0a\u62a5";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupChatting.class;
    }

    @Override // ur4.d
    public Object h() {
        return "10000";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_chatting_image_gallery_zoom_optimization_report_rate";
    }
}
