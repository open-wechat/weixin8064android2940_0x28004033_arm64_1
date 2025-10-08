package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public static final o4 f230526a = new o4();

    public final void a(Context context, int i16, String activityId, String feedId) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(activityId, "activityId");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activityid", activityId);
            jSONObject.put("feedid", feedId);
        } catch (JSONException unused) {
        }
        p5 p5Var = p5.f230556a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "link_activity", i16, jSONObject, false, 16, null);
    }

    public final void b(Context context, int i16, String str, String poiTag, double d16, String str2) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(poiTag, "poiTag");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("poi_name", str);
            jSONObject.put("geo_distance", String.valueOf((int) d16));
            jSONObject.put("content", str2 == null ? "" : str2);
        } catch (JSONException unused) {
        }
        p5 p5Var = p5.f230556a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        p5.e(p5Var, jzVar != null ? jzVar.J3() : null, poiTag, i16, jSONObject, false, 16, null);
    }
}
