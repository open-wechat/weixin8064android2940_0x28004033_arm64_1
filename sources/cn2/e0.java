package cn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import ki3.r2;
import ph5.n0;
import rd5.t0;

/* loaded from: classes13.dex */
public final class e0 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f25445d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f25446e;

    public e0(ui3.z status) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f25445d = new ArrayList();
        this.f25446e = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.f25445d;
        if (!arrayList.isEmpty()) {
            String str = (String) n0.g0(arrayList);
            arrayList.remove(arrayList.size() - 1);
            kk3.c0.f290904a.j(str);
        }
        ArrayList arrayList2 = this.f25446e;
        if (!arrayList2.isEmpty()) {
            arrayList2.remove(arrayList2.size() - 1);
        }
        m2.j("MicroMsg.FinderSubVideoFilePlugin", "current file list size:" + arrayList.size(), null);
    }

    @Override // ki3.r2
    public void release() {
        m2.j("MicroMsg.FinderSubVideoFilePlugin", "release", null);
        ((t0) t0.f344539d).g(new d0(this));
    }
}
