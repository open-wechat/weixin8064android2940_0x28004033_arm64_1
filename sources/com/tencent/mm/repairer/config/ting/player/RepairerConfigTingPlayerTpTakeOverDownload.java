package com.tencent.mm.repairer.config.ting.player;

import com.tencent.mm.repairer.config.ting.RepairerGroupTingPlayKernel;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/player/RepairerConfigTingPlayerTpTakeOverDownload;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingPlayerTpTakeOverDownload extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingPlayer_tp_take_over_download";
    }

    @Override // ur4.g
    public String c() {
        return "TP\u63a5\u7ba1\u4e0b\u8f7d";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTingPlayKernel.class;
    }

    @Override // ur4.d
    public Object h() {
        return 3;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_player_tp_take_over_download";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u4e0d\u63a5\u7ba1\u4e0b\u8f7d", "\u63a5\u7ba1\u4e0b\u8f7d", "\u63a5\u7ba1\u4e0b\u8f7d\u4e14\u5f00\u542f\u52a0\u5bc6");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "3");
    }
}
