package qr2;

import kotlin.Result;

/* loaded from: classes6.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f339353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f339354e;

    public q(di5.l lVar, Boolean bool) {
        this.f339353d = lVar;
        this.f339354e = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        this.f339353d.invoke(Result.m310boximpl(Result.m311constructorimpl(this.f339354e)));
    }
}
