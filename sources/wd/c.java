package wd;

import bv4.n0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import iw1.e0;
import java.util.HashMap;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f390557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(1);
        this.f390557d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject jSONObject;
        String str = (String) obj;
        if (!(str == null || str.length() == 0)) {
            HashMap map = this.f390557d.f390558a;
            if (a.f390555a != null) {
                PInt pInt = new PInt();
                PInt pInt2 = new PInt();
                String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia(str, "");
                boolean zB = qy1.d.g().b(str, pInt, pInt2);
                jSONObject = new JSONObject();
                try {
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                    jSONObject.put("value", strIa);
                    jSONObject.put("exptid", zB ? pInt.value : -1);
                    jSONObject.put("groupid", zB ? pInt2.value : -1);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.WxaCommLibRuntimeReader", e16.getMessage(), null);
                }
            } else {
                jSONObject = new JSONObject();
            }
            map.put(str, jSONObject);
        }
        return f0.f319900a;
    }
}
