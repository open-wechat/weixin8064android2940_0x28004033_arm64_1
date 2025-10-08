package com.tencent.mm.repairer.config.msgsend;

import com.tencent.mm.repairer.group.RepairerGroupVideoMsgOpt;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigVideoDownloadSupportPlay;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVideoDownloadSupportPlay extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VideoDownloadSupportPlay";
    }

    @Override // ur4.g
    public String c() {
        return "\u89c6\u9891\u9884\u89c8\u64ad\u653e\u652f\u6301\u8fb9\u4e0b\u8fb9\u64ad";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVideoMsgOpt.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf(((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_video_download_support_play";
    }
}
