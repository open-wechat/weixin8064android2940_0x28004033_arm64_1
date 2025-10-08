package com.tencent.mm.repairer.config.openway;

import com.tencent.mm.repairer.group.RepairerGroupOpenWay;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/openway/RepairerConfigAdOpenWayEnhanceAppAttach;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigAdOpenWayEnhanceAppAttach extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ AdOpenWayEnhanceAppAttach";
    }

    @Override // ur4.g
    public String c() {
        return "\u6587\u4ef6(\u4e0d\u652f\u6301\u6253\u5f00) \u83dc\u5355\u52a0\u5165\u6253\u5f00\u65b9\u5f0f\u5e7f\u544a\u5165\u53e3\u5f00\u5173";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupOpenWay.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf(((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ad_open_way_enhance_appattach_android";
    }
}
