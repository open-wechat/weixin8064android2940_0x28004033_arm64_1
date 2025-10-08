package wy;

import android.view.View;
import org.json.JSONObject;
import tw4.h4;
import tw4.p4;
import tw4.v5;

/* loaded from: classes6.dex */
public final class g implements p4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f418093a;

    public g(Object obj) {
        this.f418093a = obj;
    }

    @Override // tw4.p4
    public final void a(h4 h4Var, View view) {
        JSONObject jSONObjectOptJSONObject;
        String str;
        kotlin.jvm.internal.o.d(h4Var);
        kotlin.jvm.internal.o.d(view);
        f fVar = f.f418092d;
        if ((h4Var instanceof v5) && (str = ((v5) h4Var).f367670z) != null) {
            lq1.a.i(view, "to_user", str);
            jSONObjectOptJSONObject = (JSONObject) fVar.invoke("share_quick");
        } else {
            if (!(h4Var instanceof c)) {
                return;
            }
            o oVar = ((c) h4Var).I;
            int iOrdinal = oVar.f418106a.ordinal();
            if (iOrdinal == 0) {
                JSONObject jSONObject = oVar.f418107b;
                jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("sourceItemReportData") : null;
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
            } else if (iOrdinal == 1) {
                jSONObjectOptJSONObject = (JSONObject) fVar.invoke("share_to_friend");
            } else if (iOrdinal == 2) {
                jSONObjectOptJSONObject = (JSONObject) fVar.invoke("share_to_circle");
            } else if (iOrdinal == 3) {
                jSONObjectOptJSONObject = (JSONObject) fVar.invoke("copy_link_btn");
            } else if (iOrdinal == 4) {
                jSONObjectOptJSONObject = (JSONObject) fVar.invoke("report_btn");
            } else {
                if (iOrdinal != 5) {
                    throw new oh5.j();
                }
                jSONObjectOptJSONObject = (JSONObject) fVar.invoke("search_btn");
            }
        }
        lq1.a.h(view, "ecs_share_dialog_view");
        Object obj = this.f418093a;
        if (obj != null) {
            lq1.a.i(view, "source_report_data", obj);
        }
        lq1.a.i(view, "source_item_report_data", jSONObjectOptJSONObject);
        lq1.a.d(view, 24, 12, false);
    }
}
