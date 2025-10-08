package ii3;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class z0 extends e0 {
    public final androidx.lifecycle.y A;
    public final LifecycleScope B;
    public final b1 C;
    public di5.q D;
    public final List E;
    public q2 F;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f270435z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c65.b lifeCycleKeeper, ArrayList images, int i16, androidx.lifecycle.y yVar) {
        super(lifeCycleKeeper, images, i16);
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(images, "images");
        this.f270435z = images;
        this.A = yVar;
        this.B = new LifecycleScope(this.f270321e, yVar, 1);
        this.E = new ArrayList();
        this.C = new b1(lifeCycleKeeper, this.f270329m, this.f270325i, 103, new w0(this));
    }

    @Override // ii3.e
    public void g(com.tencent.mm.protobuf.g gVar, boolean z16) {
        us4.i.d(this.B, null, new x0(this, z16, null), 1, null);
    }

    @Override // ii3.e0, ii3.e
    public boolean i() {
        return false;
    }

    @Override // ii3.e
    public void n() {
        this.F = us4.i.d(this.B, null, new y0(this, null), 1, null);
    }
}
