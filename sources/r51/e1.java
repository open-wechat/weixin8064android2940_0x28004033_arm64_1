package r51;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class e1 implements TencentMap.InfoWindowAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342102a;

    public e1(n1 n1Var) {
        this.f342102a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
    public View getInfoWindow(Marker marker) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ie1.b bVar = null;
        if (marker == null) {
            return null;
        }
        if (x8.K0((String) marker.getTag())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "realMarker.getTag is null, return", null);
            return null;
        }
        if (((String) marker.getTag()).endsWith("#label")) {
            return null;
        }
        m1 m1VarZ = this.f342102a.z((String) marker.getTag());
        if (m1VarZ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "[getInfoWindow] appbrandMarker is null, return", null);
            return null;
        }
        o2 o2Var = m1VarZ.f342156b;
        if (o2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "[getInfoWindow] appBrandMarker.appBrandMarkerOptions is null, return", null);
            return null;
        }
        m2 m2Var = o2Var.f342279s;
        if (m2Var == null) {
            return null;
        }
        Object[] objArr = new Object[2];
        objArr[0] = m1VarZ;
        objArr[1] = Boolean.valueOf(m2Var.f342182r != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "marker:%s calloutStyle.view is %b", objArr);
        if (m2Var.f342182r != null || m2Var.f342183s != null) {
            if (m1VarZ.f342163e == null) {
                m1VarZ.f342163e = new ImageView(this.f342102a.f342192a);
            }
            Bitmap bitmapW = m2Var.f342183s;
            if (bitmapW == null) {
                bitmapW = com.tencent.mm.sdk.platformtools.x.W(m2Var.f342182r);
            }
            if (bitmapW == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "marker:%s calloutStyle.view exist but bitmap is null", null);
            }
            synchronized (this.f342102a.f342236w) {
                ImageView imageView = m1VarZ.f342163e;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmapW);
                }
            }
            return m1VarZ.f342163e;
        }
        n1 n1Var = this.f342102a;
        n1Var.getClass();
        LinkedList linkedList = g3.f342118b;
        synchronized (linkedList) {
            if (linkedList.size() > 0) {
                bVar = (ie1.b) linkedList.removeFirst();
                if (bVar != null && ViewGroup.class.isInstance(bVar.getParent())) {
                    ((ViewGroup) bVar.getParent()).removeView(bVar);
                }
            }
        }
        if (bVar == null) {
            bVar = new ie1.b(n1Var.f342192a);
        }
        bVar.setText("");
        bVar.setTextSize(12);
        bVar.setTextColor(ie1.b.f269468e);
        bVar.setTitlePadding(0);
        bVar.setGravity("center");
        int i16 = ie1.b.f269469f;
        ie1.b bVar2 = bVar;
        bVar2.a(0, 0, i16, i16, 0, 0, 0, 0, 0);
        bVar.setText(m2Var.f342165a);
        bVar.setTextSize(m2Var.f342167c);
        bVar.setTextColor(m2Var.f342166b);
        bVar.setTitlePadding(m2Var.f342172h);
        bVar.setGravity(m2Var.f342179o);
        bVar2.a(m2Var.f342168d, m2Var.f342169e, m2Var.f342170f, m2Var.f342171g, m2Var.f342173i, m2Var.f342175k, m2Var.f342176l, m2Var.f342174j, m2Var.f342177m);
        return bVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.InfoWindowAdapter
    public void onInfoWindowDettached(Marker marker, View view) {
        if (view instanceof ie1.b) {
            ie1.b bVar = (ie1.b) view;
            LinkedList linkedList = g3.f342118b;
            synchronized (linkedList) {
                if (linkedList.size() <= 0) {
                    linkedList.push(bVar);
                }
            }
        }
    }
}
