package ho;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public static final a f263459a = new a();

    public final int a() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("LimitationOnSight");
        m2.j("MicroMsg.AlbumConfigControl", "getC2CSelectMaxDuration getDynamicConfig:" + strD, null);
        if (!TextUtils.isEmpty(strD)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strD).optJSONObject("kSightLimitationMaxDurationKey");
                int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("c2c") : 300;
                m2.j("MicroMsg.AlbumConfigControl", "getC2CSelectMaxDuration result:%d", Integer.valueOf(iOptInt));
                if (iOptInt <= 15) {
                    return 300;
                }
                return iOptInt;
            } catch (Exception unused) {
                m2.e("MicroMsg.AlbumConfigControl", "getC2CSelectMaxDuration parse Json error!", null);
            }
        }
        m2.j("MicroMsg.AlbumConfigControl", "getC2CSelectMaxDuration default result:%d", 300);
        return 300;
    }

    public final int b() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("LimitationOnSight");
        m2.j("MicroMsg.AlbumConfigControl", "getSNSSelectMaxDuration getDynamicConfig:" + strD, null);
        int i16 = 300;
        if (TextUtils.isEmpty(strD)) {
            m2.j("MicroMsg.AlbumConfigControl", "getSNSSelectMaxDuration default result:%d", 300);
        } else {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strD).optJSONObject("kSightLimitationMaxDurationKey");
                int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("sns") : 300;
                m2.j("MicroMsg.AlbumConfigControl", "getSNSSelectMaxDuration result:%d", Integer.valueOf(iOptInt));
                if (iOptInt > 15) {
                    i16 = iOptInt;
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.AlbumConfigControl", "getSNSSelectMaxDuration parse Json error!", null);
            }
        }
        return i16 * 1000;
    }
}
