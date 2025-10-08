package b93;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes9.dex */
public final class n implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f13416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13417b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13418c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f13419d;

    public n(v vVar, boolean z16, int i16, Bitmap bitmap) {
        this.f13416a = vVar;
        this.f13417b = z16;
        this.f13418c = i16;
        this.f13419d = bitmap;
    }

    @Override // b93.g
    public void a() {
        v vVar = this.f13416a;
        vVar.j();
        vVar.f13444q = vVar.f();
        boolean z16 = this.f13417b;
        Bitmap bitmap = this.f13419d;
        int i16 = this.f13418c;
        if (z16) {
            ((t0) t0.f344539d).b(new m(vVar, i16, bitmap), "MultiTasklLoopTag");
            StringBuilder sb6 = new StringBuilder("auto hideUIC,id:");
            MultiTaskInfo multiTaskInfo = vVar.f13397a;
            sb6.append(multiTaskInfo != null ? multiTaskInfo.field_id : null);
            m2.j("MicroMsg.PageMultiTaskHelper", sb6.toString(), null);
            bv4.m mVarC = n0.c(l0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            l0.ec((l0) mVarC, 0, "MultiTaskForSnapshotMinusScreen", 1048576, null, 8, null);
        } else {
            vVar.l(vVar.F(i16) ? vVar.P(bitmap, vVar.f13444q) : null, i16 == 4);
        }
        s83.c cVar = vVar.f13431d;
        if (cVar != null) {
            ((s83.i) cVar).t(false);
        }
    }
}
