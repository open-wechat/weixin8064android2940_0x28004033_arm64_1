package com.tencent.mapsdk.internal;

import android.content.Context;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class rr {

    /* renamed from: a */
    public static final int f32685a = 1000;

    /* renamed from: b */
    public static final int f32686b = 11;

    /* renamed from: g */
    private static final String f32687g = "[{\"id\":0,\"index\":0,\"order\":1},{\"id\":-1,\"index\":1,\"order\":-1},{\"id\":-1,\"index\":2,\"order\":-1},{\"id\":-1,\"index\":3,\"order\":-1},{\"id\":-1,\"index\":4,\"order\":-1},{\"id\":-1,\"index\":5,\"order\":-1},{\"id\":-1,\"index\":6,\"order\":-1},{\"id\":-1,\"index\":7,\"order\":-1},{\"id\":16,\"index\":8,\"order\":-1},{\"id\":9,\"index\":9,\"order\":-1},{\"id\":10,\"index\":10,\"order\":-1},{\"id\":5,\"index\":11,\"order\":-1},{\"id\":4,\"index\":12,\"order\":-1},{\"id\":6,\"index\":13,\"order\":-1},{\"id\":7,\"index\":14,\"order\":-1},{\"id\":8,\"index\":15,\"order\":-1}]";

    /* renamed from: c */
    public volatile List<rq> f32688c;

    /* renamed from: d */
    public final Object f32689d;

    /* renamed from: e */
    public mv f32690e;

    /* renamed from: f */
    public int f32691f;

    public rr(Context context, String str) {
        Object obj = new Object();
        this.f32689d = obj;
        this.f32691f = -1;
        if (str == null) {
            this.f32690e = my.a(context);
        } else {
            this.f32690e = mx.a(context, str);
        }
        this.f32688c = new CopyOnWriteArrayList();
        String strA = this.f32690e.a(er.A);
        try {
            JSONArray jSONArray = new JSONArray(strA == null ? f32687g : strA);
            synchronized (obj) {
                this.f32688c.addAll(a(jSONArray));
            }
        } catch (Exception unused) {
        }
    }

    public static List<rq> a(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i16 = 0; i16 < length; i16++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                arrayList.add(new rq(jSONObject.getInt(oa.b.INDEX), jSONObject.getInt(d4.COL_ID), jSONObject.getInt("order")));
            } catch (Exception unused) {
                return null;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private void b() {
        this.f32688c = new CopyOnWriteArrayList();
        String strA = this.f32690e.a(er.A);
        if (strA == null) {
            strA = f32687g;
        }
        try {
            JSONArray jSONArray = new JSONArray(strA);
            synchronized (this.f32689d) {
                this.f32688c.addAll(a(jSONArray));
            }
        } catch (Exception unused) {
        }
    }

    private void b(JSONArray jSONArray) {
        List<rq> listA;
        String strA = this.f32690e.a(er.A);
        if (jSONArray == null || (listA = a(jSONArray)) == null) {
            return;
        }
        synchronized (this.f32689d) {
            this.f32688c.clear();
            this.f32688c.addAll(listA);
        }
        if (jSONArray.toString().equals(strA)) {
            return;
        }
        this.f32690e.a();
        this.f32690e.a(er.A, jSONArray.toString());
    }

    public final String a() {
        if (this.f32688c == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(128);
        for (rq rqVar : this.f32688c) {
            if (rqVar.f32683b != -1) {
                if (sb6.length() == 0) {
                    sb6.append(rqVar.f32683b);
                } else {
                    sb6.append(",");
                    sb6.append(rqVar.f32683b);
                }
            } else if (sb6.length() == 0) {
                sb6.append(0);
            } else {
                sb6.append(",");
            }
        }
        return sb6.toString();
    }

    public final int b(int i16) {
        synchronized (this.f32689d) {
            if (this.f32688c != null && this.f32688c.size() != 0 && i16 >= 0) {
                if ((i16 >= 8 && i16 <= 19) || this.f32691f >= 1000) {
                    return i16 + 1000;
                }
                if (i16 > 19 && i16 < 1000) {
                    return i16 - 11;
                }
                for (rq rqVar : this.f32688c) {
                    if (i16 == rqVar.f32682a) {
                        if (i16 == 0 && rqVar.f32683b == 0 && this.f32691f <= 0) {
                            return 1000;
                        }
                        return rqVar.f32684c;
                    }
                }
                return i16;
            }
            return i16;
        }
    }

    public final rq a(int i16) {
        int i17;
        synchronized (this.f32689d) {
            if (this.f32688c != null && this.f32688c.size() != 0 && i16 >= 0 && i16 - 1000 < this.f32688c.size()) {
                this.f32691f = i16;
                if (i16 >= 1000) {
                    return this.f32688c.get(i17);
                }
                if (i16 > 8 && i16 < 989) {
                    int i18 = i16 + 11;
                    if (i18 >= this.f32688c.size()) {
                        return null;
                    }
                    return this.f32688c.get(i18);
                }
                for (rq rqVar : this.f32688c) {
                    if (rqVar.f32684c == i16) {
                        return rqVar;
                    }
                }
                return this.f32688c.get(0);
            }
            return null;
        }
    }

    private void a(ne neVar) {
        rq rqVarA;
        if (neVar == null || (rqVarA = a(this.f32691f)) == null) {
            return;
        }
        neVar.f31949k.b(rqVarA.f32682a);
    }
}
