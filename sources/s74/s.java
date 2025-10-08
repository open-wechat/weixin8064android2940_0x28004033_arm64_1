package s74;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class s implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f353656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f353657b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f353658c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.v f353659d;

    public s(String str, ImageView imageView, m0 m0Var, qa0.v vVar) {
        this.f353656a = str;
        this.f353657b = imageView;
        this.f353658c = m0Var;
        this.f353659d = vVar;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... extraObj) {
        kotlin.jvm.internal.o.g(extraObj, "extraObj");
        if (bitmap != null) {
            bitmap.getWidth();
        }
        if (bitmap != null) {
            bitmap.getHeight();
        }
        ImageView imageView = this.f353657b;
        if (imageView != null) {
            imageView.getTag(R.id.o9g);
        }
        boolean zB = kotlin.jvm.internal.o.b(imageView != null ? imageView.getTag(R.id.o9g) : null, this.f353656a);
        qa0.v vVar = this.f353659d;
        if (!zB) {
            m2.e("MicroMsg.TingImageFeatureService", "loadTingImage onImageLoadComplete tag not equal, imageView: %s", imageView);
            if (vVar != null) {
                vVar.a(str, view, bitmap, imageView == null);
                return;
            }
            return;
        }
        this.f353658c.getClass();
        ah0.v.V(new l0(bitmap, imageView));
        if (vVar != null) {
            vVar.a(str, view, bitmap, (bitmap == null || bitmap.isRecycled()) ? false : true);
        }
    }
}
