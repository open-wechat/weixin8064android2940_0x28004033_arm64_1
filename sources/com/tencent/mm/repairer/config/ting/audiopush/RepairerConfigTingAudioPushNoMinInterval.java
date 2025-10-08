package com.tencent.mm.repairer.config.ting.audiopush;

import com.tencent.mm.repairer.config.ting.RepairerGroupTingAudioPush;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/audiopush/RepairerConfigTingAudioPushNoMinInterval;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigTingAudioPushNoMinInterval extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingAudioPushNoMinInterval";
    }

    @Override // ur4.g
    public String c() {
        return "\u8bf7\u6c42\u4e0d\u53d7\u6700\u5c0f\u95f4\u9694\u5f71\u54cd";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTingAudioPush.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_audio_push_debug_no_min_interval_android";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.k("\u5173\u95ed", "\u5f00\u542f");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.k("0", "1");
    }
}
