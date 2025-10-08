package u32;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import oe2.q3;

/* loaded from: classes3.dex */
public final class a1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f369278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f369279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f369280c;

    public a1(String str, b1 b1Var, int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f369278a = str;
        this.f369279b = b1Var;
        this.f369280c = h0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        b1 b1Var = this.f369279b;
        if (!kotlin.jvm.internal.o.b(this.f369278a, b1Var.f369296e)) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "image url changed", null);
            return;
        }
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "bitmap is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        q3 q3Var = (q3) aVar.f356742a;
        sb6.append(q3Var != null ? q3Var.getPath() : null);
        sb6.append(ResourcesUtils.JPG);
        String string = sb6.toString();
        if (!com.tencent.mm.sdk.platformtools.x.z0(bitmap, 90, Bitmap.CompressFormat.JPEG, string, false)) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "save bitmap failed", null);
        }
        kotlinx.coroutines.x0 x0VarA = us4.m.a((View) this.f369280c.f292782d);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarA, kotlinx.coroutines.internal.b0.f293133a, null, new z0(b1Var, string, bitmap, null), 2, null);
    }
}
