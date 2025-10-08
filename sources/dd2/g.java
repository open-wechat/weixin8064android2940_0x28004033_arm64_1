package dd2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import gl.i4;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes3.dex */
public final class g extends y52.e {

    /* renamed from: e */
    public final i0 f210251e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i0 db6) {
        super(db6, z52.h.K1, "FinderLiveGiftInfo", i4.N);
        kotlin.jvm.internal.o.g(db6, "db");
        z52.f fVar = z52.h.J1;
        this.f210251e = db6;
    }

    public LinkedHashMap G0() {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = new JSONObject(j1.u().d().v(y2.USERINFO_FINDER_LIVE_GIFT_TAB_INFO_STRING_SYNC, ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LinkedList linkedList = new LinkedList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null) {
                    je.e.b(jSONArrayOptJSONArray, new f(linkedList));
                }
                kotlin.jvm.internal.o.d(next);
                linkedHashMap.put(next, linkedList);
            }
            return linkedHashMap;
        } catch (JSONException e16) {
            m2.j("Finder.FinderLiveGiftStorage", "[getLiveGiftTabInfo] e:" + e16.getMessage(), null);
            return null;
        }
    }

    public int O0(z52.h giftInfo) {
        kotlin.jvm.internal.o.g(giftInfo, "giftInfo");
        int iD = (int) this.f210251e.d("FinderLiveGiftInfo", "rewardProductId", giftInfo.convertTo());
        m2.j("Finder.FinderLiveGiftStorage", "insert gift " + giftInfo + ' ' + iD, null);
        return iD;
    }

    public List x0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f210251e.a("SELECT * FROM FinderLiveGiftInfo order by FinderLiveGiftInfo.giftIndex asc", null, 2);
        while (cursorA.moveToNext()) {
            z52.h hVar = new z52.h();
            hVar.convertFrom(cursorA);
            arrayList.add(hVar);
        }
        cursorA.close();
        return arrayList;
    }
}
