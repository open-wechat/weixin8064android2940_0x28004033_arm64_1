package ip1;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import rd5.t0;

/* loaded from: classes8.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f271844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f271845e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f271846f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f271847g;

    public w(View view, Context context, Bitmap bitmap, String str) {
        this.f271844d = view;
        this.f271845e = context;
        this.f271846f = bitmap;
        this.f271847g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.f271844d.getWidth();
        int height = this.f271844d.getHeight();
        if (this.f271844d.getWidth() == 0 || this.f271844d.getHeight() == 0) {
            width = is4.a.b(this.f271845e, 268);
            height = is4.a.b(this.f271845e, 80);
        }
        int i16 = width;
        Context context = this.f271845e;
        View view = this.f271844d;
        Bitmap bitmap = this.f271846f;
        String str = this.f271847g;
        ((t0) t0.f344539d).a(new u(bitmap, height, i16, str, context, view));
    }
}
