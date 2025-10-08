package xh1;

import android.graphics.Point;
import android.view.View;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wt.y f423749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Point f423750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Point f423751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yh1.b f423752g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f423753h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f423754i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f423755m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k75.a f423756n;

    public i(wt.y yVar, Point point, Point point2, yh1.b bVar, k kVar, int i16, View view, k75.a aVar) {
        this.f423749d = yVar;
        this.f423750e = point;
        this.f423751f = point2;
        this.f423752g = bVar;
        this.f423753h = kVar;
        this.f423754i = i16;
        this.f423755m = view;
        this.f423756n = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wt.y yVar = this.f423749d;
        yVar.f416983f = this.f423750e;
        yVar.f416982e = this.f423751f;
        yh1.b bVar = this.f423752g;
        yVar.f416989l = bVar != null ? bVar.a() : false;
        k.b(this.f423753h, this.f423754i, this.f423755m, yVar, this.f423756n);
    }
}
