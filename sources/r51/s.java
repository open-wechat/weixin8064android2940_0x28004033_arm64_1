package r51;

import android.widget.FrameLayout;
import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f342313d;

    public s(t tVar) {
        this.f342313d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f342313d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "setMarkerIconFromStream attachMarkerIcon, url=%s", tVar.f342315a);
        u uVar = tVar.f342316b;
        n1 n1Var = uVar.f342331p;
        String str = uVar.f342324f;
        Marker marker = uVar.f342325g;
        FrameLayout frameLayout = uVar.f342327i;
        String str2 = n1.f342190z0;
        n1Var.W(str, marker, frameLayout);
    }
}
