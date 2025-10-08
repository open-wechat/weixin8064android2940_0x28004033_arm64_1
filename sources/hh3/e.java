package hh3;

import android.telephony.PhoneNumberUtils;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

@cv4.b
/* loaded from: classes13.dex */
public class e extends w {

    /* renamed from: d */
    public List f261720d = null;

    public static e da() {
        return (e) n0.c(e.class);
    }

    public static ih3.a ga() {
        String str = (String) j1.u().d().l(6, null);
        if (x8.K0(str)) {
            return null;
        }
        return new ih3.a(str, a3.f181960a.getString(R.string.kxw), 3);
    }

    public boolean aa(ih3.a aVar) throws JSONException {
        if (aVar != null) {
            String str = aVar.f270049a;
            if (PhoneNumberUtils.isGlobalPhoneNumber(str)) {
                List listFa = fa();
                Iterator it = listFa.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ih3.a aVar2 = (ih3.a) it.next();
                    if (str.equals(aVar2.f270049a)) {
                        if (x8.K0(aVar.f270050b)) {
                            aVar.f270050b = aVar2.f270050b;
                        }
                        listFa.remove(aVar2);
                    }
                }
                listFa.add(0, aVar);
                ma(listFa);
                return true;
            }
        }
        return false;
    }

    public List fa() throws JSONException {
        List list = this.f261720d;
        if (list != null) {
            return list;
        }
        this.f261720d = new LinkedList();
        String str = (String) j1.u().d().l(270337, null);
        if (x8.K0(str)) {
            m2.j("MicroMsg.SubCoreRecharge", "empty history", null);
            return this.f261720d;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i16 = 0; i16 < Math.min(jSONArray.length(), 100); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                String strOptString2 = jSONObject.optString("record");
                ih3.a aVar = !x8.K0(strOptString2) ? new ih3.a(strOptString2, strOptString, jSONObject.optString(oa.b.LOCATION), 2) : null;
                if (aVar != null) {
                    this.f261720d.add(aVar);
                }
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.SubCoreRecharge", e16, "", new Object[0]);
            String[] strArrSplit = str.split("&");
            if (strArrSplit != null && strArrSplit.length > 0) {
                for (int i17 = 0; i17 < Math.min(strArrSplit.length, 100); i17++) {
                    String[] strArrSplit2 = strArrSplit[i17].split("=");
                    if (strArrSplit2.length == 2) {
                        this.f261720d.add(new ih3.a(strArrSplit2[0], strArrSplit2[1], 2));
                    } else if (strArrSplit2.length == 1) {
                        this.f261720d.add(new ih3.a(strArrSplit2[0], "", 2));
                    }
                }
            }
        }
        m2.j("MicroMsg.SubCoreRecharge", "getMobileHistory : " + this.f261720d.size(), null);
        return this.f261720d;
    }

    public void ma(List list) throws JSONException {
        this.f261720d = list;
        if (list == null || list.size() == 0) {
            this.f261720d = new LinkedList();
        } else if (list.size() > 10) {
            for (int size = list.size() - 1; size >= 10; size--) {
                list.remove(size);
            }
        }
        JSONArray jSONArray = new JSONArray();
        for (ih3.a aVar : this.f261720d) {
            aVar.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                String str = aVar.f270049a;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("record", str);
                String str2 = aVar.f270050b;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str2);
                String str3 = aVar.f270051c;
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put(oa.b.LOCATION, str3);
            } catch (JSONException e16) {
                m2.n("MicroMsg.MallInputRecord", e16, "", new Object[0]);
                jSONObject = null;
            }
            jSONArray.put(jSONObject);
            m2.j("MicroMsg.SubCoreRecharge", "number: %s", aVar.f270050b);
        }
        jSONArray.toString();
        j1.u().d().w(270337, jSONArray.toString());
        j1.u().d().i(true);
    }
}
