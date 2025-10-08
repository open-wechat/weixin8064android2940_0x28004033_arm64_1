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
public class w implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f275194a;

    public w(x xVar) {
        this.f275194a = xVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        Map map = (Map) obj;
        t tVar = this.f275194a.f275195a;
        tVar.getClass();
        tVar.f275191g = e65.u.b();
        m2.j("MicroMsg.LaunchAALogic", "launchAAByPerson", null);
        if (tVar.f275188d) {
            m2.e("MicroMsg.LaunchAALogic", "launchAA, isLaunching!!! ignore it", null);
            tVar.f275191g.a(Boolean.FALSE);
        } else if (map == null || map.size() == 0) {
            tVar.f275191g.a(Boolean.FALSE);
        } else {
            tVar.f275188d = true;
            tVar.f275190f = map;
            tVar.f275189e = 3;
            if (map.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE) && tVar.f275190f.containsKey("totalPayAmount") && tVar.f275190f.containsKey("payerlist") && tVar.f275190f.containsKey("launchScene") && tVar.f275190f.containsKey("chatRoomName") && tVar.f275190f.containsKey(AppMeasurement.Param.TIMESTAMP)) {
                try {
                    String str = (String) tVar.f275190f.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    long jLongValue = ((Long) tVar.f275190f.get("totalPayAmount")).longValue();
                    List list = (List) tVar.f275190f.get("payerlist");
                    int iIntValue = ((Integer) tVar.f275190f.get("launchScene")).intValue();
                    String str2 = (String) tVar.f275190f.get("chatRoomName");
                    long jLongValue2 = ((Long) tVar.f275190f.get(AppMeasurement.Param.TIMESTAMP)).longValue();
                    String str3 = (String) tVar.f275190f.get("pic_cdn_url");
                    String str4 = (String) tVar.f275190f.get("pic_cdn_thumb_url");
                    String str5 = (String) tVar.f275190f.get("pf_order_no");
                    String str6 = (String) tVar.f275190f.get("pic_cdn_md5");
                    boolean zBooleanValue = ((Boolean) tVar.f275190f.get("isGroupSolitatire")).booleanValue();
                    LinkedList linkedList = new LinkedList((List) tVar.f275190f.get("payerlistGroupSolitatire"));
                    j1.i();
                    j1.n().f345592b.g(new jz0.g(str, jLongValue, list, iIntValue, str2, jLongValue2, str3, str4, str5, str6, zBooleanValue, linkedList));
                    int size = list.size();
                    g0.INSTANCE.idkeyStat(407L, (size <= 0 || size > 10) ? (size <= 10 || size > 20) ? (size <= 20 || size > 50) ? 20 : 19 : 18 : 17, 1L, false);
                    tVar.f275191g.b();
                } catch (Exception e16) {
                    m2.e("MicroMsg.LaunchAALogic", "launchAAByPerson error: %s", e16.getMessage());
                    tVar.f275191g.a(Boolean.FALSE);
                    tVar.f275188d = false;
                }
            } else {
                tVar.f275191g.a(Boolean.FALSE);
                tVar.f275188d = false;
            }
        }
        return null;
    }
}
