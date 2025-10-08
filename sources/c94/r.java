package c94;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.uu;
import gf5.vc0;
import java.util.Map;

/* loaded from: classes9.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    public final s a(vc0 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        s sVar = new s();
        Map map = sVar.f226767e;
        if (map != null) {
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(scene.f245476d));
        }
        uu uuVar = sVar.f368716d;
        uuVar.f245124d = "ting";
        uuVar.f245128h[1] = true;
        return sVar;
    }
}
