package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f352033d;

    /* renamed from: e */
    public final /* synthetic */ int f352034e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f352035f;

    /* renamed from: g */
    public final /* synthetic */ b64.f f352036g;

    /* renamed from: h */
    public final /* synthetic */ Context f352037h;

    /* renamed from: i */
    public final /* synthetic */ String f352038i;

    public j(ImageView imageView, int i16, Bitmap bitmap, b64.f fVar, Context context, String str) {
        this.f352033d = imageView;
        this.f352034e = i16;
        this.f352035f = bitmap;
        this.f352036g = fVar;
        this.f352037h = context;
        this.f352038i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (kotlin.jvm.internal.o.b(this.f352033d.getTag(R.id.d41), Integer.valueOf(this.f352034e))) {
            u.i(u.f352096a, this.f352033d, this.f352035f, this.f352036g.J0(), this.f352037h, 0.0f, this.f352038i, 16, null);
        }
    }
}
