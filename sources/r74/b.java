package r74;

import b94.l3;
import b94.n3;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.pigeon.ting.Open3rdAppFromSource;
import f74.k8;
import gf5.kb0;
import gf5.tc0;
import gf5.vc0;
import org.json.JSONException;
import org.json.JSONObject;
import vj.i9;

/* loaded from: classes9.dex */
public final class b implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t4 f342971a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f342972b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kb0 f342973c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342974d;

    public b(t4 t4Var, int i16, kb0 kb0Var, String str) {
        this.f342971a = t4Var;
        this.f342972b = i16;
        this.f342973c = kb0Var;
        this.f342974d = str;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) throws JSONException {
        t4 t4Var = this.f342971a;
        if (t4Var != null) {
            t4Var.a(z16, z17);
        }
        JSONObject jSONObject = new JSONObject();
        if (z16) {
            jSONObject.put("leave_click_option", 2);
        } else if (z17) {
            jSONObject.put("leave_click_option", 1);
        }
        int iOrdinal = Open3rdAppFromSource.PLAYER.ordinal();
        int i16 = this.f342972b;
        if (i16 == iOrdinal) {
            jSONObject.put("leave_click_from", 1);
        } else if (i16 == Open3rdAppFromSource.MENU.ordinal()) {
            jSONObject.put("leave_click_from", 2);
        }
        a aVar = new a(jSONObject, this.f342974d);
        l3 l3VarIa = ((k8) ((i9) n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            ((n3) l3VarIa).j0(tc0.TingReportAction_ClickTo3rdAppJumpWindowLeaveTytToOtherApp, vc0.TingScene_Player, this.f342973c, null, aVar);
        }
    }
}
