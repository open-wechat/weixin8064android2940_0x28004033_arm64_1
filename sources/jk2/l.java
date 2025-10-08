package jk2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import pp2.t5;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ WeImageView f280582d;

    /* renamed from: e */
    public final /* synthetic */ m0 f280583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(WeImageView weImageView, m0 m0Var, t5 t5Var) {
        super(2);
        this.f280582d = weImageView;
        this.f280583e = m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g((String) obj, "<anonymous parameter 0>");
        WeImageView weImageView = this.f280582d;
        if (bitmap != null) {
            weImageView.setAlpha(0.8f);
            weImageView.setImageDrawable(new BitmapDrawable(weImageView.getResources(), bitmap));
        } else {
            weImageView.setAlpha(1.0f);
            this.f280583e.getClass();
            weImageView.setImageDrawable(fv4.a.e(weImageView.getContext().getResources(), R.raw.icon_outlined_awesome, 0.0f));
        }
        return oh5.f0.f319900a;
    }
}
