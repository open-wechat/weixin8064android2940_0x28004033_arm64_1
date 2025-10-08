package com.tencent.mm.repairer.config.scan;

import com.tencent.mm.repairer.group.RepairerGroupScan;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/scan/RepairerConfigOcrTranslateDcRoute;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigOcrTranslateDcRoute extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_OcrTranslateDcRouteEnabled";
    }

    @Override // ur4.g
    public String c() {
        return "\u56fe\u7247\u7ffb\u8bd1\u662f\u5426\u5f00\u542fDC\u8def\u7531";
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
        return "clicfg_android_ocr_translate_dc_route_enabled";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5f3a\u5236\u5173\u95ed", "\u9ed8\u8ba4\uff08\u8ddf\u968f\u5b9e\u9a8c\uff09", "\u5f3a\u5236\u5f00\u542f");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("-1", "0", "1");
    }
}
