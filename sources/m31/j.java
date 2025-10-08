package m31;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f302162a;

    public j(k kVar) {
        this.f302162a = kVar;
    }

    @Override // m31.o
    public void onDone() {
        k kVar = this.f302162a;
        m mVar = kVar.f302163a.f302164a;
        if (mVar.f302169h.f302171g.j(mVar.f302165d)) {
            kVar.f302163a.f302164a.f302167f.invoke(Boolean.TRUE);
        } else {
            m2.j("MicroMsg.GameGLSurfaceView", "switch record not support!", null);
            kVar.f302163a.f302164a.f302167f.invoke(Boolean.FALSE);
        }
    }
}
