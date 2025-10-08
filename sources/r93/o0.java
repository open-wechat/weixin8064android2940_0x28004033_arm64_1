package r93;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import wq4.eg4;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f343605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f343606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f343607f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f343608g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f343609h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(u0 u0Var, int i16, MultiTaskInfo multiTaskInfo, int i17, Bitmap bitmap) {
        super(0);
        this.f343605d = u0Var;
        this.f343606e = i16;
        this.f343607f = multiTaskInfo;
        this.f343608g = i17;
        this.f343609h = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        eg4 eg4VarE0;
        u0 u0Var = this.f343605d;
        ViewParent parent = u0Var.getRootView().getParent();
        Integer numValueOf = null;
        if ((parent instanceof ViewGroup ? (ViewGroup) parent : null) != null) {
            float width = r1.getWidth() / this.f343606e;
            MultiTaskInfo multiTaskInfo = this.f343607f;
            if (multiTaskInfo != null && (eg4VarE0 = multiTaskInfo.E0()) != null) {
                numValueOf = Integer.valueOf(eg4VarE0.getInteger(9));
            }
            if (numValueOf != null && numValueOf.intValue() == 90) {
                width = r1.getHeight() / this.f343608g;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(width, width);
            ((ImageView) u0Var.getRootView().findViewById(R.id.ths)).setImageMatrix(matrix);
            ((ImageView) u0Var.getRootView().findViewById(R.id.ths)).setImageBitmap(this.f343609h);
        }
        return oh5.f0.f319900a;
    }
}
