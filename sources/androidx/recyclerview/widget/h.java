package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f7759d;

    /* renamed from: e */
    public final /* synthetic */ i f7760e;

    public h(i iVar, c0 c0Var) {
        this.f7760e = iVar;
        this.f7759d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f7760e;
        k kVar = iVar.f7770g;
        if (kVar.f7805f == iVar.f7769f) {
            List list = iVar.f7768e;
            kVar.f7803d = list;
            kVar.f7804e = Collections.unmodifiableList(list);
            this.f7759d.a(kVar.f7800a);
        }
    }
}
