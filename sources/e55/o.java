package e55;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final Path f218844a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public final Paint f218845b;

    /* renamed from: c, reason: collision with root package name */
    public int f218846c;

    /* renamed from: d, reason: collision with root package name */
    public int f218847d;

    /* renamed from: e, reason: collision with root package name */
    public long f218848e;

    /* renamed from: f, reason: collision with root package name */
    public RectF f218849f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f218850g;

    public o(e0 e0Var) {
        this.f218850g = e0Var;
        Paint paint = new Paint(1);
        this.f218845b = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(boolean z16) {
        e0 e0Var = this.f218850g;
        if (e0Var.U.getLayout() == null) {
            return;
        }
        if (this.f218849f == null) {
            this.f218849f = new RectF();
        }
        this.f218844a.computeBounds(this.f218849f, false);
        int compoundPaddingLeft = e0Var.U.getCompoundPaddingLeft();
        int extendedPaddingTop = e0Var.U.getExtendedPaddingTop() + e0Var.U.K(true);
        if (z16) {
            CustomTextView customTextView = e0Var.U;
            RectF rectF = this.f218849f;
            customTextView.postInvalidateOnAnimation(((int) rectF.left) + compoundPaddingLeft, ((int) rectF.top) + extendedPaddingTop, compoundPaddingLeft + ((int) rectF.right), extendedPaddingTop + ((int) rectF.bottom));
        } else {
            CustomTextView customTextView2 = e0Var.U;
            RectF rectF2 = this.f218849f;
            customTextView2.postInvalidate((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        }
    }
}
