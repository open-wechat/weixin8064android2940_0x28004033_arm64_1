package ni2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedDataStruct;
import com.tencent.mm.autogen.mmdata.rpt.LiveAudienceCommodityLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wk5.i0;
import wq4.wq4;

/* loaded from: classes3.dex */
public final class a extends UIComponent {

    /* renamed from: d */
    public final String f311573d;

    /* renamed from: e */
    public wq4 f311574e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f311573d = "Finder.FinderLiveOrderReportUIC";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B3(String event, Map map) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String str = "";
        o.g(event, "event");
        o.g(map, "map");
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put(str2, str3);
            }
        } catch (Throwable unused) {
        }
        String string9 = jSONObject.toString();
        o.f(string9, "toString(...)");
        LiveAudienceCommodityLogStruct liveAudienceCommodityLogStruct = new LiveAudienceCommodityLogStruct();
        wq4 wq4Var = this.f311574e;
        if (wq4Var == null || (string = wq4Var.getString(0)) == null) {
            string = "";
        }
        boolean z16 = true;
        liveAudienceCommodityLogStruct.f55733d = liveAudienceCommodityLogStruct.b("LiveID", string, true);
        wq4 wq4Var2 = this.f311574e;
        if (wq4Var2 == null || (string2 = wq4Var2.getString(1)) == null) {
            string2 = "";
        }
        liveAudienceCommodityLogStruct.f55734e = liveAudienceCommodityLogStruct.b("FeedID", string2, true);
        wq4 wq4Var3 = this.f311574e;
        if (wq4Var3 == null || (string3 = wq4Var3.getString(2)) == null) {
            string3 = "";
        }
        liveAudienceCommodityLogStruct.f55735f = liveAudienceCommodityLogStruct.b("UserName", string3, true);
        wq4 wq4Var4 = this.f311574e;
        if (wq4Var4 == null || (string4 = wq4Var4.getString(3)) == null) {
            string4 = "";
        }
        liveAudienceCommodityLogStruct.f55736g = liveAudienceCommodityLogStruct.b("SessionID", string4, true);
        wq4 wq4Var5 = this.f311574e;
        if (wq4Var5 == null || (string5 = wq4Var5.getString(4)) == null) {
            string5 = "";
        }
        liveAudienceCommodityLogStruct.f55737h = liveAudienceCommodityLogStruct.b("CommentScene", string5, true);
        wq4 wq4Var6 = this.f311574e;
        if (wq4Var6 == null || (string6 = wq4Var6.getString(5)) == null) {
            string6 = "";
        }
        liveAudienceCommodityLogStruct.f55738i = liveAudienceCommodityLogStruct.b("ContextId", string6, true);
        wq4 wq4Var7 = this.f311574e;
        if (wq4Var7 == null || (string7 = wq4Var7.getString(6)) == null) {
            string7 = "";
        }
        liveAudienceCommodityLogStruct.f55739j = liveAudienceCommodityLogStruct.b("SessionBuffer", string7, true);
        wq4 wq4Var8 = this.f311574e;
        liveAudienceCommodityLogStruct.f55740k = wq4Var8 != null ? wq4Var8.getInteger(7) : 0;
        wq4 wq4Var9 = this.f311574e;
        if (wq4Var9 != null && (string8 = wq4Var9.getString(8)) != null) {
            str = string8;
        }
        liveAudienceCommodityLogStruct.f55741l = liveAudienceCommodityLogStruct.b("chnl_extra", str, true);
        liveAudienceCommodityLogStruct.p(event);
        liveAudienceCommodityLogStruct.q(i0.r(string9, ",", ";", false));
        liveAudienceCommodityLogStruct.k();
        boolean z17 = liveAudienceCommodityLogStruct instanceof FinderFeedDataStruct;
        String str4 = this.f311573d;
        if (!z17) {
            String strN = liveAudienceCommodityLogStruct.n();
            o.f(strN, "toShowString(...)");
            m2.j(str4, "report23782 ".concat(i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
            return;
        }
        FinderFeedDataStruct finderFeedDataStruct = (FinderFeedDataStruct) liveAudienceCommodityLogStruct;
        String str5 = finderFeedDataStruct.f53943k;
        try {
            FinderFeedDataStruct finderFeedDataStruct2 = (FinderFeedDataStruct) liveAudienceCommodityLogStruct;
            String str6 = ((FinderFeedDataStruct) liveAudienceCommodityLogStruct).f53943k;
            if (str6 != null && str6.length() != 0) {
                z16 = false;
            }
            finderFeedDataStruct2.p(!z16 ? "..." : str5);
            String strN2 = liveAudienceCommodityLogStruct.n();
            o.f(strN2, "toShowString(...)");
            m2.j(str4, "report18054 ".concat(i0.r(strN2, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        } finally {
            finderFeedDataStruct.p(str5);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        wq4 wq4Var = new wq4();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("ORDER_REPORT_STRUCT");
        if (byteArrayExtra == null) {
            wq4Var = null;
        } else {
            try {
                wq4Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f311574e = wq4Var;
    }
}
