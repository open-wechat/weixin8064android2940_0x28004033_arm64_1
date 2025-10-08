package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.ReturnCallback;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Collision;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionItem;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelation;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class pn extends po<am> implements am {

    /* renamed from: y */
    private static final AtomicInteger f32090y = new AtomicInteger(0);
    private View A;
    private Collision[] B;
    private boolean C;

    /* renamed from: d */
    qx f32091d;

    /* renamed from: p */
    private an f32092p;

    /* renamed from: q */
    private Bitmap f32093q;

    /* renamed from: r */
    private int f32094r;

    /* renamed from: s */
    private int f32095s;

    /* renamed from: t */
    private GeoPoint f32096t;

    /* renamed from: u */
    private final tr f32097u;

    /* renamed from: v */
    private boolean f32098v;

    /* renamed from: w */
    private float f32099w;

    /* renamed from: x */
    private float f32100x;

    /* renamed from: z */
    private boolean f32101z;

    /* renamed from: com.tencent.mapsdk.internal.pn$1 */
    public class AnonymousClass1 implements ReturnCallback<Boolean, Collision> {

        /* renamed from: a */
        final /* synthetic */ Collision f32102a;

        public AnonymousClass1(Collision collision) {
            collision = collision;
        }

        private Boolean a(Collision collision) {
            return Boolean.valueOf(collision == collision);
        }

        @Override // com.tencent.map.tools.ReturnCallback
        public final /* synthetic */ Boolean callback(Collision collision) {
            return Boolean.valueOf(collision == collision);
        }
    }

    public pn(tr trVar, an anVar) throws Throwable {
        super(trVar);
        this.f32093q = null;
        this.f32094r = 0;
        this.f32095s = 0;
        this.f32096t = null;
        this.f32098v = false;
        this.f32099w = 0.5f;
        this.f32100x = 0.5f;
        this.f32101z = false;
        this.C = true;
        this.f32097u = trVar;
        this.f32092p = anVar;
        if (trVar == null || anVar == null || anVar.getOptions() == null) {
            return;
        }
        i();
        if (((VectorMap) trVar.e_).f33928o.f31952n != null) {
            this.f32091d = new qx(this, trVar, b(anVar.getOptions()));
            LogUtil.b("create InfoWindowView:" + this.A);
            this.f32091d.f32528u = anVar.m();
            a(hl.a(this.A), anVar.getOptions().isIconLooperEnable());
        }
    }

    public static View a(Context context, bd bdVar, ew ewVar, TencentMap.InfoWindowAdapter infoWindowAdapter, Marker marker) throws Throwable {
        if (context == null || ewVar == null || marker == null || bdVar == null) {
            return null;
        }
        String title = marker.getTitle();
        String snippet = marker.getSnippet();
        if (infoWindowAdapter == null) {
            if (hr.a(title) && hr.a(snippet)) {
                return null;
            }
            return a(context, bdVar, ewVar, title, snippet);
        }
        LinearLayout linearLayoutA = (LinearLayout) ewVar.g();
        if (linearLayoutA == null) {
            linearLayoutA = a(context);
        }
        av avVar = (av) bdVar.e().f30401c.a(marker.getId(), av.class);
        if (avVar == null) {
            return null;
        }
        View infoWindow = infoWindowAdapter.getInfoWindow(avVar);
        if (infoWindow != null) {
            if (infoWindow.getParent() == linearLayoutA) {
                return linearLayoutA;
            }
            if (infoWindow.getParent() instanceof ViewGroup) {
                ((ViewGroup) infoWindow.getParent()).removeAllViews();
            }
            linearLayoutA.setBackgroundDrawable(null);
            a(linearLayoutA);
            linearLayoutA.addView(infoWindow);
            return linearLayoutA;
        }
        View infoContents = infoWindowAdapter.getInfoContents(avVar);
        if (infoContents != null) {
            if (infoContents.getParent() == linearLayoutA) {
                return linearLayoutA;
            }
            if (infoContents.getParent() instanceof ViewGroup) {
                ((ViewGroup) infoContents.getParent()).removeAllViews();
            }
            a(linearLayoutA);
            a(linearLayoutA, "marker_infowindow.9.png");
            linearLayoutA.addView(infoContents);
            return linearLayoutA;
        }
        if (hr.a(title) && hr.a(snippet)) {
            return null;
        }
        a(linearLayoutA, "marker_infowindow.9.png");
        linearLayoutA.removeAllViews();
        a(bdVar, linearLayoutA, ew.f30861b, title);
        a(bdVar, linearLayoutA, ew.f30862c, snippet);
        return linearLayoutA;
    }

    private qy b(MarkerOptions markerOptions) {
        int infoWindowOffsetX = markerOptions.getInfoWindowOffsetX();
        int infowindowOffsetY = markerOptions.getInfowindowOffsetY();
        d();
        e();
        float f16 = this.f32099w - ((infoWindowOffsetX * 1.0f) / this.f32094r);
        float f17 = this.f32100x - ((infowindowOffsetY * 1.0f) / this.f32095s);
        MarkerCollisionItem[] infoWindowCollisions = markerOptions.getInfoWindowCollisions();
        if (infoWindowCollisions == null || markerOptions.getCollisionRelation() == MarkerCollisionRelation.TOGETHER) {
            infoWindowCollisions = markerOptions.getCollisions();
        }
        setCollisions(infoWindowCollisions);
        qy qyVar = new qy();
        qyVar.f32542i = GeoPoint.from(markerOptions.getPosition());
        qyVar.f32546m = markerOptions.getAlpha();
        qy qyVarA = qyVar.a(f16, f17);
        qyVarA.f32547n = false;
        qyVarA.f32557x = isCollisionBy(MarkerCollisionItem.POI);
        qyVarA.f32558y = isCollisionBy(MarkerCollisionItem.MARKER);
        qyVarA.f32552s = (int) markerOptions.getZIndex();
        qyVarA.f32553t = markerOptions.getLevel();
        qyVarA.f32554u = this.f32098v;
        qyVarA.A = "InfoWindow Of " + markerOptions.getTag();
        qyVarA.f32555v = true;
        return qyVarA;
    }

    private void h() throws Throwable {
        an anVar = this.f32092p;
        if (this.f32097u == null || anVar == null || anVar.getOptions() == null) {
            return;
        }
        i();
        tr trVar = this.f32097u;
        if (((VectorMap) trVar.e_).f33928o.f31952n == null) {
            return;
        }
        this.f32091d = new qx(this, trVar, b(anVar.getOptions()));
        LogUtil.b("create InfoWindowView:" + this.A);
        this.f32091d.f32528u = anVar.m();
        a(hl.a(this.A), anVar.getOptions().isIconLooperEnable());
    }

    private void i() throws Throwable {
        tr trVar = this.f32097u;
        if (trVar == null || trVar.I() == null) {
            return;
        }
        an anVar = this.f32092p;
        View viewA = a(trVar.I(), (bd) trVar.d_, this, anVar != null ? anVar.g() : null, anVar);
        this.A = viewA;
        if (viewA == null || viewA.isInLayout()) {
            return;
        }
        if (this.A.isLayoutRequested() || this.A.getWidth() == 0 || this.A.getHeight() == 0) {
            this.A.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.f32094r = this.A.getMeasuredWidth();
            int measuredHeight = this.A.getMeasuredHeight();
            this.f32095s = measuredHeight;
            this.A.layout(0, 0, this.f32094r, measuredHeight);
            this.A.setLayoutParams(new FrameLayout.LayoutParams(this.f32094r, this.f32095s));
        }
    }

    private am j() {
        return this;
    }

    private qx k() {
        return this.f32091d;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void c(boolean z16) {
        this.f32101z = z16;
        setVisible(z16);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void d() {
        an anVar = this.f32092p;
        tr trVar = this.f32097u;
        if (anVar == null || trVar == null || trVar.I() == null) {
            return;
        }
        int width = anVar.getWidth(trVar.I());
        float infoWindowAnchorU = anVar.getOptions() != null ? anVar.getOptions().getInfoWindowAnchorU() : 0.5f;
        int i16 = this.f32094r;
        if (i16 == 0) {
            i16 = 1;
        }
        this.f32099w = infoWindowAnchorU + ((width * (anVar.getAnchorU() - 0.5f)) / i16);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void e() {
        an anVar = this.f32092p;
        tr trVar = this.f32097u;
        if (anVar == null || trVar == null || trVar.I() == null) {
            return;
        }
        int height = (int) (anVar.getHeight(trVar.I()) * anVar.getAnchorV());
        int i16 = this.f32095s;
        float infoWindowAnchorV = anVar.getOptions() != null ? anVar.getOptions().getInfoWindowAnchorV() : 1.0f;
        if (i16 == 0) {
            i16 = 1;
        }
        float f16 = i16;
        this.f32100x = ((height + 5) + (infoWindowAnchorV * f16)) / f16;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void f() throws Throwable {
        an anVar = this.f32092p;
        if (anVar == null || !this.C) {
            return;
        }
        a(anVar.getOptions());
    }

    @Override // com.tencent.mapsdk.internal.au
    public final /* bridge */ /* synthetic */ ao f_() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final View g() {
        return this.A;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.model.IOverlay
    public final String getId() {
        qx qxVar = this.f32091d;
        return qxVar != null ? qxVar.getId() : super.getId();
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() {
        releaseData();
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void i_() {
        int infoWindowOffsetX;
        int infowindowOffsetY;
        an anVar = this.f32092p;
        if (anVar == null || anVar.getOptions() == null) {
            infoWindowOffsetX = 0;
            infowindowOffsetY = 0;
        } else {
            infoWindowOffsetX = anVar.getOptions().getInfoWindowOffsetX();
            infowindowOffsetY = anVar.getOptions().getInfowindowOffsetY();
        }
        d();
        e();
        float f16 = this.f32099w - ((infoWindowOffsetX * 1.0f) / this.f32094r);
        float f17 = this.f32100x - ((infowindowOffsetY * 1.0f) / this.f32095s);
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.a(f16, f17);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Collisionable
    public final boolean isCollisionBy(Collision collision) {
        Collision[] collisionArr = this.B;
        if (collisionArr != null) {
            return Util.where(collisionArr, new ReturnCallback<Boolean, Collision>() { // from class: com.tencent.mapsdk.internal.pn.1

                /* renamed from: a */
                final /* synthetic */ Collision f32102a;

                public AnonymousClass1(Collision collision2) {
                    collision = collision2;
                }

                private Boolean a(Collision collision2) {
                    return Boolean.valueOf(collision2 == collision);
                }

                @Override // com.tencent.map.tools.ReturnCallback
                public final /* synthetic */ Boolean callback(Collision collision2) {
                    return Boolean.valueOf(collision2 == collision);
                }
            });
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final boolean isVisible() {
        return c() && super.isVisible();
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void j_() {
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.j_();
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public final boolean onTap(float f16, float f17) {
        qx qxVar = this.f32091d;
        if (qxVar == null) {
            return false;
        }
        return qxVar.onTap(f16, f17);
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.ev
    public final void p() {
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final void releaseData() {
        this.f32093q = null;
        this.f32092p = null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Collisionable
    public final void setCollisions(Collision... collisionArr) {
        this.B = collisionArr;
        qx qxVar = this.f32091d;
        if (qxVar == null) {
            return;
        }
        if (isCollisionBy(MarkerCollisionItem.NONE) || collisionArr.length == 0) {
            qxVar.b(false);
            qxVar.c(false);
        } else {
            qxVar.b(isCollisionBy(MarkerCollisionItem.POI));
            qxVar.c(isCollisionBy(MarkerCollisionItem.MARKER));
        }
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void setTag(Object obj) {
        super.setTag(obj);
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.setTag(obj);
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final void setVisible(boolean z16) {
        M m16;
        super.setVisible(z16);
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.setVisible(z16);
        }
        tr trVar = this.f32097u;
        if (trVar == null || (m16 = trVar.e_) == 0) {
            return;
        }
        ((VectorMap) m16).f33928o.f31963y = true;
    }

    public final String toString() {
        return "GLInfoWindowOverlay{id='" + getId() + "'nativeId='" + a() + "'tag='" + getTag() + "'}";
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final boolean c() {
        return this.f32101z && this.f32093q != null;
    }

    private static void a(LinearLayout linearLayout) {
        linearLayout.removeAllViews();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
        linearLayout.setPadding(0, 0, 0, 0);
        marginLayoutParams.setMargins(0, 0, 0, 0);
        linearLayout.setLayoutParams(marginLayoutParams);
    }

    private static View a(Context context, TencentMapContext tencentMapContext, ew ewVar, String str, String str2) throws Throwable {
        LinearLayout linearLayoutA = (LinearLayout) ewVar.g();
        if (linearLayoutA == null) {
            linearLayoutA = a(context);
        } else {
            linearLayoutA.removeAllViews();
        }
        a(linearLayoutA, "marker_infowindow.9.png");
        a(tencentMapContext, linearLayoutA, ew.f30861b, str);
        a(tencentMapContext, linearLayoutA, ew.f30862c, str2);
        return linearLayoutA;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            return qxVar.getBound(eyVar);
        }
        return new Rect(0, 0, 0, 0);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void b(boolean z16) {
        this.f32098v = z16;
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.a(z16);
        }
    }

    private static LinearLayout a(Context context) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setTag(ew.f30860a);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        return linearLayout;
    }

    private static void a(ViewGroup viewGroup, String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            viewGroup.setBackgroundDrawable(null);
        }
        Bitmap bitmapB = hl.b(viewGroup.getContext(), str);
        if (bitmapB != null) {
            viewGroup.setBackgroundDrawable(new NinePatchDrawable(viewGroup.getContext().getResources(), bitmapB, bitmapB.getNinePatchChunk(), new Rect(10, 10, 10, 30), null));
        }
    }

    private static void a(TencentMapContext tencentMapContext, LinearLayout linearLayout, String str, String str2) {
        if (linearLayout == null || linearLayout.getContext() == null) {
            return;
        }
        Context context = linearLayout.getContext();
        TextView nbVar = (TextView) linearLayout.findViewWithTag(str);
        if (TextUtils.isEmpty(str2)) {
            if (nbVar != null) {
                linearLayout.removeView(nbVar);
                return;
            }
            return;
        }
        if (nbVar == null) {
            nbVar = new nb(context, tencentMapContext);
            nbVar.setTag(str);
            nbVar.setGravity(3);
            nbVar.setTextColor(-16777216);
            linearLayout.addView(nbVar, new LinearLayout.LayoutParams(-2, -2));
        }
        nbVar.setText(str2);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(MarkerOptions markerOptions) throws Throwable {
        if (markerOptions == null || this.f32091d == null) {
            return;
        }
        setVisible(markerOptions.isVisible());
        setLevel(markerOptions.getLevel());
        i();
        qy qyVarB = b(markerOptions);
        if (qyVarB == null) {
            return;
        }
        this.f32091d.a(qyVarB);
        a(hl.a(this.A), markerOptions.isIconLooperEnable());
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(boolean z16) {
        this.C = z16;
        if (c()) {
            setVisible(z16);
        }
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        GeoPoint geoPoint = this.f32096t;
        if (geoPoint == null) {
            this.f32096t = GeoPoint.from(latLng);
        } else {
            geoPoint.setLatitudeE6((int) (latLng.latitude * 1000000.0d));
            this.f32096t.setLongitudeE6((int) (latLng.longitude * 1000000.0d));
        }
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.a(this.f32096t);
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: a */
    public final Rect getScreenBound(ey eyVar) {
        qx qxVar = this.f32091d;
        if (qxVar == null) {
            return null;
        }
        return qxVar.getScreenBound(eyVar);
    }

    @Override // com.tencent.mapsdk.internal.ew
    public final void a(int i16, int i17) {
        if (this.f32091d != null) {
            b(true);
            this.f32091d.a(new GeoPoint(i17, i16));
        }
    }

    private void a(Bitmap bitmap, boolean z16) {
        this.f32093q = bitmap;
        if (bitmap == null) {
            return;
        }
        LogUtil.b("setBitmapAssist:".concat(String.valueOf(bitmap)));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(bitmap.hashCode() + f32090y.getAndIncrement());
        String string = sb6.toString();
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            qxVar.a(string, z16, bitmap);
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.ev, com.tencent.mapsdk.internal.am
    public final int a() {
        qx qxVar = this.f32091d;
        if (qxVar != null) {
            return qxVar.a();
        }
        return super.a();
    }
}
