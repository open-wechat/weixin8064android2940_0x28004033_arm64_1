package com.tencent.mm.repairer.config.mjpublisher.movie_composing;

import com.tencent.mm.repairer.config.mjpublisher.RepairerGroupMJPublisherMovieComposing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/movie_composing/RepairerConfigMovieComposingSubtitleRemoteASREnable;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigMovieComposingSubtitleRemoteASREnable extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MovieComposingSubtitleRemoteASREnable";
    }

    @Override // ur4.g
    public String c() {
        return "\u539f\u751f\u8bc6\u522b\u63a8\u8350\u8fdc\u7a0b ASR \u5f00\u5173";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisherMovieComposing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_mj_publisher_subtitle_remote_asr_enable";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u5173\u95ed", "\u6253\u5f00");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1");
    }
}
