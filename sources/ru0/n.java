package ru0;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class n extends t {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f349598b;

    public n(p pVar) {
        this.f349598b = pVar;
    }

    @Override // ru0.t
    public void a(boolean z16, double d16, double d17, int i16, double d18, double d19, double d26, String str, String str2, int i17) {
        p.a(this.f349598b, z16, d16, d17, d26, d19, false);
        if (z16) {
            p pVar = this.f349598b;
            pVar.f349614k = d16;
            pVar.f349615l = d17;
            pVar.f349616m = i16;
            pVar.f349617n = d18;
            pVar.f349618o = d19;
            pVar.f349619p = d26;
            pVar.f349620q = str;
            pVar.f349621r = str2;
            pVar.f349622s = i17;
            pVar.f349613j = true;
            pVar.f349612i = false;
            pVar.f349611h = System.currentTimeMillis();
            p.b(pVar, 67591);
        }
        m2.j("MicroMsg.LocationGeo", "onGetLocationWgs84 fLongitude: %f fLatitude:%f locType:%d %f:spped", Double.valueOf(d17), Double.valueOf(d16), Integer.valueOf(i16), Double.valueOf(d18));
        new q3(Looper.getMainLooper()).postDelayed(new m(this, z16, d16, d17, i16, d18, d19, d26), 200L);
    }
}
