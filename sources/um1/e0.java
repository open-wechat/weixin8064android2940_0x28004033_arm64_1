package um1;

import android.graphics.PorterDuff;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f374305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f374306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f374307f;

    public e0(ImageView imageView, int i16, int i17) {
        this.f374305d = imageView;
        this.f374306e = i16;
        this.f374307f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f374306e;
        ImageView imageView = this.f374305d;
        imageView.setImageResource(i16);
        imageView.setColorFilter(this.f374307f, PorterDuff.Mode.SRC_IN);
    }
}
