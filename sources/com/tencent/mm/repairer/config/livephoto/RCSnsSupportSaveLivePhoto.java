package com.tencent.mm.repairer.config.livephoto;

import com.tencent.mm.repairer.group.RepairerGroupLivePhoto;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/livephoto/RCSnsSupportSaveLivePhoto;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RCSnsSupportSaveLivePhoto extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_SnsSaveLivePhoto";
    }

    @Override // ur4.g
    public String c() {
        return "\u670b\u53cb\u5708\u652f\u6301\u4fdd\u5b58LivePhoto";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupLivePhoto.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_sns_save_live_photo";
    }
}
