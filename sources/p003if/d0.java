package p003if;

import com.tencent.mm.sdk.platformtools.m2;
import kf.e;
import org.json.JSONException;
import org.json.JSONObject;
import t81.b0;
import t81.o0;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f269635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f269636e;

    public d0(e0 e0Var, String str) {
        this.f269636e = e0Var;
        this.f269635d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        e0 e0Var = this.f269636e;
        f fVar = e0Var.f269640a;
        boolean z16 = f.P1;
        if (fVar.U()) {
            e eVar = e0Var.f269640a.f269647i;
            String str = this.f269635d;
            b0 b0Var = (b0) eVar;
            b0Var.getClass();
            try {
                JSONObject jSONObjectB = b0Var.b();
                jSONObjectB.put("subtitle", str);
                b0Var.a(new o0(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onVideoUpdateSubtitle fail", e16);
            }
        }
    }
}
