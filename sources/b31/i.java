package b31;

import com.tencent.mm.plugin.appbrand.service.c0;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class i implements kg.a {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f11511a;

    public i(j jVar, WeakReference weakReference) {
        this.f11511a = weakReference;
    }

    @Override // kg.a
    public void a(String str, di5.l lVar) {
    }

    @Override // kg.a
    public byte[] readDataFromURLSync(String str) {
        byte[] bArrA = dd.a.f210114a.a(str, (c0) this.f11511a.get());
        return bArrA == null ? new byte[0] : bArrA;
    }
}
