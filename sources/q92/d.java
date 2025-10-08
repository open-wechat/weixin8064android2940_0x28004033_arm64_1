package q92;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f333899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(0);
        this.f333899d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = ad.b(this.f333899d.f333904a.f3734d.getContext()).inflate(R.layout.f45005e54, (ViewGroup) null, false);
        int i16 = R.id.h5x;
        WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.h5x);
        if (weImageView != null) {
            i16 = R.id.f41748h62;
            View viewA = q5.b.a(viewInflate, R.id.f41748h62);
            if (viewA != null) {
                i16 = R.id.o3b;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.o3b);
                if (textView != null) {
                    return new v72.k0((ConstraintLayout) viewInflate, weImageView, viewA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }
}
