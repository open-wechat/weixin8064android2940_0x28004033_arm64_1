package com.tencent.mm.plugin.finder.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import j23.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import kk2.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l23.z;
import md2.j4;
import mk2.a;
import mk2.b;
import mk2.c;
import mk2.d;
import mk2.e;
import mk2.f;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONObject;
import ph5.b1;
import ph5.c1;
import wk5.g0;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003E\u000e\u0017B\u0019\u0012\u0006\u0010@\u001a\u00020?\u0012\b\u0010B\u001a\u0004\u0018\u00010A\u00a2\u0006\u0004\bC\u0010DJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R2\u00104\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u00108R\u001d\u0010>\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u0010=\u00a8\u0006F"}, d2 = {"Lcom/tencent/mm/plugin/finder/reward/view/MagicRewardView;", "Landroid/widget/FrameLayout;", "", "visibility", "Loh5/f0;", "setVisibility", "", "e", "Ljava/lang/String;", "getGiftName", "()Ljava/lang/String;", "setGiftName", "(Ljava/lang/String;)V", "giftName", "Lmk2/b;", "value", "f", "Lmk2/b;", "getQualityLevel", "()Lmk2/b;", "setQualityLevel", "(Lmk2/b;)V", "qualityLevel", "Lmk2/c;", "g", "Lmk2/c;", "getViewUsage", "()Lmk2/c;", "setViewUsage", "(Lmk2/c;)V", "viewUsage", "h", "I", "getRepeatCount", "()I", "setRepeatCount", "(I)V", "repeatCount", "Lyb5/f;", "i", "Loh5/g;", "getService", "()Lyb5/f;", "service", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "o", "Ldi5/l;", "getWatchDispatchTouchEvent", "()Ldi5/l;", "setWatchDispatchTouchEvent", "(Ldi5/l;)V", "watchDispatchTouchEvent", "", "r", "getServiceAvailable", "()Z", "serviceAvailable", "Lj23/p;", "s", "getKvStorage", "()Lj23/p;", "kvStorage", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mk2/a", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MagicRewardView extends FrameLayout {

    /* renamed from: t */
    public static final AtomicInteger f118040t = new AtomicInteger(1);

    /* renamed from: d */
    public final String f118041d;

    /* renamed from: e, reason: from kotlin metadata */
    public String giftName;

    /* renamed from: f, reason: from kotlin metadata */
    public b qualityLevel;

    /* renamed from: g, reason: from kotlin metadata */
    public c viewUsage;

    /* renamed from: h, reason: from kotlin metadata */
    public int repeatCount;

    /* renamed from: i, reason: from kotlin metadata */
    public final g service;

    /* renamed from: m */
    public final HashSet f118047m;

    /* renamed from: n */
    public final List f118048n;

    /* renamed from: o, reason: from kotlin metadata */
    public l watchDispatchTouchEvent;

    /* renamed from: p */
    public int f118050p;

    /* renamed from: q */
    public int f118051q;

    /* renamed from: r, reason: from kotlin metadata */
    public final g serviceAvailable;

    /* renamed from: s, reason: from kotlin metadata */
    public final g kvStorage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicRewardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f118041d = String.valueOf(f118040t.getAndIncrement());
        this.giftName = "";
        this.qualityLevel = b.f305682d;
        this.viewUsage = c.f305684d;
        this.repeatCount = 1;
        this.service = h.a(e.f305688d);
        this.f118047m = new HashSet();
        this.f118048n = new ArrayList();
        this.serviceAvailable = h.a(new f(this));
        this.kvStorage = h.a(d.f305687d);
    }

    private final p getKvStorage() {
        return (p) ((n) this.kvStorage).getValue();
    }

    public final yb5.f getService() {
        Object value = ((n) this.service).getValue();
        o.f(value, "getValue(...)");
        return (yb5.f) value;
    }

    private final boolean getServiceAvailable() {
        return ((Boolean) ((n) this.serviceAvailable).getValue()).booleanValue();
    }

    public final void b(boolean z16) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        if (measuredWidth == this.f118050p && measuredHeight == this.f118051q && !z16) {
            return;
        }
        this.f118050p = measuredWidth;
        this.f118051q = measuredHeight;
        if (getServiceAvailable()) {
            float f16 = js4.e.d().density;
            Map mapJ = c1.j(new oh5.l("width", Float.valueOf(measuredWidth / f16)), new oh5.l("height", Float.valueOf(measuredHeight / f16)), new oh5.l("viewId", this.f118041d));
            ue.f.d(mapJ);
            String string = new JSONObject(mapJ).toString();
            o.f(string, "toString(...)");
            ((x) getService()).aa("OnWindowResize", string);
        }
    }

    public final void c(String str, Map map) {
        Object obj = map;
        if (map == null) {
            obj = "";
        }
        Map mapJ = c1.j(new oh5.l("event", str), new oh5.l("param", obj), new oh5.l("viewId", this.f118041d));
        ue.f.d(mapJ);
        String string = new JSONObject(mapJ).toString();
        o.f(string, "toString(...)");
        List list = this.f118048n;
        if (!list.isEmpty()) {
            ((ArrayList) list).add(string);
        } else {
            if (((x) getService()).aa("OnClientEvent", string)) {
                return;
            }
            ((ArrayList) list).add(string);
        }
    }

    public final float d() {
        p kvStorage = getKvStorage();
        String str = this.giftName;
        if (kvStorage != null) {
            if (!(str.length() == 0)) {
                Object[] objArrB = ((z33.e) kvStorage).b("res_duration_".concat(str));
                if (o.b((z) objArrB[0], l23.x.f295367a)) {
                    Object obj = objArrB[1];
                    o.e(obj, "null cannot be cast to non-null type kotlin.String");
                    Float fE = g0.e((String) obj);
                    if (fE != null) {
                        return fE.floatValue();
                    }
                } else {
                    m2.e("MagicRewardView", "getFloatFromKV with key = duration failed", null);
                }
            }
        }
        return 5.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l lVar = this.watchDispatchTouchEvent;
        if (lVar != null) {
            lVar.invoke(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e() {
        FrameLayout frameLayout = ((x) getService()).f290885g;
        boolean zB = o.b(frameLayout, this);
        m2.j("MagicRewardView", "haveAttach:" + zB + ",service attachView:" + frameLayout + ",my view:" + this, null);
        return zB;
    }

    public final void f(Map giftParam) {
        o.g(giftParam, "giftParam");
        m2.j("MagicRewardView", "play with params: " + giftParam, null);
        if (this.giftName.length() == 0) {
            m2.e("MagicRewardView", "maybe you forgot to set gift name before play??", null);
        } else if (getServiceAvailable()) {
            i();
            c("OnPlayEffect", c1.j(new oh5.l("giftName", this.giftName), new oh5.l("giftParam", giftParam), new oh5.l("repeatCount", Integer.valueOf(this.repeatCount))));
        }
    }

    public final void g(a listener) {
        o.g(listener, "listener");
        synchronized (this.f118047m) {
            this.f118047m.remove(listener);
        }
    }

    public final String getGiftName() {
        return this.giftName;
    }

    public final b getQualityLevel() {
        return this.qualityLevel;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    public final c getViewUsage() {
        return this.viewUsage;
    }

    public final l getWatchDispatchTouchEvent() {
        return this.watchDispatchTouchEvent;
    }

    public final void h() {
        if (getServiceAvailable()) {
            c("OnStopEffect", b1.d(new oh5.l("giftName", this.giftName)));
        }
    }

    public final void i() {
        ((x) getService()).da();
        String lowerCase = this.viewUsage.name().toLowerCase(Locale.ROOT);
        o.f(lowerCase, "toLowerCase(...)");
        yb5.f service = getService();
        String giftName = this.giftName;
        x xVar = (x) service;
        xVar.getClass();
        o.g(giftName, "giftName");
        FrameLayout frameLayout = xVar.f290885g;
        boolean z16 = false;
        if (frameLayout != null && !o.b(this, frameLayout)) {
            m2.e("MagicRewardFeatureService", "you use two magic reward view concurrently which is not compatible", null);
        } else if (!o.b(giftName, xVar.f290892q) || !o.b(lowerCase, xVar.f290891p)) {
            xVar.f290891p = lowerCase;
            xVar.f290892q = giftName;
            m2.j("MagicRewardFeatureService", "change scene to " + giftName + ", " + lowerCase, null);
            z16 = true;
        }
        if (z16) {
            c("OnChangeScene", c1.j(new oh5.l("bundleName", this.giftName), new oh5.l("sceneName", lowerCase)));
            b(true);
        }
        ArrayList arrayList = (ArrayList) this.f118048n;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((x) getService()).aa("OnClientEvent", (String) it.next());
        }
        arrayList.clear();
    }

    public final void j(String key, Object value) {
        o.g(key, "key");
        o.g(value, "value");
        if (this.giftName.length() == 0) {
            m2.e("MagicRewardView", "maybe you forgot to set gift name before update object", null);
        } else if (getServiceAvailable()) {
            i();
            c("OnUpdateObject", c1.j(new oh5.l("giftName", this.giftName), new oh5.l("key", key), new oh5.l("value", value)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        FrameLayout frameLayout;
        super.onAttachedToWindow();
        if (getServiceAvailable()) {
            x xVar = (x) getService();
            xVar.getClass();
            String viewId = this.f118041d;
            o.g(viewId, "viewId");
            if (xVar.f290885g != null) {
                m2.e("MagicRewardFeatureService", "only support one attach view at a time, override attachedView", null);
                View view = xVar.f290887i;
                if (view != null && (frameLayout = xVar.f290885g) != null) {
                    frameLayout.removeView(view);
                }
            }
            m2.j("MagicRewardFeatureService", "view " + viewId + " attached", null);
            xVar.f290885g = this;
            xVar.da();
            View view2 = xVar.f290887i;
            if (view2 != null) {
                addView(view2);
            }
            ConcurrentMap concurrentMap = (ConcurrentMap) ((n) xVar.f290886h).getValue();
            o.f(concurrentMap, "<get-rewardViewMap>(...)");
            concurrentMap.put(viewId, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        FrameLayout frameLayout;
        super.onDetachedFromWindow();
        if (getServiceAvailable()) {
            x xVar = (x) getService();
            xVar.getClass();
            String viewId = this.f118041d;
            o.g(viewId, "viewId");
            if (!o.b(xVar.f290885g, this)) {
                m2.e("MagicRewardFeatureService", "do not support detach other's view, discard it", null);
                return;
            }
            m2.j("MagicRewardFeatureService", "view " + viewId + " detached", null);
            View view = xVar.f290887i;
            if (view != null && (frameLayout = xVar.f290885g) != null) {
                frameLayout.removeView(view);
            }
            xVar.f290885g = null;
            xVar.f290888m.postDelayed(xVar.f290889n, 30000L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        b(false);
    }

    public final void setGiftName(String str) {
        o.g(str, "<set-?>");
        this.giftName = str;
    }

    public final void setQualityLevel(b value) {
        o.g(value, "value");
        this.qualityLevel = value;
        c("OnSetQualityLevel", b1.d(new oh5.l(oa.b.LEVEL, Integer.valueOf(value.ordinal()))));
    }

    public final void setRepeatCount(int i16) {
        this.repeatCount = i16;
    }

    public final void setViewUsage(c cVar) {
        o.g(cVar, "<set-?>");
        this.viewUsage = cVar;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder("setVisibility ");
            sb6.append(i16 == 0);
            m2.o("MagicRewardView", sb6.toString(), new Object[0]);
        } else {
            StringBuilder sb7 = new StringBuilder("setVisibility ");
            sb7.append(i16 == 0);
            m2.j("MagicRewardView", sb7.toString(), null);
        }
        super.setVisibility(i16);
    }

    public final void setWatchDispatchTouchEvent(l lVar) {
        this.watchDispatchTouchEvent = lVar;
    }
}
