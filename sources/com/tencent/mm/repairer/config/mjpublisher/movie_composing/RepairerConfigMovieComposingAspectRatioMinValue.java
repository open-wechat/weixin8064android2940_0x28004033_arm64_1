package com.tencent.mm.repairer.config.mjpublisher.movie_composing;

import com.tencent.mm.repairer.config.mjpublisher.RepairerGroupMJPublisherMovieComposing;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/movie_composing/RepairerConfigMovieComposingAspectRatioMinValue;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigMovieComposingAspectRatioMinValue extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MovieComposingAspectRatioMinValue";
    }

    @Override // ur4.g
    public String c() {
        return "\u753b\u5e45\u7ad6\u5411\u6bd4\u4f8b\u4e0a\u9650";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisherMovieComposing.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Float";
    }

    @Override // ur4.d
    public Object h() {
        return Float.valueOf(0.42857143f);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_mj_publisher_min_aspect_ratio";
    }
}
