package s51;

import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f351904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f351906f;

    public c(y yVar, int i16, String str) {
        this.f351904d = yVar;
        this.f351905e = i16;
        this.f351906f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.x(this.f351904d, String.valueOf(this.f351905e), oa.b.SUCCESS, this.f351906f);
    }
}
