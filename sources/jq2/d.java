package jq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f282114d;

    public d(e eVar) {
        this.f282114d = eVar;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        m2.j("MicroMsg.FaceFlashManagerData", "onGetLocation isOk: %b, %s, %s", Boolean.valueOf(z16), Float.valueOf(f17), Float.valueOf(f16));
        if (!z16) {
            return true;
        }
        e eVar = this.f282114d;
        eVar.A = f17;
        eVar.B = f16;
        ((ru0.p) eVar.f282133y).k(eVar.f282134z);
        return true;
    }
}
