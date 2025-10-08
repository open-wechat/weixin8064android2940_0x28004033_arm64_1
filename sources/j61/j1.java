package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f277517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f277518f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k1 f277519g;

    public j1(k1 k1Var, JSONObject jSONObject, t8 t8Var, int i16) {
        this.f277519g = k1Var;
        this.f277516d = jSONObject;
        this.f277517e = t8Var;
        this.f277518f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strOptString = this.f277516d.optString("color", "");
        t8 t8Var = this.f277517e;
        p5 pageView = t8Var.getRuntime().d0().getPageView();
        k1 k1Var = this.f277519g;
        int i16 = this.f277518f;
        if (pageView == null) {
            t8Var.a(i16, k1Var.o("fail:page don't exist"));
            return;
        }
        if (strOptString.equals("white") || strOptString.equals("black")) {
            pageView.M1(strOptString);
        }
        t8Var.a(i16, k1Var.o("ok"));
    }
}
