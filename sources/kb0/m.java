package kb0;

import android.content.Context;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.VoIPMobileReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@cv4.b
/* loaded from: classes13.dex */
public class m extends w implements n80.n {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentMap f288025d = new ConcurrentHashMap();

    public final mb0.a aa(String str) {
        ConcurrentMap concurrentMap = this.f288025d;
        mb0.a aVar = (mb0.a) ((ConcurrentHashMap) concurrentMap).get(str);
        if (aVar == null && (aVar = (mb0.a) ((ConcurrentHashMap) concurrentMap).get("0")) != null) {
            ((ConcurrentHashMap) concurrentMap).put(str, aVar);
        }
        return aVar;
    }

    public void da(String roomUin, int i16) {
        m2.j("MicroMsg.VoIPFeatureReportService", "newInstance %s", roomUin);
        mb0.a aVar = new mb0.a();
        kotlin.jvm.internal.o.g(roomUin, "roomUin");
        aVar.f303738a = roomUin;
        aVar.f303741d = i16;
        ((ConcurrentHashMap) this.f288025d).put(roomUin, aVar);
    }

    public void fa(String str, boolean z16, int i16) {
        mb0.a aVarAa = aa(str);
        if (aVarAa != null) {
            if (aVarAa.f303743f < 1) {
                aVarAa.f303743f = 1;
            }
            VoIPMobileReportStruct voIPMobileReportStruct = new VoIPMobileReportStruct();
            voIPMobileReportStruct.f58719e = voIPMobileReportStruct.b("RoomUin", aVarAa.f303738a, true);
            voIPMobileReportStruct.f58721g = aVarAa.f303739b;
            voIPMobileReportStruct.f58720f = aVarAa.f303740c;
            voIPMobileReportStruct.f58718d = aVarAa.f303741d;
            voIPMobileReportStruct.f58722h = 1;
            voIPMobileReportStruct.f58723i = 10;
            voIPMobileReportStruct.f58724j = z16 ? 1 : 0;
            voIPMobileReportStruct.o();
            voIPMobileReportStruct.k();
        }
    }

    public void ga(String str, boolean z16, int i16) {
        mb0.a aVarAa = aa(str);
        if (aVarAa != null) {
            if (aVarAa.f303743f < 1) {
                aVarAa.f303743f = 1;
            }
            VoIPMobileReportStruct voIPMobileReportStruct = new VoIPMobileReportStruct();
            voIPMobileReportStruct.f58719e = voIPMobileReportStruct.b("RoomUin", aVarAa.f303738a, true);
            voIPMobileReportStruct.f58721g = aVarAa.f303739b;
            voIPMobileReportStruct.f58720f = aVarAa.f303740c;
            voIPMobileReportStruct.f58718d = aVarAa.f303741d;
            voIPMobileReportStruct.f58722h = 1;
            voIPMobileReportStruct.f58723i = 11;
            voIPMobileReportStruct.f58724j = z16 ? 1 : 0;
            voIPMobileReportStruct.o();
            voIPMobileReportStruct.k();
        }
    }

    public void ma(String roomUin, int i16, int i17, int i18) {
        mb0.a aVarAa = aa(roomUin);
        if (aVarAa != null) {
            kotlin.jvm.internal.o.g(roomUin, "roomUin");
            aVarAa.f303738a = roomUin;
            aVarAa.f303739b = i16;
            aVarAa.f303740c = i17;
            if (aVarAa.f303742e) {
                aVarAa.a();
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        ((ConcurrentHashMap) this.f288025d).clear();
    }

    public void sa(String str, int i16, int i17) {
        mb0.a aVarAa = aa(str);
        if (aVarAa != null) {
            aVarAa.a();
        }
    }

    public void ya(String str) {
        m2.j("MicroMsg.VoIPFeatureReportService", "release %s", str);
        mb0.a aVarAa = aa(str);
        if (aVarAa != null) {
            aVarAa.f303738a = "";
            aVarAa.f303739b = 0;
            aVarAa.f303740c = 0;
            aVarAa.f303741d = 0;
            aVarAa.f303743f = -1;
            aVarAa.f303742e = false;
            ((ConcurrentHashMap) this.f288025d).remove(str);
        }
    }
}
