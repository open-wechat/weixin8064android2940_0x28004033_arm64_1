package kc;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes10.dex */
public final class j implements i40.x {

    /* renamed from: a */
    public final /* synthetic */ di5.p f288300a;

    public j(di5.p pVar) {
        this.f288300a = pVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        di5.p pVar = this.f288300a;
        if (i16 == 1 && i17 == -1) {
            try {
                JSONObject jSONObject = new JSONObject();
                String stringExtra = intent.getStringExtra("Select_Contact");
                List listB0 = stringExtra != null ? n0.b0(stringExtra, new String[]{","}, false, 0, 6, null) : null;
                JSONArray jSONArray = new JSONArray();
                if (listB0 != null) {
                    Iterator it = listB0.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                }
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, jSONArray);
                pVar.invoke(d.f288290a.h(jSONObject, ""), Boolean.FALSE);
            } catch (JSONException unused) {
                m2.e("MicroMsg.MultiSelectContactImpl", "select callback json error", null);
                pVar.invoke(c.f(d.f288290a, null, null, 3, null), Boolean.FALSE);
            }
        }
    }
}
