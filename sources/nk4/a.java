package nk4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.container.MMCommonActivity;
import d05.j0;
import gj4.j;
import gj4.y2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f312515d = new a();

    @Override // gj4.q2
    public boolean a(j env, y2 msg) {
        o.g(env, "env");
        o.g(msg, "msg");
        Integer num = (Integer) msg.f247333a.get("enterScene");
        int iIntValue = num != null ? num.intValue() : 18;
        String str = (String) msg.f247333a.get("templateInfo");
        if (str == null) {
            str = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("enterScene", iIntValue);
            Result.m311constructorimpl(jSONObject.put("templateInfo", new JSONObject(str)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Intent intent = new Intent(env.f247396a, (Class<?>) MMCommonActivity.class);
        j0.a(intent, b.class);
        intent.putExtra("KEY_JSON_STRING", jSONObject.toString());
        Context context = env.f247396a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/finder/JsApiOpenFinderCamera", "openFinderCameraView", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/finder/JsApiOpenFinderCamera", "openFinderCameraView", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        m2.j("JsApiOpenFinderCamera", "openFinderCameraView json: " + jSONObject, null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 544;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderCamera";
    }
}
