package ml0;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f305750d;

    public b(c cVar, JSONObject jSONObject) {
        this.f305750d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AnrReportListener", "[happen] %s", this.f305750d.toString());
    }
}
