package r51;

import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Marker f342097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f342098e;

    public d0(n1 n1Var, Marker marker, o2 o2Var) {
        this.f342097d = marker;
        this.f342098e = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2 m2Var = this.f342098e.f342279s;
        this.f342097d.setInfoWindowOffset(m2Var.f342180p, m2Var.f342181q);
    }
}
