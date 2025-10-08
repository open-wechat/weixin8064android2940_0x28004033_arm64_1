package ld2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import md2.k4;

/* loaded from: classes3.dex */
public final class e implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ View f297589a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f297590b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f297591c;

    public e(View view, di5.l lVar, kotlin.jvm.internal.h0 h0Var) {
        this.f297589a = view;
        this.f297590b = lVar;
        this.f297591c = h0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) throws Resources.NotFoundException {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            f fVar = f.f297606a;
            com.tencent.mm.sdk.platformtools.m2.j("BlurAvatarUtil", "loadAvatarBlurBg resource is null!", null);
            di5.l lVar = this.f297590b;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        k4 k4Var = k4.f304092a;
        View view = this.f297589a;
        d dVar = new d(this.f297591c, this.f297590b);
        kotlin.jvm.internal.o.g(view, "view");
        int color = a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_6);
        md2.a3 a3Var = new md2.a3(view, dVar);
        ((rd5.t0) rd5.t0.f344539d).g(new zi0.d(bitmap, a3Var, 8.0f, color));
    }
}
