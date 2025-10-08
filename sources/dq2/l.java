package dq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class l implements bb.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f215485a;

    public l(m mVar) {
        this.f215485a = mVar;
    }

    public void a(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "on result: %s, %s, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        m mVar = this.f215485a;
        b bVar = mVar.f215486d;
        if (bVar != null) {
            bVar.a(c.a(mVar.f215487e.f215477c, i16, i17, i18, i19));
        }
    }

    public void b(int i16, int i17, int i18) {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "on status: %s, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }
}
