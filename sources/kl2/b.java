package kl2;

import ah0.v;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.p5;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f291323a = new b();

    public final void a(Context context, String eid, int i16, long j16, long j17, String topicName) throws JSONException {
        o.g(context, "context");
        o.g(eid, "eid");
        o.g(topicName, "topicName");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("feedid", v.t(j16));
            jSONObject.put("topicid", v.t(j17));
            jSONObject.put("topicname", topicName);
        } catch (JSONException unused) {
        }
        p5 p5Var = p5.f230556a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        p5.e(p5Var, jzVar != null ? jzVar.J3() : null, eid, i16, jSONObject, false, 16, null);
    }
}
