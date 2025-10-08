package mj4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.webview.luggage.u1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import zc.u0;

/* loaded from: classes6.dex */
public class a implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        String string2 = bundle.getString("data");
        LinkedList linkedListB = u1.b();
        b bVar = new b();
        bVar.f305628b = string;
        try {
            bVar.f305627a = new JSONObject(string2);
            Iterator it = linkedListB.iterator();
            while (it.hasNext()) {
                ((u0) it.next()).f443451i.c(bVar);
            }
        } catch (Exception unused) {
        }
    }
}
