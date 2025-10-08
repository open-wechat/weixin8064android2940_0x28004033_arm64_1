package urgen.ur_0025;

import b94.c4;
import bv4.n0;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wk5.c;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2 = {"Lurgen/ur_0025/URS_B8FF;", "", "()V", "UR_BF66", "", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class URS_B8FF {
    public static final URS_B8FF INSTANCE = new URS_B8FF();

    private URS_B8FF() {
    }

    public static final String UR_BF66() {
        int i16 = c4.f13455a;
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_a43d600b", "TingMusicDynamicConfig");
        if ((wxUdrResourceMa != null ? wxUdrResourceMa.getPath() : null) == null) {
            return "";
        }
        byte[] bArrSa = ((r0) ((e0) n0.c(e0.class))).sa("ilinkres_a43d600b", "TingMusicDynamicConfig");
        if (bArrSa != null) {
            new String(bArrSa, c.f393260a);
        }
        o.d(bArrSa);
        return new String(bArrSa, c.f393260a);
    }
}
