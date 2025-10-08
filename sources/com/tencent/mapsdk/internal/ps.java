package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Collision;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;

/* loaded from: classes11.dex */
public final class ps extends au<am> implements am, oz {

    /* renamed from: d */
    private final tr f32193d;

    /* renamed from: e */
    private View f32194e;

    /* renamed from: j */
    private GeoPoint f32199j;

    /* renamed from: k */
    private boolean f32200k;

    /* renamed from: l */
    private boolean f32201l;

    /* renamed from: o */
    private final an f32204o;

    /* renamed from: p */
    private boolean f32205p;

    /* renamed from: f */
    private int f32195f = 0;

    /* renamed from: g */
    private int f32196g = 0;

    /* renamed from: h */
    private float f32197h = 0.5f;

    /* renamed from: i */
    private float f32198i = 0.5f;

    /* renamed from: m */
    private boolean f32202m = false;

    /* renamed from: n */
    private final fu f32203n = new fu();

    /* renamed from: q */
    private boolean f32206q = true;

    /* renamed from: com.tencent.mapsdk.internal.ps$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ps.a(ps.this);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ps$2 */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f32208a;

        /* renamed from: b */
        final /* synthetic */ bd f32209b;

        /* renamed from: c */
        final /* synthetic */ TencentMap.InfoWindowAdapter f32210c;

        public AnonymousClass2(Context context, bd bdVar, TencentMap.InfoWindowAdapter infoWindowAdapter) {
            context = context;
            bdVar = bdVar;
            infoWindowAdapter = infoWindowAdapter;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ps psVar = ps.this;
            psVar.f32194e = pn.a(context, bdVar, psVar, infoWindowAdapter, psVar.f32204o);
            ps.this.m();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ps$3 */
    public class AnonymousClass3 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ViewParent f32212a;

        /* renamed from: b */
        final /* synthetic */ View f32213b;

        public AnonymousClass3(ViewParent viewParent, View view) {
            viewParent = viewParent;
            view = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ps.this.a((ViewGroup) viewParent, view);
        }
    }

    public ps(tr trVar, an anVar) {
        this.f32193d = trVar;
        this.f32204o = anVar;
        h();
        if (trVar != null && trVar.I() != null) {
            this.f32194e = pn.a(trVar.I(), (bd) trVar.d_, this, anVar != null ? anVar.g() : null, anVar);
            if (anVar != null) {
                a(anVar.getPosition());
            }
        }
        this.f32200k = true;
    }

    private void h() {
        M m16;
        tr trVar = this.f32193d;
        if (trVar == null || (m16 = trVar.e_) == 0) {
            return;
        }
        ((VectorMap) m16).a((oz) this);
    }

    private void i() {
        M m16;
        tr trVar = this.f32193d;
        if (trVar == null || (m16 = trVar.e_) == 0) {
            return;
        }
        ((VectorMap) m16).f33928o.b(this);
    }

    private void l() {
        tr trVar = this.f32193d;
        if (trVar == null || trVar.I() == null) {
            return;
        }
        an anVar = this.f32204o;
        this.f32194e = pn.a(this.f32193d.I(), (bd) this.f32193d.d_, this, anVar != null ? anVar.g() : null, this.f32204o);
        an anVar2 = this.f32204o;
        if (anVar2 != null) {
            a(anVar2.getPosition());
        }
    }

    public void m() {
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.ps.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ps.a(ps.this);
            }
        });
    }

    private void n() {
        View view;
        VectorMap vectorMap;
        ey projection;
        ViewGroup viewGroupQ;
        boolean z16;
        tr trVar = this.f32193d;
        if (trVar == null || (view = this.f32194e) == null || (vectorMap = (VectorMap) trVar.e_) == null || (projection = vectorMap.getProjection()) == null || (viewGroupQ = q()) == null) {
            return;
        }
        if (!this.f32205p) {
            view.setVisibility(8);
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f32195f = view.getMeasuredWidth();
        this.f32196g = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Rect screenBound = getScreenBound(projection);
        if (screenBound == null) {
            return;
        }
        if (view.getParent() == null) {
            int childCount = viewGroupQ.getChildCount();
            int zIndex = this.f32204o.getZIndex();
            int i16 = childCount - 1;
            int i17 = -1;
            int i18 = -1;
            while (true) {
                if (i16 < 0) {
                    i16 = i18;
                    z16 = false;
                    break;
                }
                Object tag = viewGroupQ.getChildAt(i16).getTag();
                if (tag instanceof Integer) {
                    if (zIndex >= ((Integer) tag).intValue()) {
                        i17 = i16 + 1;
                        z16 = true;
                        break;
                    }
                    i18 = i16;
                }
                i16--;
            }
            if (z16) {
                i16 = i17;
            }
            view.setTag(Integer.valueOf(zIndex));
            if (i16 < childCount) {
                viewGroupQ.addView(view, i16);
            } else {
                viewGroupQ.addView(view);
            }
        }
        Rect rect = new Rect();
        viewGroupQ.getLocalVisibleRect(rect);
        if (rect.isEmpty()) {
            view.setVisibility(8);
            return;
        }
        if (rect.intersect(screenBound)) {
            view.setVisibility(0);
        }
        view.setX(screenBound.left);
        view.setY(screenBound.top);
    }

    private am p() {
        return this;
    }

    private ViewGroup q() {
        tr trVar = this.f32193d;
        if (trVar == null) {
            return null;
        }
        return trVar.ac();
    }

    @Override // com.tencent.mapsdk.internal.am
    public final int a() {
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void d() {
        if (this.f32204o == null || this.f32193d.I() == null) {
            return;
        }
        int width = this.f32204o.getWidth(this.f32193d.I());
        float infoWindowAnchorU = this.f32204o.getOptions() != null ? this.f32204o.getOptions().getInfoWindowAnchorU() : 0.5f;
        int i16 = this.f32195f;
        if (i16 == 0) {
            i16 = 1;
        }
        this.f32197h = infoWindowAnchorU + ((width * (this.f32204o.getAnchorU() - 0.5f)) / i16);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void e() {
        if (this.f32204o == null || this.f32193d.I() == null) {
            return;
        }
        int height = (int) (this.f32204o.getHeight(this.f32193d.I()) * this.f32204o.getAnchorV());
        int i16 = this.f32196g;
        float infoWindowAnchorV = this.f32204o.getOptions() != null ? this.f32204o.getOptions().getInfoWindowAnchorV() : 1.0f;
        if (i16 == 0) {
            i16 = 1;
        }
        float f16 = i16;
        this.f32198i = (height + (infoWindowAnchorV * f16)) / f16;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void f() {
        tr trVar = this.f32193d;
        if (trVar == null || !this.f32206q) {
            return;
        }
        an anVar = this.f32204o;
        TencentMap.InfoWindowAdapter infoWindowAdapterG = anVar != null ? anVar.g() : null;
        Context contextI = trVar.I();
        bd bdVar = (bd) trVar.d_;
        ViewGroup viewGroupQ = q();
        if (viewGroupQ != null) {
            viewGroupQ.post(new Runnable() { // from class: com.tencent.mapsdk.internal.ps.2

                /* renamed from: a */
                final /* synthetic */ Context f32208a;

                /* renamed from: b */
                final /* synthetic */ bd f32209b;

                /* renamed from: c */
                final /* synthetic */ TencentMap.InfoWindowAdapter f32210c;

                public AnonymousClass2(Context contextI2, bd bdVar2, TencentMap.InfoWindowAdapter infoWindowAdapterG2) {
                    context = contextI2;
                    bdVar = bdVar2;
                    infoWindowAdapter = infoWindowAdapterG2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ps psVar = ps.this;
                    psVar.f32194e = pn.a(context, bdVar, psVar, infoWindowAdapter, psVar.f32204o);
                    ps.this.m();
                }
            });
        }
    }

    @Override // com.tencent.mapsdk.internal.au
    public final /* bridge */ /* synthetic */ ao f_() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final View g() {
        return this.f32194e;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.model.IOverlay
    public final String getId() {
        return this.c_;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void i_() {
        m();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Collisionable
    public final boolean isCollisionBy(Collision collision) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final boolean isRemoved() {
        return this.f32201l;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final boolean isVisible() {
        return this.f32205p;
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void j() {
        m();
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void k() {
        m();
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public final boolean onTap(float f16, float f17) {
        tr trVar;
        M m16;
        Rect screenBound;
        if (this.f32194e == null || !this.f32200k || (trVar = this.f32193d) == null || (m16 = trVar.e_) == 0 || ((VectorMap) m16).getProjection() == null || (screenBound = getScreenBound(((VectorMap) this.f32193d.e_).getProjection())) == null || screenBound.isEmpty()) {
            return false;
        }
        return screenBound.contains((int) f16, (int) f17);
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final void releaseData() {
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final void remove() {
        View view = this.f32194e;
        if (view == 0) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent == null) {
            parent = (ViewParent) view;
        }
        if (parent instanceof ViewGroup) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                a((ViewGroup) parent, view);
            } else {
                ((ViewGroup) parent).post(new Runnable() { // from class: com.tencent.mapsdk.internal.ps.3

                    /* renamed from: a */
                    final /* synthetic */ ViewParent f32212a;

                    /* renamed from: b */
                    final /* synthetic */ View f32213b;

                    public AnonymousClass3(ViewParent parent2, View view2) {
                        viewParent = parent2;
                        view = view2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ps.this.a((ViewGroup) viewParent, view);
                    }
                });
            }
        }
        this.f32193d.d(getId());
        this.f32201l = true;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Collisionable
    public final void setCollisions(Collision... collisionArr) {
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final void setVisible(boolean z16) {
        this.f32205p = z16;
        m();
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(MarkerOptions markerOptions) {
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void b(boolean z16) {
        this.f32202m = z16;
        if (z16) {
            i();
        } else {
            h();
        }
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void c(boolean z16) {
        if (this.f32194e == null) {
            return;
        }
        this.f32200k = z16;
        setVisible(z16);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(boolean z16) {
        this.f32206q = z16;
        if (this.f32200k) {
            c(z16);
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        if (getScreenBound(eyVar) != null && eyVar != null) {
            GeoPoint geoPointA = eyVar.a(new fu(r0.left, r0.top));
            GeoPoint geoPointA2 = eyVar.a(new fu(r0.right, r0.bottom));
            if (geoPointA != null && geoPointA2 != null) {
                return new Rect(geoPointA.getLongitudeE6(), geoPointA.getLatitudeE6(), geoPointA2.getLongitudeE6(), geoPointA2.getLatitudeE6());
            }
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final boolean c() {
        return this.f32200k;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        GeoPoint geoPoint = this.f32199j;
        if (geoPoint == null) {
            this.f32199j = GeoPoint.from(latLng);
        } else {
            geoPoint.setLatitudeE6((int) (latLng.latitude * 1000000.0d));
            this.f32199j.setLongitudeE6((int) (latLng.longitude * 1000000.0d));
        }
        m();
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(int i16, int i17) {
        b(true);
        this.f32203n.a(i16, i17);
        m();
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: a */
    public final Rect getScreenBound(ey eyVar) {
        fu fuVarA;
        int infoWindowOffsetX;
        int infowindowOffsetY;
        if (eyVar == null || this.f32194e == null) {
            return null;
        }
        if (this.f32202m) {
            fuVarA = this.f32203n;
        } else {
            fuVarA = eyVar.a(this.f32199j);
        }
        if (fuVarA == null) {
            return null;
        }
        an anVar = this.f32204o;
        if (anVar == null || anVar.getOptions() == null) {
            infoWindowOffsetX = 0;
            infowindowOffsetY = 0;
        } else {
            infoWindowOffsetX = this.f32204o.getOptions().getInfoWindowOffsetX();
            infowindowOffsetY = this.f32204o.getOptions().getInfowindowOffsetY();
        }
        d();
        e();
        float f16 = this.f32197h;
        int i16 = this.f32195f;
        float f17 = f16 - ((infoWindowOffsetX * 1.0f) / i16);
        float f18 = this.f32198i;
        int i17 = this.f32196g;
        float f19 = f18 - ((infowindowOffsetY * 1.0f) / i17);
        int i18 = (int) (fuVarA.f30905a - (i16 * f17));
        int i19 = (int) (fuVarA.f30906b - (i17 * f19));
        return new Rect(i18, i19, i16 + i18, i17 + i19);
    }

    public void a(ViewGroup viewGroup, View view) {
        viewGroup.removeView(view);
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).removeAllViews();
        }
        releaseData();
    }

    public static /* synthetic */ void a(ps psVar) {
        View view;
        VectorMap vectorMap;
        ey projection;
        ViewGroup viewGroupQ;
        boolean z16;
        tr trVar = psVar.f32193d;
        if (trVar == null || (view = psVar.f32194e) == null || (vectorMap = (VectorMap) trVar.e_) == null || (projection = vectorMap.getProjection()) == null || (viewGroupQ = psVar.q()) == null) {
            return;
        }
        if (!psVar.f32205p) {
            view.setVisibility(8);
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        psVar.f32195f = view.getMeasuredWidth();
        psVar.f32196g = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Rect screenBound = psVar.getScreenBound(projection);
        if (screenBound != null) {
            if (view.getParent() == null) {
                int childCount = viewGroupQ.getChildCount();
                int zIndex = psVar.f32204o.getZIndex();
                int i16 = childCount - 1;
                int i17 = -1;
                int i18 = -1;
                while (true) {
                    if (i16 < 0) {
                        i16 = i18;
                        z16 = false;
                        break;
                    }
                    Object tag = viewGroupQ.getChildAt(i16).getTag();
                    if (tag instanceof Integer) {
                        if (zIndex >= ((Integer) tag).intValue()) {
                            i17 = i16 + 1;
                            z16 = true;
                            break;
                        }
                        i18 = i16;
                    }
                    i16--;
                }
                if (z16) {
                    i16 = i17;
                }
                view.setTag(Integer.valueOf(zIndex));
                if (i16 < childCount) {
                    viewGroupQ.addView(view, i16);
                } else {
                    viewGroupQ.addView(view);
                }
            }
            Rect rect = new Rect();
            viewGroupQ.getLocalVisibleRect(rect);
            if (rect.isEmpty()) {
                view.setVisibility(8);
                return;
            }
            if (rect.intersect(screenBound)) {
                view.setVisibility(0);
            }
            view.setX(screenBound.left);
            view.setY(screenBound.top);
        }
    }
}
