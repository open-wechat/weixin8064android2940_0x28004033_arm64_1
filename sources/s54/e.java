package s54;

import android.graphics.Bitmap;
import android.widget.ImageView;
import d30.l0;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class e implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f351999a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f352000b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f352001c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b64.f f352002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f352004f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f352005g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f352006h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f352007i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f352008j;

    public e(long j16, String str, String str2, b64.f fVar, String str3, ImageView imageView, int i16, WeakReference weakReference, String str4, a aVar) {
        this.f351999a = j16;
        this.f352000b = str;
        this.f352001c = str2;
        this.f352002d = fVar;
        this.f352003e = str3;
        this.f352004f = imageView;
        this.f352005g = i16;
        this.f352006h = weakReference;
        this.f352007i = str4;
        this.f352008j = aVar;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        if (bitmap == null) {
            return;
        }
        w.a(new d(this.f351999a, this.f352000b, this.f352001c, this.f352002d, bitmap, this.f352003e, this.f352004f, this.f352005g, this.f352006h, this.f352007i, this.f352008j));
    }
}
