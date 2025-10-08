package b93;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class o implements c93.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f13420a;

    public o(v vVar) {
        this.f13420a = vVar;
    }

    @Override // c93.d
    public void c(Bitmap bitmap, int i16) {
        m2.j("MicroMsg.PageMultiTaskHelper", "swipeBack animation end, way:" + i16, null);
        bv4.m mVarC = n0.c(l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        l0.ec((l0) mVarC, 2, null, 0, null, 14, null);
        v vVar = this.f13420a;
        Bitmap bitmapP = vVar.F(i16) ? vVar.P(bitmap, vVar.f13444q) : null;
        vVar.r(bitmapP, vVar.f13447t);
        this.f13420a.X(bitmapP, i16 == 4, false, false, true);
        s83.c cVar = vVar.f13431d;
        if (cVar != null) {
            ((s83.i) cVar).t(true);
        }
    }

    @Override // c93.d
    public void e(Bitmap bitmap, boolean z16, int i16) {
        m2.j("MicroMsg.PageMultiTaskHelper", "swipeBack start, isSwipeBack:" + z16 + " ,way:" + i16, null);
        v vVar = this.f13420a;
        vVar.O(new n(vVar, z16, i16, bitmap));
    }

    @Override // c93.d
    public void f(int i16) {
        m2.j("MicroMsg.PageMultiTaskHelper", "swipeBack animation cancel, way:" + i16, null);
        bv4.m mVarC = n0.c(l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        l0.ec((l0) mVarC, 2, null, 0, null, 14, null);
        v vVar = this.f13420a;
        s83.c cVar = vVar.f13431d;
        if (vVar.F(i16)) {
            s83.c cVar2 = vVar.f13431d;
            bitmapP = vVar.P(cVar2 != null ? cVar2.getBitmap() : null, vVar.f());
        }
        vVar.l(bitmapP, i16 == 4);
        vVar.r(bitmapP, vVar.f13447t);
        s83.c cVar3 = vVar.f13431d;
        if (cVar3 != null) {
            cVar3.k(true, vVar);
        }
        s83.c cVar4 = vVar.f13431d;
        if (cVar4 != null) {
            ((s83.i) cVar4).t(true);
        }
    }
}
