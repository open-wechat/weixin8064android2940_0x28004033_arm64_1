package eh1;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kh1.v;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import t51.s;
import yr.b4;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public static final b f221317d = new b();

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z16;
        JSONObject jSONObject = new JSONObject();
        v vVar = v.f289500a;
        List listB = vVar.b();
        List listA = vVar.a();
        ArrayList arrayList = new ArrayList(d0.q(listA, 10));
        Iterator it = ((ArrayList) listA).iterator();
        while (it.hasNext()) {
            ih1.d dVar = (ih1.d) it.next();
            JSONObject jSONObjectPut = new JSONObject().put("deviceId", dVar.f270021a).put(ConstantsKinda.INTENT_LITEAPP_PATH, dVar.f270025e).put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, dVar.f270023c).put("remark", dVar.f270024d);
            ArrayList arrayList2 = (ArrayList) listB;
            if (arrayList2.isEmpty()) {
                z16 = false;
            } else {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    if (o.b(((ih1.d) it5.next()).f270026f, dVar.f270026f)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            arrayList.add(jSONObjectPut.put("connection", z16));
        }
        jSONObject.put("devices", new JSONArray((Collection) arrayList));
        m2.j("MicroMsg.RoamBackup.RoamJsApiEvent", "post event:portableDict, data:" + jSONObject, null);
        jSONObject.put("notify_type", "portableDict");
        ((s) ((b4) n0.c(b4.class))).da("wxd930c3b7cf7c92e6", jSONObject.toString());
    }
}
