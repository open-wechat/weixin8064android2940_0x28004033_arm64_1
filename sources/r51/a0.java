package r51;

import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mapsdk.raster.model.IndoorInfo;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.mapsdk.raster.model.OverlayLevel;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelationUnit;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f342053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f342054f;

    public a0(n1 n1Var, String str, o2 o2Var, l21.d dVar) {
        this.f342054f = n1Var;
        this.f342052d = str;
        this.f342053e = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ie1.f fVar;
        Marker marker;
        n1 n1Var = this.f342054f;
        String str = this.f342052d;
        o2 o2Var = this.f342053e;
        n1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s updateMarker markerId:%s", n1Var, str);
        m1 m1VarZ = n1Var.z(str);
        if (m1VarZ != null) {
            m2 m2Var = o2Var.f342279s;
            if (m2Var != null) {
                if (m2Var.f342182r == null && m2Var.f342183s == null) {
                    synchronized (n1Var.f342236w) {
                        m1VarZ.f342163e = null;
                    }
                } else {
                    m1VarZ.f342156b.f342279s = m2Var;
                    Marker marker2 = m1VarZ.f342161c;
                    if (marker2 != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            m2 m2Var2 = o2Var.f342279s;
                            marker2.setInfoWindowOffset(m2Var2.f342180p, m2Var2.f342181q);
                        } else {
                            x3.h(new d0(n1Var, marker2, o2Var));
                        }
                    }
                    Marker marker3 = m1VarZ.f342161c;
                    if (marker3 == null || o2Var.f342279s.f342178n != 1) {
                        n1Var.I(m1VarZ);
                    } else {
                        n1Var.a0(marker3);
                    }
                }
            }
            if (o2Var.f342280t != null) {
                m1VarZ.f342162d.remove();
                MarkerCollisionRelationUnit markerCollisionRelationUnit = m1VarZ.f342164f;
                if (markerCollisionRelationUnit != null && (marker = m1VarZ.f342161c) != null) {
                    marker.removeCollisionUnit(markerCollisionRelationUnit);
                }
                n1Var.R(str + "#label");
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(new LatLng(o2Var.f342263c, o2Var.f342264d));
                LinkedList linkedList = g3.f342117a;
                synchronized (linkedList) {
                    if (linkedList.size() <= 0) {
                        fVar = null;
                    } else {
                        fVar = (ie1.f) linkedList.removeFirst();
                        if (fVar != null && ViewGroup.class.isInstance(fVar.getParent())) {
                            ((ViewGroup) fVar.getParent()).removeView(fVar);
                        }
                    }
                }
                if (fVar == null) {
                    fVar = new ie1.f(n1Var.f342192a);
                }
                fVar.a();
                fVar.setTextColor(o2Var.f342280t.f342244b);
                fVar.setTextSize(o2Var.f342280t.f342245c);
                fVar.setText(o2Var.f342280t.f342243a);
                fVar.setTextPadding(o2Var.f342280t.f342253k);
                fVar.setGravity(o2Var.f342280t.f342252j);
                n2 n2Var = o2Var.f342280t;
                fVar.b(n2Var.f342249g, n2Var.f342250h, n2Var.f342251i, n2Var.f342248f);
                fVar.setX(o2Var.f342280t.f342246d);
                fVar.setY(o2Var.f342280t.f342247e);
                n2 n2Var2 = o2Var.f342280t;
                int i16 = n2Var2.f342255m;
                int i17 = n2Var2.f342254l;
                if (i16 > -1 && i17 > -1) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fVar.f269482d.getLayoutParams();
                    layoutParams.width = i16;
                    layoutParams.height = i17;
                    fVar.f269482d.setLayoutParams(layoutParams);
                    fVar.invalidate();
                }
                fVar.measure(0, 0);
                markerOptions.anchor(fVar.getAnchorX(), fVar.getAnchorY());
                markerOptions.markerView(fVar);
                markerOptions.visible(true);
                markerOptions.tag(str + "#label");
                markerOptions.zIndex(o2Var.f342273m + 3);
                markerOptions.level(OverlayLevel.OverlayLevelAboveLabels);
                if (!x8.K0(o2Var.f342274n) && !x8.K0(o2Var.f342275o)) {
                    markerOptions.indoorInfo(new IndoorInfo(o2Var.f342274n, o2Var.f342275o));
                }
                n1Var.U(markerOptions, o2Var, true);
                if (TextUtils.isEmpty(o2Var.f342277q) || !o2Var.f342277q.contains("marker")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addCollisionUnit for label", null);
                    m1VarZ.f342162d = n1Var.f342200e.getMap().addMarker(markerOptions);
                } else {
                    Marker marker4 = m1VarZ.f342161c;
                    if (marker4 != null) {
                        MarkerCollisionRelationUnit markerCollisionRelationUnitAddCollisionUnit = marker4.addCollisionUnit(jg5.x.h(markerOptions));
                        m1VarZ.f342164f = markerCollisionRelationUnitAddCollisionUnit;
                        Object[] objArr = new Object[1];
                        objArr[0] = Boolean.valueOf(markerCollisionRelationUnitAddCollisionUnit != null);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "addCollisionUnit for label result:%b", objArr);
                    }
                }
                n1Var.r(str + "#label", m1VarZ);
            }
        }
    }
}
