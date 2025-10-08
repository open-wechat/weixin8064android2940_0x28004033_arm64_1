package ol2;

import bv4.n0;
import c70.h3;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.performance.watchdogs.b0;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class l implements ac5.d {

    /* renamed from: a */
    public final ac5.a f320494a;

    /* renamed from: b */
    public boolean f320495b;

    /* renamed from: c */
    public boolean f320496c;

    /* renamed from: d */
    public float f320497d;

    public l(ac5.a collectWhat) {
        kotlin.jvm.internal.o.g(collectWhat, "collectWhat");
        this.f320494a = collectWhat;
    }

    @Override // ac5.d
    public void a(Map map) throws JSONException {
        if (this.f320495b && !this.f320496c) {
            this.f320496c = true;
            ((c2) ((h3) n0.c(h3.class))).getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startMemory", Float.valueOf(this.f320497d));
            jSONObject.put("stopMemory", Float.valueOf(b0.A.g().f19904y / 1024.0f));
            ((ll2.i) ((ac5.n) n0.c(ac5.n.class))).da(this.f320494a, jSONObject);
        }
    }

    @Override // ac5.d
    public void cancel() {
        this.f320496c = true;
    }

    @Override // ac5.d
    public void start() {
        if (this.f320495b) {
            return;
        }
        ((c2) ((h3) n0.c(h3.class))).getClass();
        this.f320497d = b0.A.g().f19904y / 1024.0f;
        this.f320495b = true;
    }
}
