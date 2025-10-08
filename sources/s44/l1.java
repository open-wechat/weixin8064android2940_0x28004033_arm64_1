package s44;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f351837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f351838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f351839f;

    public l1(Bitmap bitmap, String str, di5.l lVar) {
        this.f351837d = bitmap;
        this.f351838e = str;
        this.f351839f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String path = this.f351838e;
        kotlin.jvm.internal.o.f(path, "$path");
        s54.w.c(this.f351837d, path);
        kotlin.jvm.internal.o.f(path, "$path");
        this.f351839f.invoke(path);
    }
}
