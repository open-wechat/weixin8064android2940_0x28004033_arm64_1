package ii3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class j0 extends l0 implements s0 {
    public List A;

    /* renamed from: y, reason: collision with root package name */
    public h0 f270373y;

    /* renamed from: z, reason: collision with root package name */
    public r0 f270374z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(c65.b lifeCycleKeeper, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        super(lifeCycleKeeper, i16);
        i17 = (i18 & 4) != 0 ? 1 : i17;
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        this.f270373y = new h0(lifeCycleKeeper, this.f270329m, this.f270325i, i17, new i0(this));
    }

    @Override // ii3.s0
    public void a(r0 r0Var) {
        this.f270374z = r0Var;
    }

    @Override // ii3.l0, ii3.e
    public void g(com.tencent.mm.protobuf.g gVar, boolean z16) {
        List listQ0 = null;
        if (!d()) {
            gVar = null;
        }
        List list = this.A;
        if (list != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AudioCacheInfo) it.next()).C);
            }
            listQ0 = ph5.n0.Q0(arrayList);
        }
        this.f270373y.a(z16, gVar, listQ0);
    }

    @Override // ii3.s0
    public h0 getHelper() {
        return this.f270373y;
    }
}
