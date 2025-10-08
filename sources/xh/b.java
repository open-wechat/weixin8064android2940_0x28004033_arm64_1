package xh;

import android.app.Application;
import com.tencent.matrix.lifecycle.owners.f0;
import org.json.JSONException;
import org.json.JSONObject;
import vi.j;
import vi.m;
import yh.d0;
import yh.e0;

/* loaded from: classes11.dex */
public abstract class b implements e0, lh.a {

    /* renamed from: d */
    public c f423595d;

    /* renamed from: e */
    public Application f423596e;

    /* renamed from: f */
    public boolean f423597f = true;

    /* renamed from: g */
    public int f423598g = 0;

    public void a(boolean z16) {
    }

    public String b() {
        return getClass().getName();
    }

    public void c(Application application, c cVar) {
        if (this.f423596e != null || this.f423595d != null) {
            throw new RuntimeException("plugin duplicate init, application or plugin listener is not null");
        }
        this.f423598g = 1;
        this.f423596e = application;
        this.f423595d = cVar;
        cVar.c(this);
        f0.f34155x.a(this);
    }

    public void d(d0 d0Var) throws JSONException {
        if (d0Var.f436677b == null) {
            d0Var.f436677b = b();
        }
        d0Var.f436680e = this;
        JSONObject jSONObject = d0Var.f436679d;
        try {
            String str = d0Var.f436677b;
            if (str != null) {
                jSONObject.put("tag", str);
            }
            int i16 = d0Var.f436676a;
            if (i16 != 0) {
                jSONObject.put("type", i16);
            }
            jSONObject.put("process", m.b(this.f423596e));
            jSONObject.put("time", System.currentTimeMillis());
        } catch (JSONException e16) {
            j.b("Matrix.Plugin", "json error", e16);
        }
        this.f423595d.d(d0Var);
    }

    public void e() {
        int i16 = this.f423598g;
        if (i16 == 8) {
            throw new RuntimeException("plugin start, but plugin has been already destroyed");
        }
        if (i16 == 2) {
            throw new RuntimeException("plugin start, but plugin has been already started");
        }
        this.f423598g = 2;
        c cVar = this.f423595d;
        if (cVar == null) {
            throw new RuntimeException("plugin start, plugin listener is null");
        }
        cVar.b(this);
    }
}
