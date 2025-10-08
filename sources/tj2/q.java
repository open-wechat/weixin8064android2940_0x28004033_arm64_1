package tj2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.plugin.finder.view.FinderMultiPhotoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f365039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f365040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f365041g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f365042h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bitmap f365043i;

    public q(a0 a0Var, String str, h0 h0Var, Bitmap bitmap, int i16, Bitmap bitmap2) {
        this.f365038d = a0Var;
        this.f365039e = str;
        this.f365040f = h0Var;
        this.f365041g = bitmap;
        this.f365042h = i16;
        this.f365043i = bitmap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f365038d;
        a0Var.f364980s.add(this.f365039e);
        Object obj = this.f365040f.f292782d;
        if (obj != null && this.f365041g != null) {
            ArrayList arrayList = a0Var.f364982u;
            kotlin.jvm.internal.o.d(obj);
            arrayList.add(obj);
        }
        FinderMultiPhotoLayout finderMultiPhotoLayout = a0Var.f364971g;
        if (finderMultiPhotoLayout == null) {
            kotlin.jvm.internal.o.o("photoGridView");
            throw null;
        }
        List<View> childList = finderMultiPhotoLayout.getChildList();
        int i16 = this.f365042h;
        View view = childList.get(i16);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.MMImageView");
        MMImageView mMImageView = (MMImageView) view;
        mMImageView.setColorFilter(0);
        mMImageView.setAlpha(1.0f);
        Drawable drawable = mMImageView.getDrawable();
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate != null) {
            drawableMutate.setAlpha(255);
        }
        mMImageView.setPadding(0, 0, 0, 0);
        mMImageView.setImageBitmap(this.f365043i);
        m2.j("PostMediaWidget", "add thumb file, index:" + i16, null);
    }
}
