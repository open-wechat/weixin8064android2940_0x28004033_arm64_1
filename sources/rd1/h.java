package rd1;

import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class h implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f344404a;

    public h(b bVar, c cVar) {
        this.f344404a = bVar;
    }

    @Override // rd1.e
    public void d(b bVar, v55.n0 n0Var, v55.n0 n0Var2, View view) {
        ImageView imageView;
        b bVar2 = this.f344404a;
        if (bVar2.f344380w || bVar2.f344379v || (imageView = (ImageView) n0Var.b()) == null) {
            return;
        }
        imageView.setVisibility(0);
        imageView.setImageResource(R.drawable.bd_);
        imageView.setColorFilter(bVar2.f344376s, PorterDuff.Mode.SRC_ATOP);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        marginLayoutParams.width = bVar2.getContext().getResources().getDimensionPixelSize(R.dimen.f36831lr);
        marginLayoutParams.height = bVar2.getContext().getResources().getDimensionPixelSize(R.dimen.f36830lq);
        marginLayoutParams.leftMargin = bVar2.getContext().getResources().getDimensionPixelSize(R.dimen.f36840m0);
        marginLayoutParams.rightMargin = bVar2.getContext().getResources().getDimensionPixelSize(R.dimen.f36842m2);
        imageView.setLayoutParams(marginLayoutParams);
    }
}
