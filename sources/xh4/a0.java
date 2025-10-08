package xh4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import ph5.d0;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.i0;
import yt4.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/a0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class a0 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public final int f423909g = 10;

    /* renamed from: h, reason: collision with root package name */
    public final int f423910h = 11;

    /* renamed from: i, reason: collision with root package name */
    public final int f423911i = 1;

    /* renamed from: m, reason: collision with root package name */
    public final int f423912m = 6;

    /* renamed from: n, reason: collision with root package name */
    public final int f423913n = 11;

    /* renamed from: o, reason: collision with root package name */
    public final int f423914o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final int f423915p = 2;

    /* renamed from: q, reason: collision with root package name */
    public final int f423916q = 3;

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        h0 h0Var;
        g0 g0Var;
        int i16 = jSONObject != null ? jSONObject.getInt("capability") : 0;
        int i17 = -1;
        int i18 = jSONObject != null ? jSONObject.getInt("authScene") : -1;
        if (i16 == this.f423911i) {
            h0Var = h0.LOCAION;
        } else if (i16 == this.f423912m) {
            h0Var = h0.STORAGE;
        } else {
            if (i16 != this.f423913n) {
                m2.e("MicroMsg.systemCapabilityAuthorizationStatus", "capability error: " + i16, null);
                this.f134947f.a("capability error: " + i16);
                return;
            }
            h0Var = h0.CAMERA;
        }
        if (i18 == this.f423909g) {
            g0Var = g0.f439607r;
        } else {
            if (i18 != this.f423910h) {
                m2.e("MicroMsg.systemCapabilityAuthorizationStatus", "authScene error: " + i18, null);
                this.f134947f.a("authScene error: " + i18);
                return;
            }
            g0Var = g0.f439608s;
        }
        Context contextC = c();
        Activity activity = contextC instanceof Activity ? (Activity) contextC : null;
        if (activity != null) {
            HashMap map = zt4.i.f447424a;
            Set setEntrySet = zt4.i.f447425b.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (((Map.Entry) obj).getValue() == h0Var) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it.next()).getKey());
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                i0 i0VarPa = ((e1) ((n0) bv4.n0.c(n0.class))).Pa(activity, (String) it5.next(), g0Var.f439617e);
                if (i0VarPa == i0.SYSTEM_REFUSE) {
                    i17 = this.f423915p;
                } else {
                    i0 i0Var = i0.BUSINESS_REFUSE;
                    int i19 = this.f423916q;
                    if (i0VarPa == i0Var) {
                        i17 = i19;
                    }
                    if (i0VarPa == i0.GRANTED && i17 != i19) {
                        i17 = this.f423914o;
                    }
                    if (i0VarPa == i0.ERROR) {
                        m2.e("MicroMsg.systemCapabilityAuthorizationStatus", "IPluginSensitive.PERMISSION_RESULT.ERROR = " + i0VarPa.f439641d, null);
                    }
                }
            }
        }
        this.f134947f.c(c1.j(new oh5.l("retCode", 0), new oh5.l("status", Integer.valueOf(i17)), new oh5.l("locationSystemAuthorizationStatus", 0), new oh5.l("accuracyAuthorization", Boolean.FALSE), new oh5.l("isLocationAuthExptEnable", Boolean.TRUE)));
    }
}
