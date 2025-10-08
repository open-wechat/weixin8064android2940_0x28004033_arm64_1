package md2;

import android.text.format.DateUtils;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.gl4;
import wq4.q02;

/* loaded from: classes.dex */
public final class y4 {

    /* renamed from: a, reason: collision with root package name */
    public static final y4 f304305a = new y4();

    static {
        x52.c2 c2Var = x52.c2.f420104a;
        ((o32.h) ((oh5.n) x52.c2.f420114k).getValue()).getClass();
    }

    public final s4 a(long j16, q02 q02Var) {
        LinkedList list;
        if (q02Var != null && (list = q02Var.getList(1)) != null) {
            for (gl4 gl4Var : ph5.n0.D0(list, new u4())) {
                if (j16 == gl4Var.getLong(0) && gl4Var.getBoolean(1)) {
                    return s4.f304191e;
                }
            }
        }
        return s4.f304190d;
    }

    public final LinkedList b() {
        LinkedList linkedList = new LinkedList();
        try {
            JSONArray jSONArray = new JSONArray(rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_QUOTA_CONSUME_SHOW_STRING_SYNC, ""));
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                linkedList.add(new r4(jSONObjectOptJSONObject.optLong("noticeAmount"), jSONObjectOptJSONObject.optLong("curTime")));
            }
        } catch (JSONException unused) {
        }
        return linkedList;
    }

    public final boolean c(long j16) {
        Iterator it = b().iterator();
        while (it.hasNext()) {
            if (((r4) it.next()).f304179a == j16) {
                return !DateUtils.isToday(r1.f304180b);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.content.Context r18, wq4.kf1 r19, boolean r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.y4.d(android.content.Context, wq4.kf1, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(long j16) {
        Object next;
        LinkedList<r4> linkedListB = b();
        Iterator it = linkedListB.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((r4) next).f304179a == j16) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        r4 r4Var = (r4) next;
        if (r4Var != null) {
            r4Var.f304179a = j16;
            r4Var.f304180b = System.currentTimeMillis();
        } else {
            linkedListB.add(new r4(j16, System.currentTimeMillis()));
        }
        JSONArray jSONArray = new JSONArray();
        for (r4 r4Var2 : linkedListB) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticeAmount", r4Var2.f304179a);
            jSONObject.put("curTime", r4Var2.f304180b);
            jSONArray.put(jSONObject);
        }
        com.tencent.mm.sdk.platformtools.m2.j("QuotaUtil", "updateQuotaToastConfig noticeAmount: " + j16 + " config: " + jSONArray, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_QUOTA_CONSUME_SHOW_STRING_SYNC, jSONArray.toString());
    }
}
