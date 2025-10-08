package p003if;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269706d;

    public m0(f fVar) {
        this.f269706d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269706d;
        if (fVar.f269646h != null) {
            if (fVar.K1.get() && fVar.S) {
                String strB = fVar.B();
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(fVar.f269666v1 != null);
                m2.j(strB, "applySurface setSurface mSurfacePipSet:%b", objArr);
                if (fVar.f269666v1 != null) {
                    m2.j(fVar.B(), "applySurface setSurface:%d", Integer.valueOf(fVar.f269666v1.hashCode()));
                }
                fVar.f269646h.setSurface(fVar.f269666v1);
                return;
            }
            if (fVar.S) {
                return;
            }
            String strB2 = fVar.B();
            Object[] objArr2 = new Object[1];
            objArr2[0] = Boolean.valueOf(fVar.f269645g != null);
            m2.j(strB2, "applySurface setSurface mSurface:%b", objArr2);
            fVar.f269646h.setSurface(fVar.f269645g);
        }
    }
}
