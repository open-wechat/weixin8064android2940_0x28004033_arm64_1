package u32;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class y0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f369544a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f369545b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f369546c;

    public y0(String str, b1 b1Var, int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f369544a = str;
        this.f369545b = b1Var;
        this.f369546c = h0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) throws IOException {
        Bitmap bitmap = (Bitmap) obj;
        b1 b1Var = this.f369545b;
        if (!kotlin.jvm.internal.o.b(this.f369544a, b1Var.f369296e)) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "isLocal. image url changed", null);
            return;
        }
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "isLocal. bitmap is null", null);
            return;
        }
        String str = ((String) aVar.f356742a) + ResourcesUtils.JPG;
        com.tencent.mm.sdk.platformtools.x.z0(bitmap, 90, Bitmap.CompressFormat.JPEG, str, false);
        kotlinx.coroutines.x0 x0VarA = us4.m.a((View) this.f369546c.f292782d);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarA, kotlinx.coroutines.internal.b0.f293133a, null, new x0(b1Var, str, bitmap, null), 2, null);
    }
}
