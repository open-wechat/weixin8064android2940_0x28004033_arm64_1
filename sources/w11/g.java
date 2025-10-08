package w11;

import android.graphics.Canvas;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.DrawActionWrapper;
import com.tencent.mm.plugin.appbrand.canvas.widget.DrawCanvasArg;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g implements e21.b {

    /* renamed from: d */
    public volatile boolean f388298d;

    /* renamed from: e */
    public JSONArray f388299e;

    /* renamed from: f */
    public volatile DrawCanvasArg f388300f;

    /* renamed from: g */
    public final i f388301g;

    /* renamed from: i */
    public final e21.b f388303i;

    /* renamed from: m */
    public volatile String f388304m;

    /* renamed from: n */
    public volatile boolean f388305n;

    /* renamed from: q */
    public volatile long f388308q;

    /* renamed from: s */
    public String f388310s;

    /* renamed from: o */
    public final Runnable f388306o = new b(this);

    /* renamed from: p */
    public final Runnable f388307p = new c(this);

    /* renamed from: r */
    public boolean f388309r = true;

    /* renamed from: h */
    public final h f388302h = new h();

    public g(e21.b bVar) {
        this.f388303i = bVar;
        this.f388301g = new i(new f(bVar));
    }

    @Override // e21.b
    public void a(JSONArray jSONArray, e21.a aVar) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.f388303i.c(new e(this, jSONArray, aVar));
    }

    @Override // e21.b
    public void b() {
    }

    @Override // e21.b
    public void c(Runnable runnable) {
        if (equals(this.f388303i)) {
            return;
        }
        x3.h(runnable);
    }

    @Override // e21.b
    public boolean d(Canvas canvas) {
        if (this.f388309r) {
            this.f388301g.f388320i = false;
            return f(canvas, this.f388299e);
        }
        this.f388301g.f388320i = true;
        if (this.f388300f == null) {
            this.f388298d = false;
            return false;
        }
        if (this.f388300f.f72747h) {
            this.f388300f.getClass();
            this.f388300f.getClass();
            return f(canvas, null);
        }
        this.f388298d = false;
        List<DrawActionWrapper> list = this.f388300f != null ? this.f388300f.f72745f : null;
        if (list == null || list.size() == 0) {
            return false;
        }
        System.nanoTime();
        this.f388301g.a();
        for (DrawActionWrapper drawActionWrapper : list) {
            try {
                if (drawActionWrapper != null) {
                    try {
                        int i16 = drawActionWrapper.f72624d;
                        if (i16 == 1) {
                            this.f388302h.b(this.f388301g, canvas, drawActionWrapper.f72626f);
                            throw new IllegalStateException("please use draw obj " + drawActionWrapper.f72626f.toString());
                        }
                        if (i16 != 2) {
                            m2.s("MicroMsg.DrawActionDelegateImpl", "unknown arg type %d", Integer.valueOf(i16));
                        } else {
                            h hVar = this.f388302h;
                            i iVar = this.f388301g;
                            BaseDrawActionArg baseDrawActionArg = drawActionWrapper.f72625e;
                            x11.d dVar = (x11.d) ((HashMap) hVar.f388311a).get(baseDrawActionArg.f72619d);
                            if (dVar != null) {
                                dVar.b(iVar, canvas, baseDrawActionArg);
                            }
                        }
                    } catch (Exception e16) {
                        m2.e("MicroMsg.DrawActionDelegateImpl", "drawAction error, exception : %s", e16);
                    }
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.DrawActionDelegateImpl", e17, "", new Object[0]);
            }
        }
        System.nanoTime();
        System.currentTimeMillis();
        return true;
    }

    @Override // e21.b
    public void e(JSONArray jSONArray, e21.a aVar) {
        this.f388303i.c(new d(this, jSONArray, aVar));
    }

    public final boolean f(Canvas canvas, JSONArray jSONArray) {
        this.f388298d = false;
        if (jSONArray == null || jSONArray.length() == 0) {
            return false;
        }
        System.nanoTime();
        this.f388301g.a();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null) {
                try {
                    this.f388302h.b(this.f388301g, canvas, jSONObjectOptJSONObject);
                } catch (Exception e16) {
                    m2.e("MicroMsg.DrawActionDelegateImpl", "drawAction error with method[%s], exception : %s", jSONObjectOptJSONObject.optString(oa.b.METHOD), e16);
                }
            }
        }
        System.nanoTime();
        System.currentTimeMillis();
        return true;
    }
}
