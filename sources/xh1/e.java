package xh1;

import android.view.View;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f423729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f423730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f423731f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wt.y f423732g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k75.a f423733h;

    public e(k kVar, int i16, View view, wt.y yVar, k75.a aVar) {
        this.f423729d = kVar;
        this.f423730e = i16;
        this.f423731f = view;
        this.f423732g = yVar;
        this.f423733h = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.b(this.f423729d, this.f423730e, this.f423731f, this.f423732g, this.f423733h);
    }
}
