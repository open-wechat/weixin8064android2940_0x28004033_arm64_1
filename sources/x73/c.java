package x73;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f421255d;

    public c(f fVar) {
        this.f421255d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f421255d;
        m2.j(fVar.f421259a, "release gl environment", null);
        um0.i.f374260a.s(fVar.f421263e);
    }
}
