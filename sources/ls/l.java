package ls;

import android.widget.ImageView;
import com.tencent.mm.R;
import ct4.z;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f299412d;

    /* renamed from: e */
    public final /* synthetic */ f30.e f299413e;

    /* renamed from: f */
    public final /* synthetic */ z f299414f;

    public l(m mVar, f30.e eVar, z zVar) {
        this.f299412d = mVar;
        this.f299413e = eVar;
        this.f299414f = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView;
        zs4.c cVar = (zs4.c) this.f299412d.h().d("Common_ImageViewRef");
        if (cVar == null || (imageView = (ImageView) cVar.get()) == null) {
            return;
        }
        Object tag = imageView.getTag(R.id.h9z);
        f30.e eVar = this.f299413e;
        if (!o.b(tag, eVar.f225757b)) {
            imageView = null;
        }
        if (imageView != null) {
            n.f299415a.a(((k) this.f299414f.i("key_record_params")).f299408b, eVar.f225758c, imageView);
            imageView.setImageBitmap(eVar.f225758c);
            imageView.setBackgroundDrawable(null);
        }
    }
}
