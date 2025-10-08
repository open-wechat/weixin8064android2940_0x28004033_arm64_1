package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import d30.l0;

/* loaded from: classes7.dex */
public final class l implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f352047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f352048b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b64.f f352049c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352051e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f352052f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f352053g;

    public l(ImageView imageView, String str, b64.f fVar, String str2, int i16, Context context, String str3) {
        this.f352047a = imageView;
        this.f352048b = str;
        this.f352049c = fVar;
        this.f352050d = str2;
        this.f352051e = i16;
        this.f352052f = context;
        this.f352053g = str3;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        if (bitmap == null) {
            return;
        }
        w.a(new k(this.f352047a, this.f352048b, this.f352049c, bitmap, this.f352050d, this.f352051e, this.f352052f, this.f352053g));
    }
}
