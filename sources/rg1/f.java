package rg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f345617d;

    public f(j jVar) {
        this.f345617d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.ConvChooseHelper", "start calculateChooseConvSize", null);
        j jVar = this.f345617d;
        jVar.e();
        jVar.f345621h.a(jVar.h(), jVar, bg1.d.i().e().f444547i);
    }
}
