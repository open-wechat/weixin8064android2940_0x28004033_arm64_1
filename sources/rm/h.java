package rm;

import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import gl.y5;
import ht4.e0;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class h extends y5 {

    /* renamed from: v, reason: collision with root package name */
    public static final e0 f346925v = y5.initAutoDBInfo(h.class);

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f346926t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f346927u = new LinkedList();

    public h() {
        this.field_queryState = 0;
    }

    public static String D0(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GroupToolItem groupToolItem = (GroupToolItem) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(d4.COL_USERNAME, groupToolItem.f60756d);
                jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, groupToolItem.f60757e);
                jSONObject.put(d4.COL_UPDATETIME, groupToolItem.f60758f);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.roomtools.GroupTools", "getToolsJsonStr() Exception:%s", e16.getMessage());
        }
        return jSONArray.toString();
    }

    public boolean E0() {
        return this.f346926t.size() >= 8;
    }

    @Override // gl.y5, ht4.f0
    public void convertFrom(Cursor cursor) throws JSONException {
        super.convertFrom(cursor);
        LinkedList linkedList = this.f346926t;
        linkedList.clear();
        if (!x8.K0(this.field_stickToollist)) {
            try {
                JSONArray jSONArray = new JSONArray(this.field_stickToollist);
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getString(i16));
                    GroupToolItem groupToolItem = new GroupToolItem();
                    String string = jSONObject.getString(d4.COL_USERNAME);
                    if (string == null) {
                        string = "";
                    }
                    groupToolItem.f60756d = string;
                    String string2 = jSONObject.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
                    if (string2 == null) {
                        string2 = "";
                    }
                    groupToolItem.f60757e = string2;
                    linkedList.add(groupToolItem);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.roomtools.GroupTools", "parseStickTools() Exception:%s", e16.getMessage());
            }
        }
        LinkedList linkedList2 = this.f346927u;
        linkedList2.clear();
        if (x8.K0(this.field_recentUseToolList)) {
            return;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(this.field_recentUseToolList);
            int length2 = jSONArray2.length();
            for (int i17 = 0; i17 < length2; i17++) {
                JSONObject jSONObject2 = new JSONObject(jSONArray2.getString(i17));
                GroupToolItem groupToolItem2 = new GroupToolItem();
                String string3 = jSONObject2.getString(d4.COL_USERNAME);
                if (string3 == null) {
                    string3 = "";
                }
                groupToolItem2.f60756d = string3;
                String string4 = jSONObject2.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
                if (string4 == null) {
                    string4 = "";
                }
                groupToolItem2.f60757e = string4;
                groupToolItem2.f60758f = jSONObject2.getLong(d4.COL_UPDATETIME);
                linkedList2.add(groupToolItem2);
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.roomtools.GroupTools", "parseRecentUseTools() Exception:%s", e17.getMessage());
        }
    }

    public boolean equals(Object obj) {
        return x8.D0(((h) obj).field_chatroomname, this.field_chatroomname);
    }

    @Override // gl.y5, ht4.f0
    public e0 getDBInfo() {
        return f346925v;
    }

    public void y0(GroupToolItem groupToolItem) {
        LinkedList linkedList = this.f346927u;
        if (linkedList.contains(groupToolItem)) {
            linkedList.remove(groupToolItem);
        }
        linkedList.add(groupToolItem);
        Collections.sort(linkedList, new g(this));
        if (linkedList.size() > 20) {
            linkedList.remove(linkedList.size() - 1);
        }
        this.field_recentUseToolList = D0(linkedList);
    }
}
