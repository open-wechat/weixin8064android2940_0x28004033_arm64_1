package urgen.ur_C563;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007\u00a8\u0006\u0007"}, d2 = {"Lurgen/ur_C563/URS_7BBB;", "", "()V", "UR_1FE4", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "key", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class URS_7BBB {
    public static final URS_7BBB INSTANCE = new URS_7BBB();

    private URS_7BBB() {
    }

    public static final String UR_1FE4(String name, String key) {
        o.g(name, "name");
        o.g(key, "key");
        String string = r4.H(name).getString(key, "");
        return string == null ? "" : string;
    }
}
