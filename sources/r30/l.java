package r30;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f341767d;

    /* renamed from: e */
    public final /* synthetic */ f30.e f341768e;

    public l(m mVar, f30.e eVar) {
        this.f341767d = mVar;
        this.f341768e = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView;
        zs4.c cVar = (zs4.c) this.f341767d.h().d("Common_ImageViewRef");
        if (cVar == null || (imageView = (ImageView) cVar.get()) == null) {
            return;
        }
        Object tag = imageView.getTag(R.id.h9z);
        f30.e eVar = this.f341768e;
        if (!o.b(tag, eVar.f225757b)) {
            imageView = null;
        }
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i16 = layoutParams != null ? layoutParams.width : 0;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            int i17 = layoutParams2 != null ? layoutParams2.height : 0;
            imageView.setImageBitmap(eVar.f225758c);
            imageView.setBackgroundDrawable(null);
            Object tag2 = imageView.getTag(R.id.thl);
            if (tag2 != null) {
                View view = tag2 instanceof View ? (View) tag2 : null;
                if (view != null) {
                    view.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
                }
            }
            Object tag3 = imageView.getTag(R.id.thm);
            if (tag3 != null) {
                View view2 = tag3 instanceof View ? (View) tag3 : null;
                if (view2 != null) {
                    view2.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
                }
            }
        }
    }
}
