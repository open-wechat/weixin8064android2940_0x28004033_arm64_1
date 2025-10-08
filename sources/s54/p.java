package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import d30.l0;

/* loaded from: classes7.dex */
public final class p implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f352074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f352075b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f352076c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f352078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f352079f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f352080g;

    public p(String str, String str2, ImageView imageView, String str3, boolean z16, Context context, float f16) {
        this.f352074a = str;
        this.f352075b = str2;
        this.f352076c = imageView;
        this.f352077d = str3;
        this.f352078e = z16;
        this.f352079f = context;
        this.f352080g = f16;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        if (bitmap == null) {
            return;
        }
        w.a(new o(this.f352074a, this.f352075b, bitmap, this.f352076c, this.f352077d, this.f352078e, this.f352079f, this.f352080g));
    }
}
