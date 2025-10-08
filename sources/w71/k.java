package w71;

import android.view.MotionEvent;
import android.view.View;
import g4.a1;
import g4.o1;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f389504d;

    /* renamed from: e */
    public final /* synthetic */ l f389505e;

    public k(l lVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar2) {
        this.f389505e = lVar;
        this.f389504d = lVar2;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        l lVar = this.f389505e;
        if (lVar.f389508e) {
            View view = lVar.f389518r;
            WeakHashMap weakHashMap = o1.f235921a;
            if (!a1.b(view)) {
                if (l.f389506t == null || !l.f389506t.equals(this.f389505e.f389518r)) {
                    return;
                }
                l.f389506t = null;
                return;
            }
            r rVarC = s.c(this.f389505e.f389518r);
            if (Math.abs(this.f389505e.f389510g.f389521b - rVarC.f389521b) > 1.0f || Math.abs(this.f389505e.f389510g.f389522c - rVarC.f389522c) > 1.0f || ((HashMap) this.f389505e.f389507d).size() != 1) {
                return;
            }
            l lVar2 = this.f389505e;
            float fAbs = Math.abs(lVar2.f389516p.f389521b - lVar2.f389517q.f389521b);
            l lVar3 = this.f389505e;
            if (fAbs <= lVar3.f389513m) {
                float fAbs2 = Math.abs(lVar3.f389516p.f389522c - lVar3.f389517q.f389522c);
                l lVar4 = this.f389505e;
                if (fAbs2 <= lVar4.f389513m) {
                    float f16 = lVar4.f389516p.f389521b;
                    float f17 = this.f389505e.f389517q.f389521b;
                    float f18 = this.f389505e.f389516p.f389522c;
                    float f19 = this.f389505e.f389517q.f389522c;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("data", this.f389505e.f389512i.f("data", ""));
                        jSONObject.put("touch", this.f389505e.f389516p.a());
                    } catch (JSONException unused) {
                    }
                    if (!this.f389505e.f389512i.d("disableScroll", false)) {
                        l lVar5 = this.f389505e;
                        lVar5.f389514n = MotionEvent.obtain(lVar5.f389515o);
                        this.f389505e.f389514n.setAction(0);
                        this.f389505e.f389512i.j("fakeDownEvent", true);
                        this.f389505e.f389518r.getParent().requestDisallowInterceptTouchEvent(true);
                        this.f389505e.f389518r.setDuplicateParentStateEnabled(false);
                        l lVar6 = this.f389505e;
                        lVar6.a(lVar6.f389518r, MotionEvent.obtain(lVar6.f389514n));
                    }
                    l lVar7 = this.f389505e;
                    com.tencent.mm.plugin.appbrand.jsapi.l lVar8 = this.f389504d;
                    m mVar = new m();
                    String string = jSONObject.toString();
                    lVar7.getClass();
                    lVar8.d(mVar.k(), string, null);
                    return;
                }
            }
            float f26 = this.f389505e.f389516p.f389521b;
            float f27 = this.f389505e.f389517q.f389521b;
            float f28 = this.f389505e.f389516p.f389522c;
            float f29 = this.f389505e.f389517q.f389522c;
        }
    }
}
