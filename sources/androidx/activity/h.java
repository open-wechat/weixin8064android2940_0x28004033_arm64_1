package androidx.activity;

import java.util.ArrayDeque;

/* loaded from: classes12.dex */
public class h implements a {

    /* renamed from: d */
    public final g f4890d;

    /* renamed from: e */
    public final /* synthetic */ i f4891e;

    public h(i iVar, g gVar) {
        this.f4891e = iVar;
        this.f4890d = gVar;
    }

    @Override // androidx.activity.a
    public void cancel() {
        ArrayDeque arrayDeque = this.f4891e.f4893b;
        g gVar = this.f4890d;
        arrayDeque.remove(gVar);
        gVar.removeCancellable(this);
    }
}
