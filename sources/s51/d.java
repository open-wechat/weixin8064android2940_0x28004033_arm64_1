package s51;

import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f351907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f351909f;

    public d(y yVar, int i16, String str) {
        this.f351907d = yVar;
        this.f351908e = i16;
        this.f351909f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.x(this.f351907d, String.valueOf(this.f351908e), "fail", this.f351909f);
    }
}
