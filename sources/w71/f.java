package w71;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f389495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f389496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xd1.a f389497f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f389498g;

    public f(g gVar, boolean z16, Bitmap bitmap, xd1.a aVar, Bitmap bitmap2) {
        this.f389495d = z16;
        this.f389496e = bitmap;
        this.f389497f = aVar;
        this.f389498g = bitmap2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        boolean z16 = this.f389495d;
        xd1.a aVar = this.f389497f;
        if (!z16 || (bitmap = this.f389496e) == null) {
            aVar.setImageBitmap(this.f389498g);
        } else {
            aVar.setImageBitmap(bitmap);
        }
    }
}
