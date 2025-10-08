package u15;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.matrix.MatrixMemoryHookResultUI;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.p0;
import rd5.t0;

/* loaded from: classes11.dex */
public final class i extends d {

    /* renamed from: d, reason: collision with root package name */
    public static final i f368973d = new i();

    /* renamed from: e, reason: collision with root package name */
    public static List f368974e = p0.f327427d;

    @Override // u15.d
    public void a(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        ((t0) t0.f344539d).p(new f(this, intent));
    }

    @Override // u15.d
    public String c() {
        return MatrixMemoryHookResultUI.class.getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(boolean z16) throws Throwable {
        me3.c cVar = (me3.c) ke3.a.INSTANCE.a(me3.c.class);
        if (cVar == null) {
            return false;
        }
        r6 r6Var = me3.c.f304456t;
        String strO = r6Var.o();
        r6 r6Var2 = me3.c.f304457u;
        cVar.u(strO, r6Var2.o());
        je3.d.d(me3.c.f304454r, r6Var);
        String strE = je3.d.e(r6Var2.o());
        if (strE == null) {
            return false;
        }
        p0<p> p0Var = p0.f327427d;
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONObject(strE).getJSONArray("SoNativeSize");
            kotlin.jvm.internal.o.f(jSONArray, "getJSONArray(...)");
            ys4.c.d(jSONArray, new h(arrayList));
            p0Var = arrayList;
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.MatrixMemoryHookResultHelper", th6, "", new Object[0]);
        }
        f368974e = p0Var;
        for (p pVar : p0Var) {
            if (z16) {
                Map map = j.f368975a;
                String str = pVar.f368991a;
                Long lValueOf = Long.valueOf(pVar.f368992b + j.f368977c);
                m2.j("MicroMsg.MatrixMemoryHookResultHelper", "step up the threshold of " + pVar.f368991a + " to " + lValueOf.longValue(), null);
                map.put(str, lValueOf);
            }
        }
        return !p0Var.isEmpty();
    }
}
