package w71;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import nt0.i2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l implements View.OnTouchListener {

    /* renamed from: t, reason: collision with root package name */
    public static volatile View f389506t;

    /* renamed from: d, reason: collision with root package name */
    public final Map f389507d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public boolean f389508e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f389509f;

    /* renamed from: g, reason: collision with root package name */
    public r f389510g;

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f389511h;

    /* renamed from: i, reason: collision with root package name */
    public final i2 f389512i;

    /* renamed from: m, reason: collision with root package name */
    public final float f389513m;

    /* renamed from: n, reason: collision with root package name */
    public MotionEvent f389514n;

    /* renamed from: o, reason: collision with root package name */
    public MotionEvent f389515o;

    /* renamed from: p, reason: collision with root package name */
    public final r f389516p;

    /* renamed from: q, reason: collision with root package name */
    public final r f389517q;

    /* renamed from: r, reason: collision with root package name */
    public View f389518r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f389519s;

    public l(com.tencent.mm.plugin.appbrand.jsapi.l lVar, i2 i2Var) {
        nh5.a.d(null, lVar);
        nh5.a.d(null, i2Var);
        this.f389512i = i2Var;
        lVar.getComponentId();
        this.f389519s = lVar;
        this.f389513m = ViewConfiguration.get(lVar.getContext()).getScaledTouchSlop();
        this.f389516p = new r();
        this.f389517q = new r();
        this.f389511h = new k(this, lVar);
    }

    public final void a(View view, MotionEvent motionEvent) {
        Object parent = view.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            view.dispatchTouchEvent(motionEvent);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        motionEvent.offsetLocation(-(viewGroup.getScrollX() - view.getX()), -(viewGroup.getScrollY() - view.getY()));
        a((View) parent, motionEvent);
    }

    public r[] b(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < motionEvent.getPointerCount(); i16++) {
            r rVar = (r) ((HashMap) this.f389507d).get(Integer.valueOf(motionEvent.getPointerId(i16)));
            if (rVar != null) {
                rVar.f389521b = motionEvent.getX(i16);
                rVar.f389522c = motionEvent.getY(i16);
                arrayList.add(rVar);
            }
        }
        r[] rVarArr = new r[arrayList.size()];
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            rVarArr[i17] = (r) arrayList.get(i17);
        }
        return rVarArr;
    }

    public final void c(com.tencent.mm.plugin.appbrand.jsapi.l lVar, r rVar, m5 m5Var, String str) throws JSONException {
        if (rVar == null || m5Var == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", str);
            jSONObject.put("touch", rVar.a());
        } catch (JSONException unused) {
        }
        lVar.d(m5Var.k(), jSONObject.toString(), null);
    }

    public final void d(View view, boolean z16, r rVar) {
        this.f389518r = view;
        this.f389508e = z16;
        if (z16) {
            return;
        }
        i2 i2Var = this.f389512i;
        i2Var.j("fakeDownEvent", false);
        i2Var.j("onLongClick", false);
        this.f389518r.removeCallbacks(this.f389511h);
        r rVar2 = this.f389516p;
        rVar2.f389520a = -1;
        rVar2.f389521b = 0.0f;
        rVar2.f389522c = 0.0f;
        this.f389514n = null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        boolean z16;
        String str;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z26;
        boolean z27;
        boolean z28;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/view/ViewMotionFactory$CanvasOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (f389506t != null && !f389506t.equals(view)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/jsapi/view/ViewMotionFactory$CanvasOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        this.f389515o = motionEvent;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        motionEvent.getPointerCount();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float x16 = motionEvent.getX(actionIndex);
        float y16 = motionEvent.getY(actionIndex);
        if (actionMasked != 0 && !this.f389512i.g("isTouching")) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (!a1.b(view) && actionMasked != 3) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/jsapi/view/ViewMotionFactory$CanvasOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
        }
        String strF = this.f389512i.f("data", "");
        boolean zD = this.f389512i.d("disableScroll", false);
        boolean zD2 = this.f389512i.d("fakeDownEvent", false);
        boolean zD3 = this.f389512i.d("onLongClick", false);
        this.f389509f = this.f389512i.d("enableLongClick", false);
        r rVar = this.f389517q;
        rVar.f389520a = pointerId;
        rVar.f389521b = x16;
        rVar.f389522c = y16;
        boolean z29 = zD | zD3;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                z16 = z29;
                if (actionMasked == 2) {
                    for (int i16 = 0; i16 < motionEvent.getPointerCount(); i16++) {
                        float x17 = motionEvent.getX(i16);
                        float y17 = motionEvent.getY(i16);
                        r rVar2 = (r) ((HashMap) this.f389507d).get(Integer.valueOf(motionEvent.getPointerId(i16)));
                        if (rVar2 != null && (x17 != rVar2.f389521b || y17 != rVar2.f389522c)) {
                            z28 = true;
                            break;
                        }
                    }
                    z28 = false;
                    if (z28) {
                        if (((HashMap) this.f389507d).size() == 1 && this.f389508e && (Math.abs(this.f389516p.f389521b - this.f389517q.f389521b) > this.f389513m || Math.abs(this.f389516p.f389522c - this.f389517q.f389522c) > this.f389513m)) {
                            d(view, false, null);
                        }
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        try {
                            jSONObject.put("data", strF);
                            jSONObject.put("touches", jSONArray);
                        } catch (JSONException unused) {
                        }
                        r[] rVarArrB = b(motionEvent);
                        if (rVarArrB.length > 0) {
                            for (r rVar3 : rVarArrB) {
                                jSONArray.put(rVar3.a());
                            }
                        }
                        if (((HashMap) this.f389507d).size() != 0) {
                            this.f389519s.d(new p().k(), jSONObject.toString(), null);
                        }
                    }
                } else if (actionMasked == 3) {
                    f389506t = null;
                    d(view, false, null);
                    if (zD || zD3) {
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                    } else {
                        view.setDuplicateParentStateEnabled(false);
                    }
                    this.f389512i.j("isTouching", false);
                    if (this.f389512i.a("disableScroll-nextState")) {
                        i2 i2Var = this.f389512i;
                        i2Var.j("disableScroll", i2Var.d("disableScroll-nextState", zD));
                    }
                    WeakHashMap weakHashMap2 = o1.f235921a;
                    if (a1.b(view)) {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        try {
                            jSONObject2.put("data", strF);
                            jSONObject2.put("touches", jSONArray2);
                        } catch (JSONException unused2) {
                        }
                        for (r rVar4 : b(motionEvent)) {
                            jSONArray2.put(rVar4.a());
                        }
                        this.f389519s.d(new n().k(), jSONObject2.toString(), null);
                    }
                    ((HashMap) this.f389507d).clear();
                } else if (actionMasked == 5) {
                    z17 = zD2;
                    z19 = false;
                    z26 = true;
                } else if (actionMasked == 6) {
                }
                boolean z36 = z16;
                ie0.a.i(z36, this, "com/tencent/mm/plugin/appbrand/jsapi/view/ViewMotionFactory$CanvasOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return z36;
            }
            z16 = z29;
            if (zD || zD3) {
                z27 = false;
                view.getParent().requestDisallowInterceptTouchEvent(false);
            } else {
                z27 = false;
                view.setDuplicateParentStateEnabled(false);
            }
            f389506t = null;
            this.f389512i.j("isTouching", z27);
            if (this.f389512i.a("disableScroll-nextState")) {
                i2 i2Var2 = this.f389512i;
                i2Var2.j("disableScroll", i2Var2.d("disableScroll-nextState", zD));
            }
            r rVar5 = (r) ((HashMap) this.f389507d).remove(Integer.valueOf(pointerId));
            if (rVar5 != null) {
                d(view, false, null);
                c(this.f389519s, rVar5, new q(), strF);
            }
            boolean z362 = z16;
            ie0.a.i(z362, this, "com/tencent/mm/plugin/appbrand/jsapi/view/ViewMotionFactory$CanvasOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return z362;
        }
        z16 = z29;
        if (this.f389514n == null || motionEvent.getDownTime() == this.f389514n.getDownTime()) {
            str = "fakeDownEvent";
            z17 = zD2;
        } else {
            str = "fakeDownEvent";
            this.f389512i.j(str, false);
            z17 = false;
        }
        if (zD || z17) {
            z18 = true;
            view.getParent().requestDisallowInterceptTouchEvent(true);
            z19 = false;
            view.setDuplicateParentStateEnabled(false);
            m2.j("MicroMsg.OnTouchListenerImpl", "onLongClick fake down event.", null);
        } else {
            z18 = true;
            view.setDuplicateParentStateEnabled(true);
            z19 = false;
        }
        if (z17) {
            this.f389512i.j(str, z19);
            this.f389512i.j("onLongClick", z18);
            zD3 = true;
            z16 = true;
        } else {
            f389506t = view;
            this.f389510g = s.c(view);
            r rVar6 = this.f389516p;
            rVar6.f389520a = pointerId;
            rVar6.f389521b = x16;
            rVar6.f389522c = y16;
        }
        z26 = true;
        this.f389512i.j("isTouching", true);
        if (this.f389509f && !zD3) {
            if (!((HashMap) this.f389507d).containsKey(Integer.valueOf(pointerId))) {
                view.postDelayed(this.f389511h, ViewConfiguration.getLongPressTimeout());
            }
        }
        if ((x16 < 0.0f || y16 < 0.0f || x16 > ((float) view.getWidth()) || y16 > ((float) view.getHeight())) ? z19 : z26) {
            r rVar7 = new r(pointerId, x16, y16);
            if (actionMasked == 0 && !zD3) {
                z19 = z26;
            }
            d(view, z19, rVar7);
            boolean zContainsKey = ((HashMap) this.f389507d).containsKey(Integer.valueOf(pointerId));
            ((HashMap) this.f389507d).put(Integer.valueOf(pointerId), rVar7);
            if (!z17 && !zContainsKey) {
                c(this.f389519s, rVar7, new o(), strF);
            }
        }
        boolean z3622 = z16;
        ie0.a.i(z3622, this, "com/tencent/mm/plugin/appbrand/jsapi/view/ViewMotionFactory$CanvasOnTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z3622;
    }
}
