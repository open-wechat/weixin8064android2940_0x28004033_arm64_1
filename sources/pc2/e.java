package pc2;

import ah0.v;
import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import kotlin.jvm.internal.o;
import mj0.n;
import oe2.q3;

/* loaded from: classes.dex */
public final class e implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f326524a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f326525b;

    public e(String str, MMRoundCornerImageView mMRoundCornerImageView) {
        this.f326524a = str;
        this.f326525b = mMRoundCornerImageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!o.b(((q3) aVar.f356742a).getUrl(), this.f326524a) || bitmap == null) {
            return;
        }
        v.V(new d(this.f326525b, bitmap));
    }
}
