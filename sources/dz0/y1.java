package dz0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.j51;

/* loaded from: classes2.dex */
public final class y1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f217518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f217519b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f217520c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f217521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f217522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f217523f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f217524g;

    public y1(d2 d2Var, String str, Context context, JSONObject jSONObject, String str2, boolean z16, Map map) {
        this.f217518a = d2Var;
        this.f217519b = str;
        this.f217520c = context;
        this.f217521d = jSONObject;
        this.f217522e = str2;
        this.f217523f = z16;
        this.f217524g = map;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        String username;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            boolean z16 = true;
            LinkedList list = ((j51) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getContactList(...)");
            FinderContact finderContact = (FinderContact) ph5.n0.X(list);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            d2 d2Var = this.f217518a;
            HashMap map = d2Var.f217118f;
            LinkedList list2 = ((j51) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list2, "getContactList(...)");
            Object objX = ph5.n0.X(list2);
            String str = this.f217519b;
            map.put(str, objX);
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(username);
            String str2 = this.f217522e;
            Context context = this.f217520c;
            if (zK0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "username nil", null);
                z16 = false;
                tw4.u7.makeText(context, R.string.clo, 0).show();
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder("0,2,");
                sb6.append(str);
                sb6.append(",2,");
                sb6.append(str2 != null ? str2 : "");
                g0Var.kvStat(21172, sb6.toString());
            } else {
                d2Var.Db(username, context, context, this.f217521d);
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                StringBuilder sb7 = new StringBuilder("0,2,");
                sb7.append(str);
                sb7.append(",1,");
                sb7.append(str2 != null ? str2 : "");
                g0Var2.kvStat(21172, sb7.toString());
            }
            if (this.f217523f) {
                d2Var.qc(this.f217524g, z16);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "cgi failed.", null);
        }
        return oh5.f0.f319900a;
    }
}
