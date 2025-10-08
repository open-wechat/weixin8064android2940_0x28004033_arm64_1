package gu;

import kotlin.Result;

/* loaded from: classes12.dex */
public final class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f256083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f256084e;

    public y2(di5.l lVar, String str) {
        this.f256083d = lVar;
        this.f256084e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        this.f256083d.invoke(Result.m310boximpl(Result.m311constructorimpl(r.f256012a.b(this.f256084e))));
    }
}
