package tv1;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f367156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f367157e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f367158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f367159g;

    public d(Context context, ImageView imageView, String str, int i16) {
        this.f367156d = context;
        this.f367157e = imageView;
        this.f367158f = str;
        this.f367159g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.b(this.f367156d, this.f367157e, this.f367158f, this.f367159g);
    }
}
