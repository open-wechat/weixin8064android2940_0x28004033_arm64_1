package com.tencent.mm.repairer.config.scan;

import com.tencent.mm.repairer.group.RepairerGroupScan;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/scan/RepairerConfigEnableLocalOCRForLongPressImage;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigEnableLocalOCRForLongPressImage extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_LocalOCR";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u5f00\u542f\u957f\u6309\u56fe\u7247\u573a\u666f\u63d0\u53d6\u6587\u5b57\u672c\u5730\u515c\u5e95\u8bc6\u522b";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupScan.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_enable_local_ocr_for_longpress_image_android";
    }
}
