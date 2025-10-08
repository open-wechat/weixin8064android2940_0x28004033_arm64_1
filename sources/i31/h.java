package i31;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.game.api.GameShareOption;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p31.n0;
import p31.q0;
import rv2.x3;
import vt2.v1;

/* loaded from: classes6.dex */
public class h extends f {
    public static final int CTRL_INDEX = 669;
    public static final String NAME = "editGameRecorderVideo";

    @Override // i31.f
    public void G(c0 c0Var, int i16, c cVar, String str, JSONArray jSONArray, n0 n0Var, JSONObject jSONObject) throws JSONException {
        m2.j("MicroMsg.WAGameJsApiScreenRecorderEditWC", "hy: wc start edit screen recorder, with result is %s", n0Var);
        int iA = je.a.a(this);
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(1);
        if (jSONArray == null || jSONArray.length() <= 0) {
            arrayList.add(new GameShareOption(0, c0Var.getF139119d().getString(R.string.f46603a23), false));
        } else {
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                try {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i17);
                    arrayList.add(new GameShareOption(jSONObject2.getInt(d4.COL_ID), jSONObject2.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), jSONObject2.optBoolean("needExtUrl", false)));
                } catch (JSONException e16) {
                    m2.n("MicroMsg.WAGameJsApiScreenRecorderEditWC", e16, "hy: json exception!", new Object[0]);
                    arrayList.clear();
                    arrayList.add(new GameShareOption(0, c0Var.getF139119d().getString(R.string.f46603a23), false));
                }
            }
        }
        ue.h.a(activityP0).f(new g(this, iA, c0Var, i16));
        Bundle bundle = new Bundle();
        bundle.putString("k_ext_wording", str);
        bundle.putParcelableArrayList("k_ext_share_options", arrayList);
        p31.b bVar = q0.b(c0Var.getAppId(), c0Var).f324047b;
        VideoTransPara videoTransPara = bVar != null ? ((p31.f) bVar).f323997e : null;
        videoTransPara.f66760n = 64000;
        videoTransPara.f66761o = n0Var.f324030b;
        videoTransPara.f66762p = 1;
        bundle.putParcelable("k_preferred_trans_param", videoTransPara);
        ((x3) ((v1) bv4.n0.c(v1.class))).fa(activityP0, c0Var.getAppId(), (c0Var.I0() == null || c0Var.I0().i0() == null) ? "" : c0Var.I0().i0().f258266d, cVar.f266540a, iA, bundle);
    }
}
