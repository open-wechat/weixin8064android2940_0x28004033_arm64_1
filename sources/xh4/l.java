package xh4;

import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/l;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class l extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null || !jSONObject.has("bizName") || !jSONObject.has("bizKey")) {
            this.f134947f.a("Require bizName and bizKey");
            return;
        }
        String strOptString = jSONObject.optString("bizName");
        int i16 = (!kotlin.jvm.internal.o.b(strOptString, "k1kVideo") && kotlin.jvm.internal.o.b(strOptString, oa.a.SEARCH)) ? 30 : 27;
        String strOptString2 = jSONObject.optString("bizKey");
        kotlin.jvm.internal.o.d(strOptString2);
        l0 l0Var = (l0) n0.c(l0.class);
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = strOptString2;
        multiTaskInfo.field_type = i16;
        this.f134947f.c(c1.k(new oh5.l("data", Integer.valueOf(((p1) l0Var).sa(multiTaskInfo) ? 1 : 0))));
    }
}
