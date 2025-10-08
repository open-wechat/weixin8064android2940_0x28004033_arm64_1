package qo1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f338353d;

    public c(f fVar) {
        this.f338353d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f338353d;
        m2.j(fVar.f338357a, "release gl environment", null);
        um0.i.f374260a.s(fVar.f338361e);
    }
}
