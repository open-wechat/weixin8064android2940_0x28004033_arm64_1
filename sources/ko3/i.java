package ko3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import ip1.b0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import jp1.r;
import jp1.u;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

@cv4.b
/* loaded from: classes11.dex */
public final class i extends w implements n3, lo3.e {

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f292740d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final q3 f292741e;

    /* renamed from: f, reason: collision with root package name */
    public r4 f292742f;

    /* renamed from: g, reason: collision with root package name */
    public n f292743g;

    /* renamed from: h, reason: collision with root package name */
    public r f292744h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f292745i;

    /* renamed from: m, reason: collision with root package name */
    public JSONArray f292746m;

    public i() {
        q3 q3Var = new q3(ee5.b.a("mtimer"), this);
        q3Var.setLogging(false);
        this.f292741e = q3Var;
        this.f292746m = new JSONArray();
    }

    public final f aa(String str, lo3.f fVar) throws JSONException, IllegalAccessException, InstantiationException {
        if (!this.f292745i) {
            return null;
        }
        r4 r4VarFa = fa();
        o.d(r4VarFa);
        String string = r4VarFa.getString(str, "");
        m2.j("MicroMsg.MTimer", "getKV sessionId:%s json:%s", str, string);
        if (x8.K0(string)) {
            ma(str);
            return null;
        }
        JSONObject jSONObject = new JSONObject(string);
        e eVar = f.f292729f;
        if (fVar != null) {
            return eVar.a(jSONObject, fVar);
        }
        if (jSONObject.getBoolean("o")) {
            f fVarA = eVar.a(jSONObject, fVar);
            if (fVarA != null) {
                return fVarA;
            }
            ma(str);
        }
        return null;
    }

    public final r da() {
        if (j1.a()) {
            requireAccountInitialized();
        }
        return this.f292744h;
    }

    public final r4 fa() {
        if (j1.a()) {
            requireAccountInitialized();
        }
        return this.f292742f;
    }

    public final n ga() {
        n nVar = this.f292743g;
        if (nVar != null) {
            return nVar;
        }
        o.o("userTimeSlicing");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x015b, code lost:
    
        r21 = r11;
     */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r24) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko3.i.handleMessage(android.os.Message):boolean");
    }

    public final synchronized boolean ma(String str) {
        Object objA;
        r rVarDa;
        objA = j.a(this.f292746m, str);
        if (objA != null && (rVarDa = da()) != null) {
            ((b0) rVarDa).da("MTimerReport", "unsetTask", objA, u.f281697e);
        }
        r4 r4VarFa = fa();
        o.d(r4VarFa);
        r4VarFa.remove(str);
        r4 r4VarFa2 = fa();
        o.d(r4VarFa2);
        r4VarFa2.A("_mtimer_list", this.f292746m.toString());
        m2.j("MicroMsg.MTimer", "unset key:%s keyList:%d", str, Integer.valueOf(this.f292746m.length()));
        return objA != null;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws JSONException {
        o.g(context, "context");
        String strJ = j1.b().j();
        this.f292744h = (r) n0.c(r.class);
        m2.j("MicroMsg.MTimer", "onAccountInitialized uin:%s", strJ);
        this.f292742f = r4.H("mtimer_" + strJ);
        o.d(strJ);
        r4 r4VarFa = fa();
        o.d(r4VarFa);
        this.f292743g = new n(strJ, r4VarFa);
        this.f292745i = true;
        n nVarGa = ga();
        String string = nVarGa.f292754b.getString(nVarGa.f292753a + "_time_zone", "");
        boolean zK0 = x8.K0(string);
        ArrayList arrayList = nVarGa.f292756d;
        if (zK0) {
            for (int i16 = nVarGa.f292757e; i16 <= nVarGa.f292758f; i16 += nVarGa.f292755c) {
                arrayList.add(new m(false, i16));
            }
        } else if (string != null) {
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i17);
                if (jSONObject != null) {
                    arrayList.add(new m(jSONObject.getBoolean("disable"), jSONObject.getInt("time")));
                }
            }
        }
        r4 r4VarFa2 = fa();
        o.d(r4VarFa2);
        String string2 = r4VarFa2.getString("_mtimer_list", "");
        r rVarDa = da();
        if (rVarDa != null) {
            o.d(string2);
            ((b0) rVarDa).aa("MTimerReport", "initOfflineTask", string2);
        }
        m2.j("MicroMsg.MTimer", "tastListJson:%s", string2);
        if (!x8.K0(string2)) {
            try {
                ArrayList arrayList2 = new ArrayList();
                this.f292746m = new JSONArray(string2);
                JSONArray jSONArray2 = new JSONArray(string2);
                int length2 = jSONArray2.length();
                for (int i18 = 0; i18 < length2; i18++) {
                    String string3 = jSONArray2.getString(i18);
                    if (!x8.K0(string3) && !arrayList2.contains(string3)) {
                        arrayList2.add(string3);
                        o.d(string3);
                        f fVarAa = aa(string3, null);
                        if (fVarAa != null) {
                            m2.j("MicroMsg.MTimer", "sessionId:%s, taskList add task", string3);
                            this.f292740d.add(fVarAa);
                            r rVarDa2 = da();
                            if (rVarDa2 != null) {
                                String string4 = fVarAa.a().toString();
                                o.f(string4, "toString(...)");
                                ((b0) rVarDa2).da("MTimerReport", "setTask", string4, u.f281697e);
                            }
                        }
                    }
                }
                this.f292746m = new JSONArray((Collection) arrayList2);
                if (jSONArray2.length() != this.f292746m.length()) {
                    m2.e("MicroMsg.MTimer", "new tastListJson:%s", this.f292746m.toString());
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.MTimer", e16, "init error", new Object[0]);
            }
        }
        this.f292741e.sendEmptyMessageDelayed(1, 1L);
        ((i) ((lo3.e) n0.c(lo3.e.class))).sa("mtimer_test", 24, new g(), true, true);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        this.f292745i = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        r9 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean sa(java.lang.String r17, int r18, lo3.f r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko3.i.sa(java.lang.String, int, lo3.f, boolean, boolean):boolean");
    }
}
