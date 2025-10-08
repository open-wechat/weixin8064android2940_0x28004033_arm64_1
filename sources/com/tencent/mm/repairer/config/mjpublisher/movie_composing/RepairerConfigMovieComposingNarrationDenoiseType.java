package com.tencent.mm.repairer.config.mjpublisher.movie_composing;

import com.tencent.mm.repairer.config.mjpublisher.RepairerGroupMJPublisherMovieComposing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/movie_composing/RepairerConfigMovieComposingNarrationDenoiseType;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigMovieComposingNarrationDenoiseType extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MovieComposingNarrationDenoiseType";
    }

    @Override // ur4.g
    public String c() {
        return "\u89e3\u8bf4\u964d\u566a\u65b9\u6848";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisherMovieComposing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 2;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_mj_publisher_narration_denoise_type";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("NO_USE", "MAAS_SDK", "VOIP_3A");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
