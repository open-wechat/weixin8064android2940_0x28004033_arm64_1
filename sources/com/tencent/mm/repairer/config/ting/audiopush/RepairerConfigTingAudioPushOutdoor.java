package com.tencent.mm.repairer.config.ting.audiopush;

import com.tencent.mm.repairer.config.ting.RepairerGroupTingAudioPush;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/audiopush/RepairerConfigTingAudioPushOutdoor;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigTingAudioPushOutdoor extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingAudioPushOutdoor";
    }

    @Override // ur4.g
    public String c() {
        return "\u79bb\u5bb6\u901a\u52e4push";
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
        return "clicfg_ting_outdoor_audio_push_config_android";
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
