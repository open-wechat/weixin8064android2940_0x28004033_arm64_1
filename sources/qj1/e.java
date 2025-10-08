package qj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f337598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f337599e;

    public e(f fVar, JSONObject jSONObject) {
        this.f337599e = fVar;
        this.f337598d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = this.f337598d.toString();
        pj1.d dVar = this.f337599e.f337600a;
        try {
            if (x8.K0("requestCompleted")) {
                return;
            }
            if (string == null) {
                string = "";
            }
            Object[] objArr = new Object[2];
            objArr[0] = "requestCompleted";
            objArr[1] = (x8.K0(string) || string.length() <= 50) ? string : string.substring(0, 50);
            m2.j("MicroMsg.Box.BoxJsEventNotifier", "notifyJsEvent %s %s", objArr);
            dVar.J().evaluateJavascript(String.format("javascript:boxJSApi['%s'] && boxJSApi.%s(%s)", "requestCompleted", "requestCompleted", string), null);
        } catch (Exception e16) {
            m2.n("MicroMsg.Box.BoxJsEventNotifier", e16, "notifyJsEvent", new Object[0]);
        }
    }
}
