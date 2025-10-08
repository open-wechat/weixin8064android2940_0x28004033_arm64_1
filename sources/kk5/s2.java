package kk5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes14.dex */
public final class s2 implements di5.l {
    @Override // di5.l
    public Object invoke(Object obj) {
        if (((sj5.c) obj) != null) {
            return Boolean.valueOf(!r3.equals(qi5.w.f337555z));
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
    }
}
