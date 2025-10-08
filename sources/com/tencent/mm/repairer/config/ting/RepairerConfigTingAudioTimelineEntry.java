package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigTingAudioTimelineEntry;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingAudioTimelineEntry extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingAudioTimelineEntry";
    }

    @Override // ur4.g
    public String c() {
        return "\u8ba2\u9605\u53f7\u6d88\u606f\u5217\u8868\u542c\u4e00\u542c\u5165\u53e3";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_audio_timeline_entry_android";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u5173\u95ed", "\u6253\u5f00\uff08\u524d\u63d0\u9700\u8981\u97f3\u9891\u65b0\u5e7f\u573a\u6837\u5f0f\u6253\u5f00+\u542c\u4e00\u542c\u6253\u5f00\uff09");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1");
    }
}
