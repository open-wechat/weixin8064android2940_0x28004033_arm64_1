package ho1;

import com.tencent.mm.plugin.fts.logic.h3;
import java.util.List;
import nt0.t7;

/* loaded from: classes7.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f263636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f263637e;

    public d0(List list, x xVar) {
        this.f263636d = list;
        this.f263637e = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("Delete ALL FTS, talker count:  ");
        List list = this.f263636d;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", sb6.toString(), null);
        ((h3) ((t7) bv4.n0.c(t7.class))).aa();
        int size = list.size();
        x xVar = this.f263637e;
        int[] iArr = xVar.f263758h;
        iArr[3] = iArr[3] + size;
        xVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Done delete FTS.", null);
    }
}
