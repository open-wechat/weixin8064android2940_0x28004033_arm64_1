package b5;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f12515a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12516b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12517c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12518d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12519e;

    /* renamed from: f, reason: collision with root package name */
    public final List f12520f;

    public f(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.f12516b = arrayList;
        this.f12517c = 16;
        this.f12518d = 12544;
        this.f12519e = -1;
        ArrayList arrayList2 = new ArrayList();
        this.f12520f = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            throw new IllegalArgumentException("Bitmap is not valid");
        }
        arrayList2.add(j.f12530e);
        this.f12515a = bitmap;
        arrayList.add(k.f12535d);
        arrayList.add(k.f12536e);
        arrayList.add(k.f12537f);
        arrayList.add(k.f12538g);
        arrayList.add(k.f12539h);
        arrayList.add(k.f12540i);
    }

    public AsyncTask a(h hVar) {
        if (hVar != null) {
            return new e(this, hVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f12515a);
        }
        throw new IllegalArgumentException("listener can not be null");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b5.j b() {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.f.b():b5.j");
    }
}
