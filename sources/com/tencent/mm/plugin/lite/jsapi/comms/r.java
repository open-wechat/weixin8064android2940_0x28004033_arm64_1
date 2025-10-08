package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ s f135161a;

    public r(s sVar) {
        this.f135161a = sVar;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        s sVar = this.f135161a;
        if (i16 != sVar.f135164g) {
            return false;
        }
        if (i17 == -1) {
            if (intent == null) {
                sVar.f134947f.a("invalid location result");
                return true;
            }
            Addr addr = (Addr) intent.getParcelableExtra("key_pick_addr");
            HashMap map = new HashMap();
            if (addr != null) {
                map.put("address", addr.a());
                map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, addr.c());
                map.put("latitude", Float.valueOf(addr.f66786t));
                map.put("longitude", Float.valueOf(addr.f66787u));
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiChooseLocation", "cbResult: %s", map);
                sVar.f134947f.d(new JSONObject(map), false);
            } else {
                sVar.f134947f.a("empty location result");
            }
        } else if (i17 == 0) {
            sVar.f134947f.a("user cancel");
        } else {
            sVar.f134947f.a("location choose fail");
        }
        return true;
    }
}
