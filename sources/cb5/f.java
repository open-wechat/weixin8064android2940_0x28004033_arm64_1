package cb5;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Context f21886a;

    /* renamed from: b, reason: collision with root package name */
    public final c f21887b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21888c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21889d;

    /* renamed from: e, reason: collision with root package name */
    public float f21890e;

    /* renamed from: f, reason: collision with root package name */
    public float f21891f;

    /* renamed from: g, reason: collision with root package name */
    public float f21892g;

    /* renamed from: h, reason: collision with root package name */
    public int f21893h;

    /* renamed from: i, reason: collision with root package name */
    public GestureDetector f21894i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f21895j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f21896k;

    /* renamed from: l, reason: collision with root package name */
    public float f21897l;

    /* renamed from: m, reason: collision with root package name */
    public float f21898m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f21899n;

    /* renamed from: o, reason: collision with root package name */
    public float f21900o;

    /* renamed from: p, reason: collision with root package name */
    public float f21901p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f21902q;

    public f(Context mContext, c mListener, Handler handler, int i16, kotlin.jvm.internal.i iVar) {
        handler = (i16 & 4) != 0 ? null : handler;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mListener, "mListener");
        this.f21886a = mContext;
        this.f21887b = mListener;
        int scaledTouchSlop = ViewConfiguration.get(mContext).getScaledTouchSlop() * 2;
        this.f21888c = scaledTouchSlop;
        this.f21889d = scaledTouchSlop;
        int i17 = mContext.getApplicationInfo().targetSdkVersion;
        if (i17 > 18) {
            this.f21896k = true;
            if (this.f21894i == null) {
                this.f21894i = new GestureDetector(mContext, new e(this), handler);
            }
        }
        if (i17 > 22) {
            this.f21899n = true;
        }
    }

    public final boolean a() {
        return this.f21893h != 0;
    }

    public final boolean b(MotionEvent event) {
        float f16;
        float f17;
        kotlin.jvm.internal.o.g(event, "event");
        event.getEventTime();
        int actionMasked = event.getActionMasked();
        boolean zBooleanValue = false;
        if (this.f21896k) {
            GestureDetector gestureDetector = this.f21894i;
            kotlin.jvm.internal.o.d(gestureDetector);
            ArrayList arrayList = new ArrayList();
            arrayList.add(event);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/zoomimage/view/zoom/internal/FasterScaleGestureDetector", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/zoomimage/view/zoom/internal/FasterScaleGestureDetector", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        int pointerCount = event.getPointerCount();
        boolean z16 = (event.getButtonState() & 32) != 0;
        boolean z17 = this.f21893h == 2 && !z16;
        boolean z18 = actionMasked == 1 || actionMasked == 3 || z17;
        c cVar = this.f21887b;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z18) {
            if (this.f21902q) {
                d dVar = (d) cVar;
                dVar.getClass();
                di5.l lVar = dVar.f21877c;
                if (lVar != null) {
                    lVar.invoke(this);
                }
                this.f21902q = false;
                this.f21890e = 0.0f;
                this.f21893h = 0;
            } else if (a() && z18) {
                this.f21902q = false;
                this.f21890e = 0.0f;
                this.f21893h = 0;
            }
            if (z18) {
                return true;
            }
        }
        if (!this.f21902q && this.f21899n && !a() && !z18 && z16) {
            this.f21891f = event.getX();
            this.f21892g = event.getY();
            this.f21893h = 2;
            this.f21890e = 0.0f;
        }
        boolean z19 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z17;
        boolean z26 = actionMasked == 6;
        int actionIndex = z26 ? event.getActionIndex() : -1;
        int i16 = z26 ? pointerCount - 1 : pointerCount;
        if (a()) {
            f17 = this.f21891f;
            f16 = this.f21892g;
            this.f21895j = event.getY() < f16;
        } else {
            float x16 = 0.0f;
            float y16 = 0.0f;
            for (int i17 = 0; i17 < pointerCount; i17++) {
                if (actionIndex != i17) {
                    x16 += event.getX(i17);
                    y16 += event.getY(i17);
                }
            }
            float f18 = i16;
            float f19 = x16 / f18;
            f16 = y16 / f18;
            f17 = f19;
        }
        float fAbs2 = 0.0f;
        for (int i18 = 0; i18 < pointerCount; i18++) {
            if (actionIndex != i18) {
                fAbs += Math.abs(event.getX(i18) - f17);
                fAbs2 += Math.abs(event.getY(i18) - f16);
            }
        }
        float f26 = i16;
        float f27 = fAbs / f26;
        float f28 = fAbs2 / f26;
        float f29 = 2;
        float f36 = f27 * f29;
        float fHypot = f28 * f29;
        if (!a()) {
            fHypot = (float) Math.hypot(f36, fHypot);
        }
        boolean z27 = this.f21902q;
        this.f21897l = f17;
        this.f21898m = f16;
        boolean zA = a();
        int i19 = this.f21889d;
        if (!zA && this.f21902q && (fHypot < i19 || z19)) {
            d dVar2 = (d) cVar;
            dVar2.getClass();
            di5.l lVar2 = dVar2.f21877c;
            if (lVar2 != null) {
                lVar2.invoke(this);
            }
            this.f21902q = false;
            this.f21890e = fHypot;
        }
        if (z19) {
            this.f21900o = fHypot;
            this.f21901p = fHypot;
            this.f21890e = fHypot;
        }
        boolean zA2 = a();
        int i26 = this.f21888c;
        if (zA2) {
            i19 = i26;
        }
        if (!this.f21902q && fHypot >= i19 && (z27 || Math.abs(fHypot - this.f21890e) > i26)) {
            this.f21900o = fHypot;
            this.f21901p = fHypot;
            d dVar3 = (d) cVar;
            dVar3.getClass();
            di5.l lVar3 = dVar3.f21876b;
            this.f21902q = lVar3 != null ? ((Boolean) lVar3.invoke(this)).booleanValue() : true;
        }
        if (actionMasked == 2) {
            this.f21900o = fHypot;
            if (this.f21902q) {
                d dVar4 = (d) cVar;
                dVar4.getClass();
                di5.l lVar4 = dVar4.f21875a;
                if (lVar4 != null) {
                    zBooleanValue = ((Boolean) lVar4.invoke(this)).booleanValue();
                }
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                this.f21901p = this.f21900o;
            }
        }
        return true;
    }
}
