package bv1;

import di5.l;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f18232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f18233f;

    public b(String str, c cVar, l lVar) {
        this.f18231d = str;
        this.f18232e = cVar;
        this.f18233f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new tu1.a(this.f18231d).j().K(new a(this.f18232e, this.f18233f));
    }
}
