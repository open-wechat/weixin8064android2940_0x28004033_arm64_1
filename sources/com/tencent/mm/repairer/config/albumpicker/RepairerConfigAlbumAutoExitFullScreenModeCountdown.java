package com.tencent.mm.repairer.config.albumpicker;

import com.tencent.mm.repairer.group.RepairerGroupAlbumPicker;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/albumpicker/RepairerConfigAlbumAutoExitFullScreenModeCountdown;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigAlbumAutoExitFullScreenModeCountdown extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_AlbumAutoExitFullScreenModeCountdown";
    }

    @Override // ur4.g
    public String c() {
        return "\u76f8\u518c\u5168\u5c4f\u9009\u62e9\u9759\u7f6e\u6d88\u5931\u5012\u8ba1\u65f6(ms)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupAlbumPicker.class;
    }

    @Override // ur4.d
    public Object h() {
        return "300";
    }
}
