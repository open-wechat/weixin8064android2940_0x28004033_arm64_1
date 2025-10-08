package p003if;

import af.m;
import af.s;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import ze.i;

/* loaded from: classes8.dex */
public class r0 implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f269720a;

    public r0(f fVar) {
        this.f269720a = fVar;
    }

    @Override // af.s
    public void d(m mVar) {
        f fVar = this.f269720a;
        m2.j(fVar.B(), "getSnapshotAsync", null);
        fVar.N1 = mVar;
        m2.j(fVar.B(), "takeScreenshot", null);
        i.b(fVar.f298016f, fVar.f298015e, fVar.f298014d);
    }

    @Override // af.s
    public Bitmap g() {
        return this.f269720a.O1;
    }
}
