package s54;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import wk5.n0;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f352083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f352084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f352085g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f352086h;

    public r(String str, ImageView imageView, boolean z16, Bitmap bitmap, float f16) {
        this.f352082d = str;
        this.f352083e = imageView;
        this.f352084f = z16;
        this.f352085g = bitmap;
        this.f352086h = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map = u.f352097b;
        ImageView imageView = this.f352083e;
        String str = (String) ((LinkedHashMap) map).get(String.valueOf(imageView.hashCode()));
        imageView.hashCode();
        String str2 = this.f352082d;
        if ((!n0.K(str2)) && !kotlin.jvm.internal.o.b(str, str2)) {
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "setImageWithGradient() skip, with: iv = " + imageView.hashCode() + ", oldIvBindInfo=" + str2 + ", needBindInfo=" + str, null);
            return;
        }
        boolean z16 = this.f352084f;
        Bitmap bitmap = this.f352085g;
        if (!z16 && bitmap.getWidth() != 0 && imageView.getWidth() != 0 && bitmap.getHeight() / bitmap.getWidth() >= imageView.getHeight() / imageView.getWidth()) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        o65.d dVar = new o65.d();
        dVar.b(bitmap);
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        o65.p pVar = dVar.f316908e;
        pVar.f316957b.d();
        if (z16) {
            pVar.f316957b.b().d(this.f352086h);
        }
        dVar.a(new q(imageView));
    }
}
