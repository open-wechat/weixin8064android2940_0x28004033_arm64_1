package pv;

import kotlin.Result;

/* loaded from: classes12.dex */
public final class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f331032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f331033e;

    public y1(di5.l lVar, String str) {
        this.f331032d = lVar;
        this.f331033e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        this.f331032d.invoke(Result.m310boximpl(Result.m311constructorimpl(cv.b3.f206188a.a(this.f331033e, true))));
    }
}
