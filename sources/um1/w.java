package um1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gm1.t0;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.yt;
import wq4.zt;

/* loaded from: classes8.dex */
public abstract class w {
    public static String a(Context context, int i16, CardInfo cardInfo) {
        int i17 = i16 % 10;
        if (i17 == 0) {
            return context.getString(R.string.avy);
        }
        if (i17 == 1) {
            return context.getString(R.string.avx);
        }
        if (i17 == 2) {
            return context.getString(R.string.avw);
        }
        if (i17 == 3) {
            return context.getString(R.string.avv);
        }
        if (i17 != 4) {
            return null;
        }
        return cardInfo.field_label_wording;
    }

    public static yt b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        yt ytVar = new yt();
        ytVar.f415506e = jSONObject.optString("announcement");
        ytVar.f415505d = jSONObject.optString("card_id");
        ytVar.f415507f = jSONObject.optInt("end_time", 0);
        ytVar.f415508g = jSONObject.optInt("update_time", 0);
        ytVar.f415509h = jSONObject.optString("label_wording");
        return ytVar;
    }

    public static zt c(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            m2.s("MicroMsg.CardStickyHelper", "parseLayoutItemList param obj null", null);
            return null;
        }
        zt ztVar = new zt();
        ztVar.f416364d = new LinkedList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(oa.b.ITEM_LIST);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                yt ytVarB = b(jSONArray.getJSONObject(i16));
                if (ytVarB == null || (ytVarB.f415507f <= x8.i1() && ytVarB.f415507f != 0)) {
                    m2.j("MicroMsg.CardStickyHelper", "item.end_time > Util.nowSecond()", null);
                } else {
                    ztVar.f416364d.add(ytVarB);
                }
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.CardStickyHelper", e16, "", new Object[0]);
        }
        return ztVar;
    }

    public static void d(LinkedList linkedList, int i16) {
        if (linkedList == null) {
            return;
        }
        int size = linkedList.size();
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            yt ytVar = (yt) linkedList.get(i17);
            gm1.e eVarKa = t0.Ka();
            String str = ytVar.f415505d;
            int i18 = ((size - i17) * 10) + i16;
            String str2 = ytVar.f415506e;
            int i19 = ytVar.f415507f;
            eVarKa.getClass();
            if (x8.K0(str)) {
                m2.s("MicroMsg.CardInfoStorage", "cardId null", null);
            } else {
                eVarKa.f254398d.i("UserCardInfo", "update UserCardInfo set stickyIndex=" + i18 + ", stickyAnnouncement='" + str2 + "', stickyEndTime=" + i19 + " where card_id='" + str + "'");
            }
        }
    }

    public static void e(LinkedList linkedList, int i16) {
        if (linkedList == null) {
            return;
        }
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            yt ytVar = (yt) linkedList.get(i17);
            gm1.e eVarKa = t0.Ka();
            String str = ytVar.f415505d;
            String str2 = ytVar.f415509h;
            if (str2 == null) {
                str2 = "";
            }
            eVarKa.getClass();
            eVarKa.f254398d.i("UserCardInfo", "update UserCardInfo set stickyIndex=" + i16 + ", label_wording='" + str2 + "' where card_id='" + str + "'");
        }
    }
}
