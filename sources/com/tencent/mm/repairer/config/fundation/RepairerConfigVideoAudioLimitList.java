package com.tencent.mm.repairer.config.fundation;

import com.tencent.mm.repairer.group.RepairerGroupMedia;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/fundation/RepairerConfigVideoAudioLimitList;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigVideoAudioLimitList extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VidoAudioLimitList";
    }

    @Override // ur4.g
    public String c() {
        return "\u4e0d\u652f\u6301\u7684\u97f3\u9891\u683c\u5f0f\u5217\u8868 (by realhe)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMedia.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "String";
    }

    @Override // ur4.d
    public /* bridge */ /* synthetic */ Object h() {
        return "apac,ipcm";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_video_audio_format_limit_list";
    }
}
