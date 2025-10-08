package t23;

import android.content.Context;
import com.tencent.mm.plugin.magicbrush.k4;
import com.tencent.mm.plugin.magicbrush.n5;
import com.tencent.mm.plugin.magicbrush.o4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a extends k4 implements u23.a {

    /* renamed from: e */
    public u23.b f360341e;

    /* renamed from: f */
    public c f360342f;

    /* renamed from: g */
    public c f360343g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(n5 service) {
        super(service);
        o.g(service, "service");
        c cVar = c.f360344d;
        this.f360342f = cVar;
        this.f360343g = cVar;
    }

    @Override // com.tencent.mm.plugin.magicbrush.k4
    public void a() {
        if (this.f360341e == null) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            this.f360341e = new u23.b(context, this, 0, 4, null);
        }
        u23.b bVar = this.f360341e;
        if (bVar != null) {
            bVar.enable();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.k4
    public void b() {
        u23.b bVar = this.f360341e;
        if (bVar != null) {
            bVar.disable();
        }
        this.f360341e = null;
    }

    public void c(int i16) throws JSONException {
        if (i16 == 0) {
            this.f360343g = c.f360345e;
        } else if (i16 == 90) {
            this.f360343g = c.f360348h;
        } else if (i16 == 180) {
            this.f360343g = c.f360347g;
        } else if (i16 == 270) {
            this.f360343g = c.f360346f;
        }
        if (this.f360343g != this.f360342f) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", this.f360343g);
            o4 o4Var = o4.f139344f;
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            ((n5) this.f139312d).fa(o4Var, string);
            m2.j("MBOnOrientationChangeEventImpl", "send onOrientationsChange event, orientation:" + jSONObject, null);
        }
        this.f360342f = this.f360343g;
    }
}
