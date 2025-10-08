package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f352060d;

    /* renamed from: e */
    public final /* synthetic */ String f352061e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f352062f;

    /* renamed from: g */
    public final /* synthetic */ boolean f352063g;

    /* renamed from: h */
    public final /* synthetic */ Context f352064h;

    /* renamed from: i */
    public final /* synthetic */ float f352065i;

    public n(ImageView imageView, String str, Bitmap bitmap, boolean z16, Context context, float f16) {
        this.f352060d = imageView;
        this.f352061e = str;
        this.f352062f = bitmap;
        this.f352063g = z16;
        this.f352064h = context;
        this.f352065i = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object tag = this.f352060d.getTag(R.id.d41);
        String str = this.f352061e;
        if (kotlin.jvm.internal.o.b(tag, str)) {
            u.i(u.f352096a, this.f352060d, this.f352062f, this.f352063g, this.f352064h, this.f352065i, null, 32, null);
            return;
        }
        m2.s("MicroMsg.TextStatus.StatusImgHandler", "loadByUrl: curTag:" + tag + " tag:" + str, null);
    }
}
