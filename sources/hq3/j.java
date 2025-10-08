package hq3;

import com.tencent.mm.sdk.platformtools.m2;
import eq3.h0;

/* loaded from: classes9.dex */
public class j implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ m f264383d;

    public j(m mVar) {
        this.f264383d = mVar;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return true;
        }
        m mVar = this.f264383d;
        if (mVar.f264397r != -85.0f || mVar.f264398s != -1000.0f) {
            return false;
        }
        mVar.f264397r = f17;
        mVar.f264398s = f16;
        h0.fa().f264352d = mVar.f264397r;
        h0.fa().f264353e = mVar.f264398s;
        if (!mVar.f264395p) {
            return false;
        }
        m2.j("MicroMsg.ShakeCardService", "ShakeCardService do netscen from onGetLocation()", null);
        mVar.f();
        return false;
    }
}
