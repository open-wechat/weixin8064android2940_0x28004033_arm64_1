package vd4;

import android.graphics.SurfaceTexture;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f381029e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(p1 p1Var, di5.l lVar) {
        super(1);
        this.f381028d = p1Var;
        this.f381029e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Size size;
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        if (surfaceTexture == null) {
            return null;
        }
        p1 p1Var = this.f381028d;
        pd4.a aVar = p1Var.f381089c;
        if (aVar != null) {
            ((rd4.a) aVar).f344472n = surfaceTexture;
        }
        if (aVar != null) {
            aVar.a();
        }
        pd4.a aVar2 = p1Var.f381089c;
        if (aVar2 == null || (size = ((rd4.a) aVar2).f344464f) == null) {
            return null;
        }
        p1Var.p(size);
        boolean z16 = x8.f182599a;
        p1Var.I = System.currentTimeMillis();
        p1Var.o(yc4.v.aa().f269421a);
        di5.l lVar = this.f381029e;
        if (lVar == null) {
            return null;
        }
        lVar.invoke(Boolean.TRUE);
        return null;
    }
}
