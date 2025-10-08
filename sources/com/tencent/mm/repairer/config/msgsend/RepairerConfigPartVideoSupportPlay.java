package com.tencent.mm.repairer.config.msgsend;

import com.tencent.mm.repairer.group.RepairerGroupVideoMsgOpt;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigPartVideoSupportPlay;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigPartVideoSupportPlay extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VideoExpireAndPartDownload_support_play";
    }

    @Override // ur4.g
    public String c() {
        return "\u8fc7\u671f\u4e14\u5c40\u90e8\u4e0b\u8f7d\u8fc7\u7684\u89c6\u9891\u652f\u6301\u64ad\u653e";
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
        return "clicfg_video_part_download_and_expired_support_play";
    }
}
