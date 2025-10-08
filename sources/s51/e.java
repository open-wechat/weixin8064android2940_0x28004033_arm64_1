package s51;

import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f351910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f351912f;

    public e(y yVar, int i16, String str) {
        this.f351910d = yVar;
        this.f351911e = i16;
        this.f351912f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.x(this.f351910d, String.valueOf(this.f351911e), "fail", this.f351912f);
    }
}
