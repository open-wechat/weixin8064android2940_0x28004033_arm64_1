package p93;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f325844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f325845b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f325846c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f325847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f325848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f325849f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f325850g;

    public g(i iVar, s0 s0Var, String str, ImageView imageView, MultiTaskInfo multiTaskInfo, ImageView imageView2, View view) {
        this.f325844a = iVar;
        this.f325845b = s0Var;
        this.f325846c = str;
        this.f325847d = imageView;
        this.f325848e = multiTaskInfo;
        this.f325849f = imageView2;
        this.f325850g = view;
    }

    @Override // xu0.k
    public final void a(String str, View view, Bitmap bitmap, Object[] objArr) {
        f0 f0Var = null;
        f0Var = null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        if (imageView != null && bitmap != null) {
            i iVar = this.f325844a;
            iVar.getClass();
            m2.j("MicroMsg.MultiTask.MinusScreenRoundCornerConvert", "loadImage callback " + imageView.hashCode() + ' ' + bitmap, null);
            RecyclerView recyclerViewL = this.f325845b.l();
            RecyclerView.LayoutManager layoutManager = recyclerViewL != null ? recyclerViewL.getLayoutManager() : null;
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            int i16 = gridLayoutManager != null ? gridLayoutManager.f7537w : 1;
            com.tencent.mm.plugin.multitask.ui.minusscreen.b.f141748a.getClass();
            float fG = (oj.g() - (com.tencent.mm.plugin.multitask.ui.minusscreen.a.f141747b * (i16 + 1))) / (i16 * bitmap.getWidth());
            Matrix matrix = new Matrix();
            matrix.setScale(fG, fG);
            ah0.v.V(new e(imageView, matrix, bitmap, iVar));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            ImageView imageView2 = this.f325847d;
            MultiTaskInfo multiTaskInfo = this.f325848e;
            ImageView imageView3 = this.f325849f;
            View view2 = this.f325850g;
            s0 s0Var = this.f325845b;
            vu0.a.b().a(this.f325846c, imageView2);
            ah0.v.V(new f(multiTaskInfo, imageView3, imageView2, view2, s0Var));
        }
    }
}
