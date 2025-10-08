package sb0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import wq4.ja6;

@cv4.b
/* loaded from: classes.dex */
public class e3 extends bv4.w implements tb0.u0 {
    public void aa(Intent intent, int i16, boolean z16, int i17) {
        intent.putExtra("ftsbizscene", i16);
        Map mapB = mh4.l2.b(i16, z16, i17);
        HashMap map = (HashMap) mapB;
        String strF = mh4.l2.f(x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0));
        map.put("sessionId", strF);
        intent.putExtra("sessionId", strF);
        intent.putExtra("rawUrl", mh4.l2.e(mapB, 0));
        intent.putExtra("ftsType", i17);
    }

    public void da(Context context, ja6 ja6Var, int i16) throws ClassNotFoundException {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            return;
        }
        Intent intent = new Intent();
        try {
            intent.putExtra("key_context", ja6Var.toByteArray());
        } catch (IOException unused) {
        }
        if (ja6Var.f402223h == 100203) {
            com.tencent.mm.plugin.websearch.o1.i(context, ".ui.video.fs.TopStoryFSVideoUI", intent, i16);
        } else {
            com.tencent.mm.plugin.websearch.o1.i(context, ".ui.video.list.TopStoryListVideoUI", intent, i16);
        }
    }
}
