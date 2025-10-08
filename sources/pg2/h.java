package pg2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f327048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.f327048d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f327048d.f327049a.f219940f;
        kotlin.jvm.internal.o.d(view);
        int i16 = R.id.nut;
        ImageView imageView = (ImageView) q5.b.a(view, R.id.nut);
        if (imageView != null) {
            i16 = R.id.nuw;
            TextView textView = (TextView) q5.b.a(view, R.id.nuw);
            if (textView != null) {
                return new zf2.d((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }
}
