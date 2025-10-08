package com.tencent.mapsdk.internal;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class qb extends AsyncTask<Object, Void, Void> {

    /* renamed from: a */
    public static final int f32307a = 10000;

    /* renamed from: b */
    final Handler f32308b = new Handler(Looper.myLooper()) { // from class: com.tencent.mapsdk.internal.qb.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 10000) {
                return;
            }
            qb qbVar = new qb(qb.this.f32309c, qb.this.f32310d, qb.this.f32311e, qb.this.f32312f, qb.this.f32314h);
            qb.this.f32314h.add(qbVar);
            qbVar.execute(new Object[0]);
        }
    };

    /* renamed from: c */
    private final Handler f32309c;

    /* renamed from: d */
    private final String f32310d;

    /* renamed from: e */
    private final String f32311e;

    /* renamed from: f */
    private final c f32312f;

    /* renamed from: g */
    private b f32313g;

    /* renamed from: h */
    private final List<AsyncTask> f32314h;

    /* renamed from: com.tencent.mapsdk.internal.qb$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 10000) {
                return;
            }
            qb qbVar = new qb(qb.this.f32309c, qb.this.f32310d, qb.this.f32311e, qb.this.f32312f, qb.this.f32314h);
            qb.this.f32314h.add(qbVar);
            qbVar.execute(new Object[0]);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.qb$2 */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f32316a;

        public AnonymousClass2(JSONObject jSONObject) {
            this.f32316a = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            qb.this.f32312f.a(qb.this.f32313g, this.f32316a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.qb$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            qb.this.f32312f.c();
        }
    }

    public enum a {
        NETWORK_ERROR(1000),
        INTERNAL_ERROR(1001);


        /* renamed from: c */
        public final int f32322c;

        a(int i16) {
            this.f32322c = i16;
        }
    }

    public static class b implements JsonParser {

        /* renamed from: a */
        public fx f32323a;

        /* renamed from: b */
        public JSONArray f32324b;

        /* renamed from: c */
        public JSONObject f32325c;

        /* renamed from: d */
        public qg f32326d;

        /* renamed from: e */
        public int f32327e = sa.f32733c;

        /* renamed from: f */
        public boolean f32328f;

        /* renamed from: g */
        public JSONObject f32329g;

        @Override // com.tencent.map.tools.json.JsonParser
        public void parse(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cfg");
            this.f32329g = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                this.f32324b = jSONObjectOptJSONObject.optJSONObject("custom_map_style").optJSONArray("style_list");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("indoor_map");
                if (jSONObjectOptJSONObject2 != null) {
                    int iOptInt = jSONObjectOptJSONObject2.optInt("enable", -1);
                    int iOptInt2 = jSONObjectOptJSONObject2.optInt("type", -1);
                    if (iOptInt != -1 && iOptInt2 != -1) {
                        this.f32323a = new fx(iOptInt, iOptInt2, jSONObjectOptJSONObject2.optJSONArray("building_list"));
                    }
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("custom_layer");
                if (jSONObjectOptJSONObject3 != null) {
                    this.f32326d = (qg) JsonUtils.parseToModel(jSONObjectOptJSONObject3, qg.class, new Object[0]);
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("event_map");
                if (jSONObjectOptJSONObject4 != null) {
                    this.f32327e = jSONObjectOptJSONObject4.optInt("enable", sa.f32733c);
                }
                this.f32325c = jSONObjectOptJSONObject.optJSONObject("data_layer");
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("l4_render");
                if (jSONObjectOptJSONObject5 != null) {
                    this.f32328f = jSONObjectOptJSONObject5.optInt("enable", -1) == 1;
                }
            }
        }
    }

    public interface c extends TencentMap.OnAuthResultCallback {
        void a(b bVar, JSONObject jSONObject);

        void c();
    }

    public qb(Handler handler, String str, String str2, c cVar, List<AsyncTask> list) {
        this.f32309c = handler;
        this.f32312f = cVar;
        this.f32310d = TextUtils.isEmpty(str) ? "" : str;
        this.f32311e = TextUtils.isEmpty(str2) ? "" : str2;
        this.f32314h = list;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ Void doInBackground(Object[] objArr) {
        this.f32309c.post(new AnonymousClass3());
        boolean zA = a();
        if (hn.f31248i == 2) {
            this.f32308b.sendEmptyMessageDelayed(10000, 10000L);
        }
        if (zA || this.f32309c == null) {
            return null;
        }
        ga gaVar = new ga();
        gaVar.f30991f = 3;
        this.f32309c.sendMessage(this.f32309c.obtainMessage(3, gaVar));
        return null;
    }

    private boolean a() {
        String strOptString;
        int iOptInt;
        dk dkVar = (dk) cp.a(dk.class);
        if (dkVar == null) {
            this.f32312f.onAuthFail(a.INTERNAL_ERROR.f32322c, "Native environment not ready");
            return false;
        }
        cx cxVar = (cx) dkVar.i();
        String strA = hn.a();
        String str = this.f32310d;
        String strM = hn.m();
        String str2 = this.f32311e;
        String strH = hn.h();
        String strD = hn.d();
        int iJ = hn.j();
        String strK = hn.k();
        String strN = hn.n();
        String strC = hn.c();
        String strG = hn.g();
        NetResponse netResponseCheckAuth = cxVar.checkAuth(strA, str, strM, str2, strH, strD, iJ, strK, strN, strC, TextUtils.isEmpty(strG) ? "0" : "wifi".equals(strG) ? "2" : "1");
        hn.f31249j = Calendar.getInstance().get(1);
        hn.f31250k = Calendar.getInstance().get(2);
        hn.f31251l = Calendar.getInstance().get(5);
        if (netResponseCheckAuth == null) {
            this.f32312f.onAuthFail(a.NETWORK_ERROR.f32322c, "Network resp null");
            return false;
        }
        String str3 = netResponseCheckAuth.charset;
        if (netResponseCheckAuth.errorCode != 0) {
            this.f32312f.onAuthFail(a.NETWORK_ERROR.f32322c, "Network resp error[" + netResponseCheckAuth.errorCode + "]:" + netResponseCheckAuth.exception);
            return false;
        }
        byte[] bArr = netResponseCheckAuth.data;
        if (bArr == null || bArr.length <= 0) {
            this.f32312f.onAuthFail(a.NETWORK_ERROR.f32322c, "Network resp data null or 0");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, str3));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("info");
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("error");
                strOptString = jSONObjectOptJSONObject.optString("msg");
            } else {
                strOptString = null;
                iOptInt = 0;
            }
            if (iOptInt != 0) {
                a(iOptInt, strOptString);
                if (iOptInt < -400) {
                    hn.f31248i = -1;
                } else {
                    hn.f31248i = 1;
                }
                this.f32312f.onAuthFail(iOptInt, strOptString);
            } else if (jSONObjectOptJSONObject != null) {
                hn.f31248i = 0;
                this.f32312f.onAuthSuccess();
            } else {
                this.f32312f.onAuthFail(a.NETWORK_ERROR.f32322c, "Network environment error");
            }
            this.f32313g = (b) JsonUtils.parseToModel(jSONObject.optJSONObject("detail"), b.class, new Object[0]);
            this.f32309c.post(new AnonymousClass2(jSONObject));
            return hn.f31248i == 0;
        } catch (Exception e16) {
            this.f32312f.onAuthFail(a.INTERNAL_ERROR.f32322c, "Internal error exception: " + e16.fillInStackTrace().getMessage());
            return false;
        }
    }

    private static String b() {
        String strG = hn.g();
        return TextUtils.isEmpty(strG) ? "0" : "wifi".equals(strG) ? "2" : "1";
    }

    private Void c() {
        this.f32309c.post(new AnonymousClass3());
        boolean zA = a();
        if (hn.f31248i == 2) {
            this.f32308b.sendEmptyMessageDelayed(10000, 10000L);
        }
        if (zA || this.f32309c == null) {
            return null;
        }
        ga gaVar = new ga();
        gaVar.f30991f = 3;
        this.f32309c.sendMessage(this.f32309c.obtainMessage(3, gaVar));
        return null;
    }

    private Handler d() {
        return this.f32308b;
    }

    private void e() {
        if (this.f32309c != null) {
            ga gaVar = new ga();
            gaVar.f30991f = 3;
            this.f32309c.sendMessage(this.f32309c.obtainMessage(3, gaVar));
        }
    }

    private void b(JSONObject jSONObject) {
        this.f32313g = (b) JsonUtils.parseToModel(jSONObject.optJSONObject("detail"), b.class, new Object[0]);
        this.f32309c.post(new AnonymousClass2(jSONObject));
    }

    private void a(JSONObject jSONObject) {
        String strOptString;
        int iOptInt;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("info");
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("error");
            strOptString = jSONObjectOptJSONObject.optString("msg");
        } else {
            strOptString = null;
            iOptInt = 0;
        }
        if (iOptInt == 0) {
            if (jSONObjectOptJSONObject != null) {
                hn.f31248i = 0;
                this.f32312f.onAuthSuccess();
                return;
            } else {
                this.f32312f.onAuthFail(a.NETWORK_ERROR.f32322c, "Network environment error");
                return;
            }
        }
        a(iOptInt, strOptString);
        if (iOptInt < -400) {
            hn.f31248i = -1;
        } else {
            hn.f31248i = 1;
        }
        this.f32312f.onAuthFail(iOptInt, strOptString);
    }

    private static void a(int i16, String str) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add("\u817e\u8baf\u5730\u56fe\u9274\u6743\u5931\u8d25\uff0c\u8bf7\u8bbf\u95ee lbs.qq.com \u68c0\u67e5 key \u914d\u7f6e");
        arrayList.add("\u9519\u8bef\u7801\uff1a".concat(String.valueOf(i16)));
        arrayList.add("\u9519\u8bef\u4fe1\u606f\uff1a".concat(String.valueOf(str)));
        StringBuilder sb6 = new StringBuilder(1024);
        char[] cArr = new char[81];
        Arrays.fill(cArr, '*');
        cArr[80] = '\n';
        sb6.append(cArr);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
        }
        sb6.append(cArr);
    }
}
