package iz0;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import rg0.j1;

/* loaded from: classes10.dex */
public class u implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f275192a;

    public u(x xVar) {
        this.f275192a = xVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        t tVar = this.f275192a.f275195a;
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        Map map = (Map) bVar.a(1);
        tVar.getClass();
        tVar.f275191g = e65.u.b();
        if (tVar.f275188d) {
            m2.e("MicroMsg.LaunchAALogic", "launchAA, isLaunching!!! ignore it", null);
            tVar.f275191g.a(Boolean.FALSE);
        } else if (map == null || map.size() == 0) {
            tVar.f275191g.a(Boolean.FALSE);
        } else {
            m2.j("MicroMsg.LaunchAALogic", "launchAAByMoney, data.keySet: %s", map.keySet());
            tVar.f275188d = true;
            tVar.f275190f = map;
            tVar.f275189e = iIntValue;
            if (iIntValue == 1) {
                if (map.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE) && tVar.f275190f.containsKey("perAmount") && tVar.f275190f.containsKey("totalUserNumber") && tVar.f275190f.containsKey("launchScene") && tVar.f275190f.containsKey("chatRoomName") && tVar.f275190f.containsKey(AppMeasurement.Param.TIMESTAMP)) {
                    try {
                        String str = (String) tVar.f275190f.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        long jLongValue = ((Long) tVar.f275190f.get("perAmount")).longValue();
                        int iIntValue2 = ((Integer) tVar.f275190f.get("totalUserNumber")).intValue();
                        int iIntValue3 = ((Integer) tVar.f275190f.get("launchScene")).intValue();
                        String str2 = (String) tVar.f275190f.get("chatRoomName");
                        long jLongValue2 = ((Long) tVar.f275190f.get(AppMeasurement.Param.TIMESTAMP)).longValue();
                        m2.j("MicroMsg.LaunchAALogic", "launchAAByMoney", null);
                        j1.i();
                        j1.n().f345592b.g(new jz0.f(jLongValue, str, iIntValue2, iIntValue3, jLongValue2, str2));
                        g0.INSTANCE.idkeyStat(407L, (iIntValue2 <= 0 || iIntValue2 > 10) ? (iIntValue2 <= 10 || iIntValue2 > 20) ? (iIntValue2 <= 20 || iIntValue2 > 50) ? 16 : 15 : 14 : 13, 1L, false);
                        tVar.f275191g.b();
                    } catch (Exception e16) {
                        m2.e("MicroMsg.LaunchAALogic", "launchAAByMoney, without specific user error: %s", e16.getMessage());
                        tVar.f275191g.a(Boolean.FALSE);
                        tVar.f275188d = false;
                    }
                } else {
                    tVar.f275191g.a(Boolean.FALSE);
                    tVar.f275188d = false;
                }
            } else if (iIntValue == 2) {
                if (map.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE) && tVar.f275190f.containsKey("perAmount") && tVar.f275190f.containsKey("payerlist") && tVar.f275190f.containsKey("launchScene") && tVar.f275190f.containsKey("chatRoomName") && tVar.f275190f.containsKey(AppMeasurement.Param.TIMESTAMP)) {
                    try {
                        String str3 = (String) tVar.f275190f.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        long jLongValue3 = ((Long) tVar.f275190f.get("perAmount")).longValue();
                        List list = (List) tVar.f275190f.get("payerlist");
                        int iIntValue4 = ((Integer) tVar.f275190f.get("launchScene")).intValue();
                        String str4 = (String) tVar.f275190f.get("chatRoomName");
                        long jLongValue4 = ((Long) tVar.f275190f.get(AppMeasurement.Param.TIMESTAMP)).longValue();
                        String str5 = (String) tVar.f275190f.get("pic_cdn_url");
                        String str6 = (String) tVar.f275190f.get("pic_cdn_thumb_url");
                        String str7 = (String) tVar.f275190f.get("pf_order_no");
                        String str8 = (String) tVar.f275190f.get("pic_cdn_md5");
                        boolean zBooleanValue = ((Boolean) tVar.f275190f.get("isGroupSolitatire")).booleanValue();
                        LinkedList linkedList = new LinkedList((List) tVar.f275190f.get("payerlistGroupSolitatire"));
                        j1.i();
                        j1.n().f345592b.g(new jz0.f(jLongValue3, str3, list, iIntValue4, jLongValue4, str4, str5, str6, str7, str8, zBooleanValue, linkedList));
                        int size = list.size();
                        g0.INSTANCE.idkeyStat(407L, (size <= 0 || size > 10) ? (size <= 10 || size > 20) ? (size <= 20 || size > 50) ? 16 : 15 : 14 : 13, 1L, false);
                        tVar.f275191g.b();
                    } catch (Exception e17) {
                        m2.e("MicroMsg.LaunchAALogic", "launchAAByMoney, specific user error: %", e17.getMessage());
                        tVar.f275191g.a(Boolean.FALSE);
                        tVar.f275188d = false;
                    }
                } else {
                    tVar.f275191g.a(Boolean.FALSE);
                    tVar.f275188d = false;
                }
            }
        }
        return null;
    }
}
