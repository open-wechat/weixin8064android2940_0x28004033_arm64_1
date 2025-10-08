package vf2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f381363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(0);
        this.f381363d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f381363d.f381366a.f219940f;
        kotlin.jvm.internal.o.d(view);
        int i16 = R.id.nut;
        ImageView imageView = (ImageView) q5.b.a(view, R.id.nut);
        if (imageView != null) {
            i16 = R.id.nuw;
            TextView textView = (TextView) q5.b.a(view, R.id.nuw);
            if (textView != null) {
                i16 = R.id.nuz;
                WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.nuz);
                if (weImageView != null) {
                    return new zf2.c((ConstraintLayout) view, imageView, textView, weImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }
}
