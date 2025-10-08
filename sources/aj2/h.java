package aj2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f3988d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f3989e;

    /* renamed from: f */
    public final /* synthetic */ int f3990f;

    /* renamed from: g */
    public final /* synthetic */ int f3991g;

    public h(l lVar, LinkedList linkedList, int i16, int i17) {
        this.f3988d = lVar;
        this.f3989e = linkedList;
        this.f3990f = i16;
        this.f3991g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a(this.f3988d, this.f3989e, this.f3990f, this.f3991g);
    }
}
